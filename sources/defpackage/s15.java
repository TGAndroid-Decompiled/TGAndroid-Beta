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
public final class s15 implements jv4, c08, z55, re, Continuation, u3a, ki2, f93, ww5, c4f, yd1, OnSuccessListener, OnFailureListener, af9, ze9 {
    public final byte a;
    public final Object b;

    public s15(j85 j85Var, zx1 zx1Var) {
        this.a = (byte) 8;
        this.b = j85Var;
    }

    @Override
    public final void F1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final xo6 L0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void W() {
        float f;
        rk8 rk8Var = (rk8) this.b;
        TextView textView = rk8Var.d1;
        boolean a = rk8Var.j0.a();
        ImageView imageView = rk8Var.a1;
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
    public final void a(int i) {
        b25 b25Var = (b25) this.b;
        int M = nm.M(144.0f);
        if (i <= 0) {
            M = 0;
        } else if (i <= M) {
            M = i - nm.M(8.0f);
        }
        if (M == b25Var.I1) {
            return;
        }
        b25Var.I1 = M;
        ValueAnimator valueAnimator = b25Var.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!b25Var.q1.isLaidOut()) {
            b25Var.E0(M);
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(b25Var.H1, M);
        b25Var.J1 = ofInt;
        ofInt.addUpdateListener(new nd4(b25Var, (byte) 13));
        b25Var.J1.setDuration(350L);
        b25Var.J1.setInterpolator(h63.h);
        b25Var.J1.start();
    }

    @Override
    public final boolean b(mk4 mk4Var, int i, Bundle bundle) {
        tx2 tx2Var;
        tq tqVar = (tq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((yw5) mk4Var.a).b();
                Parcelable parcelable = (Parcelable) ((yw5) mk4Var.a).d();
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
        yw5 yw5Var = (yw5) mk4Var.a;
        ClipData clipData = new ClipData(yw5Var.getDescription(), new ClipData.Item(yw5Var.a()));
        if (i2 >= 31) {
            tx2Var = new sx2(clipData, 2);
        } else {
            ux2 ux2Var = new ux2();
            ux2Var.b = clipData;
            ux2Var.c = (byte) 2;
            tx2Var = ux2Var;
        }
        tx2Var.c(yw5Var.c());
        tx2Var.setExtras(bundle);
        if (fef.j(tqVar, tx2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final h93 createDataSource() {
        return ((f93) ((yd3) this.b).b).createDataSource();
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        int i2;
        int h0;
        boolean[] zArr;
        kf6 kf6Var = (kf6) this.b;
        ArrayList arrayList = kf6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            ef6 ef6Var = (ef6) arrayList.get(i);
            int i3 = ef6Var.a;
            int i4 = ef6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && ef6Var.f) {
                    SharedPreferences g1 = gj7.g1();
                    boolean z = g1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = g1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    fna.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((tfe) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (crh.f()) {
                    kf6Var.e = u41.b0(kf6Var).M(new cj0(0.1f, aje.v0(null, aje.S5, false)), ki6.M0(2131748508, null)).j();
                    return;
                } else if (ef6Var.a == 3 && Integer.bitCount(i4) > 1 && (!ki6.a0 ? f < view.getMeasuredWidth() - nm.M(75.0f) : f > nm.M(75.0f)) && (h0 = kf6Var.h0(i4)) != -1) {
                    kf6Var.n[h0] = !zArr[h0];
                    kf6Var.l0();
                    kf6Var.k0();
                    return;
                } else {
                    if ((crh.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = crh.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    crh.i = i2;
                    crh.k();
                    kf6Var.l0();
                }
            }
            c65.f();
        }
    }

    @Override
    public final boolean f(int i, View view) {
        return ((LanguageSelectActivity) this.b).s0(i, view);
    }

    @Override
    public final void g() {
        sm5 sm5Var = (sm5) this.b;
        float progress = 1.0f - (sm5Var.w.getProgress() * 0.143f);
        cg0 cg0Var = sm5Var.a;
        cg0Var.setScaleX(progress);
        cg0Var.setScaleY(progress);
        sm5Var.invalidate();
    }

    @Override
    public final long get() {
        return ((rk8) ((mk4) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final int k() {
        return aje.u0(aje.U6, ((z35) this.b).K0);
    }

    @Override
    public final boolean l1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final void onFailure(Exception exc) {
        ((a66) this.b).o(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((b66) this.b).a((String) obj);
    }

    @Override
    public final void q(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                hj5 hj5Var = (hj5) obj;
                jj5 jj5Var = hj5Var.M;
                jj5Var.C0(hj5Var.L);
                if (hj5Var.h == null && !hj5Var.f.e() && hj5Var.b() == 0) {
                    jj5Var.s.e(false, true);
                }
                hj5Var.f();
                return;
            default:
                e42 e42Var = (e42) obj;
                k06 k06Var = (k06) e42Var.r;
                k06Var.F0(e42Var.f - 1);
                if (e42Var.n == null && !((v3a) e42Var.h).e() && e42Var.b() <= 2) {
                    k06Var.s1.e(false, true);
                }
                e42Var.f();
                return;
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((f35) obj).q1.j(g0gVar);
                return g0g.b;
            default:
                y86 y86Var = (y86) obj;
                dx5 J0 = nm.J0(g0gVar, false);
                if (!y86Var.a.equals(J0)) {
                    y86Var.a = J0;
                    y86Var.requestLayout();
                }
                int childCount = y86Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    fef.b(y86Var.getChildAt(i), g0gVar);
                }
                return g0gVar;
        }
    }

    @Override
    public final xo6 r0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        un2 un2Var = (un2) this.b;
        un2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((ln4) ((mn4) un2Var.d)).c.J().delete();
            return un2Var.I();
        }
        return task;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                yt1 yt1Var = (yt1) obj;
                switch (yt1Var.k1) {
                    case 0:
                        yv1 yv1Var = (yv1) yt1Var.l1;
                        yv1Var.getMessagesController().Q(yv1Var.getParentActivity(), yv1Var.e, yv1Var, new ld1(yt1Var, (byte) 11));
                        return;
                    default:
                        uh2 uh2Var = (uh2) yt1Var.l1;
                        uh2Var.getMessagesController().Q(uh2Var.getParentActivity(), uh2Var.n, uh2Var, new ld1(yt1Var, (byte) 28));
                        return;
                }
            case 13:
                ((rj5) obj).h0(true);
                return;
            case 18:
                k06 k06Var = (k06) obj;
                xo6 xo6Var = k06Var.Y1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < xo6Var.m(); i2++) {
                    arrayList.add(gj7.w1(k06Var.a).b2(Long.valueOf(xo6Var.j(i2))));
                }
                dj5 dj5Var = k06Var.e2;
                if (dj5Var != null) {
                    dj5Var.g(0, arrayList);
                }
                k06Var.dismiss();
                return;
            case 21:
                ((hi8) obj).run();
                return;
            case 23:
                ((l56) obj).a.O1.p();
                return;
            default:
                String str = LaunchActivity.I1;
                nm.g((StringBuilder) obj);
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public s15(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(ArrayList arrayList) {
    }

    private final void d(ArrayList arrayList) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
