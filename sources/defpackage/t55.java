package defpackage;

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class t55 implements jz4, s78, ba5, ve, Continuation, nda, xk2, cc3, m26, kde, hf1, OnSuccessListener, OnFailureListener, eo9, do9 {
    public final byte a;
    public final Object b;

    public t55(mc5 mc5Var, uz1 uz1Var) {
        this.a = (byte) 8;
        this.b = mc5Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((g75) obj).q1.j(w9fVar);
                return w9f.b;
            default:
                ze6 ze6Var = (ze6) obj;
                t26 J0 = an.J0(w9fVar, false);
                if (!ze6Var.a.equals(J0)) {
                    ze6Var.a = J0;
                    ze6Var.requestLayout();
                }
                int childCount = ze6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    sne.b(ze6Var.getChildAt(i), w9fVar);
                }
                return w9fVar;
        }
    }

    @Override
    public final fv6 F() {
        byte b = this.a;
        return null;
    }

    @Override
    public final fv6 H() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean J(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final void L(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void a(int i) {
        d65 d65Var = (d65) this.b;
        int M = an.M(144.0f);
        if (i <= 0) {
            M = 0;
        } else if (i <= M) {
            M = i - an.M(8.0f);
        }
        if (M == d65Var.I1) {
            return;
        }
        d65Var.I1 = M;
        ValueAnimator valueAnimator = d65Var.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!d65Var.q1.isLaidOut()) {
            d65Var.E0(M);
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(d65Var.H1, M);
        d65Var.J1 = ofInt;
        ofInt.addUpdateListener(new gh4(d65Var, (byte) 13));
        d65Var.J1.setDuration(350L);
        d65Var.J1.setInterpolator(d93.h);
        d65Var.J1.start();
    }

    @Override
    public final boolean b(hk3 hk3Var, int i, Bundle bundle) {
        n03 n03Var;
        gr grVar = (gr) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((o26) hk3Var.b).d();
                Parcelable parcelable = (Parcelable) ((o26) hk3Var.b).f();
                if (bundle == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(bundle);
                }
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        o26 o26Var = (o26) hk3Var.b;
        ClipData clipData = new ClipData(o26Var.getDescription(), new ClipData.Item(o26Var.c()));
        if (i2 >= 31) {
            n03Var = new m03(clipData, 2);
        } else {
            o03 o03Var = new o03();
            o03Var.b = clipData;
            o03Var.c = (byte) 2;
            n03Var = o03Var;
        }
        n03Var.c(o26Var.e());
        n03Var.setExtras(bundle);
        if (sne.j(grVar, n03Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final int c() {
        return ord.u0(ord.U6, ((b85) this.b).K0);
    }

    @Override
    public final ec3 createDataSource() {
        return ((cc3) ((xv6) this.b).a).createDataSource();
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        int i2;
        int h0;
        boolean[] zArr;
        ql6 ql6Var = (ql6) this.b;
        ArrayList arrayList = ql6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            kl6 kl6Var = (kl6) arrayList.get(i);
            int i3 = kl6Var.a;
            int i4 = kl6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && kl6Var.f) {
                    SharedPreferences g1 = kq7.g1();
                    boolean z = g1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = g1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    pxa.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((hod) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (il6.f()) {
                    ql6Var.e = x51.b0(ql6Var).M(new vj0(0.1f, ord.v0(null, ord.S5, false)), qo6.M0(2131748508, null)).j();
                    return;
                } else if (kl6Var.a == 3 && Integer.bitCount(i4) > 1 && (!qo6.a0 ? f < view.getMeasuredWidth() - an.M(75.0f) : f > an.M(75.0f)) && (h0 = ql6Var.h0(i4)) != -1) {
                    ql6Var.n[h0] = !zArr[h0];
                    ql6Var.l0();
                    ql6Var.k0();
                    return;
                } else {
                    if ((il6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = il6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    il6.i = i2;
                    il6.k();
                    ql6Var.l0();
                }
            }
            ea5.f();
        }
    }

    @Override
    public final boolean e(int i, View view) {
        return ((LanguageSelectActivity) this.b).s0(i, view);
    }

    @Override
    public final void f() {
        hs5 hs5Var = (hs5) this.b;
        float progress = 1.0f - (hs5Var.w.getProgress() * 0.143f);
        vg0 vg0Var = hs5Var.a;
        vg0Var.setScaleX(progress);
        vg0Var.setScaleY(progress);
        hs5Var.invalidate();
    }

    @Override
    public final void g() {
        float f;
        bt8 bt8Var = (bt8) this.b;
        TextView textView = bt8Var.d1;
        boolean a = bt8Var.j0.a();
        ImageView imageView = bt8Var.a1;
        imageView.animate().cancel();
        ViewPropertyAnimator animate = imageView.animate();
        float f2 = 0.6f;
        if (a) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        animate.alpha(f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        ViewPropertyAnimator animate2 = textView.animate();
        if (a) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override
    public final long get() {
        return ((bt8) ((kc5) this.b).b).getCaptionsVideoPosition();
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                to5 to5Var = (to5) obj;
                vo5 vo5Var = to5Var.M;
                vo5Var.C0(to5Var.L);
                if (to5Var.h == null && !to5Var.f.e() && to5Var.b() == 0) {
                    vo5Var.s.e(false, true);
                }
                to5Var.f();
                return;
            default:
                y56 y56Var = (y56) obj;
                c66 c66Var = y56Var.n;
                c66Var.F0(y56Var.f - 1);
                if (y56Var.h == null && !y56Var.e.e() && y56Var.b() <= 2) {
                    c66Var.s1.e(false, true);
                }
                y56Var.f();
                return;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((a95) obj).A0();
                return;
            case 13:
                ((fp5) obj).h0(true);
                return;
            case 18:
                c66 c66Var = (c66) obj;
                fv6 fv6Var = c66Var.Y1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < fv6Var.m(); i2++) {
                    arrayList.add(kq7.w1(c66Var.a).b2(Long.valueOf(fv6Var.j(i2))));
                }
                po5 po5Var = c66Var.e2;
                if (po5Var != null) {
                    po5Var.h(0, arrayList);
                }
                c66Var.dismiss();
                return;
            case 21:
                ((qq8) obj).run();
                return;
            case 23:
                ((jb6) obj).a.O1.p();
                return;
            default:
                String str = LaunchActivity.I1;
                an.g((StringBuilder) obj);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((yb6) this.b).n(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((zb6) this.b).a((String) obj);
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        jq2 jq2Var = (jq2) this.b;
        jq2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((gr4) ((hr4) jq2Var.d)).c.m().delete();
            return jq2Var.E();
        }
        return task;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public t55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void h(ArrayList arrayList) {
    }

    private final void i(ArrayList arrayList) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
