package defpackage;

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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class c35 implements ud, Continuation, f3a, oi2, m93, sv5, fhc, td1, OnSuccessListener, OnFailureListener, oe9, ty7, ne9 {
    public final byte a;
    public final Object b;

    public c35(a65 a65Var, p32 p32Var) {
        this.a = (byte) 5;
        this.b = a65Var;
    }

    @Override
    public final boolean A1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final vn6 D0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        t76 t76Var = (t76) this.b;
        xv5 I0 = am.I0(kbdVar, false);
        if (!t76Var.a.equals(I0)) {
            t76Var.a = I0;
            t76Var.requestLayout();
        }
        int childCount = t76Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            qpc.b(t76Var.getChildAt(i), kbdVar);
        }
        return kbdVar;
    }

    @Override
    public final vn6 W0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void a() {
        rl5 rl5Var = (rl5) this.b;
        float progress = 1.0f - (rl5Var.w.getProgress() * 0.143f);
        lf0 lf0Var = rl5Var.a;
        lf0Var.setScaleX(progress);
        lf0Var.setScaleY(progress);
        rl5Var.invalidate();
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        int i2;
        int a0;
        boolean[] zArr;
        ie6 ie6Var = (ie6) this.b;
        ArrayList arrayList = ie6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            ce6 ce6Var = (ce6) arrayList.get(i);
            int i3 = ce6Var.a;
            int i4 = ce6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && ce6Var.f) {
                    SharedPreferences e1 = li7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    uma.x1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((btb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (ae6.f()) {
                    ie6Var.e = m41.b0(ie6Var).M(new mi0(0.1f, jwb.x0(null, jwb.Y5, false)), jh6.M0(2131748596, null)).j();
                    return;
                } else if (ce6Var.a == 3 && Integer.bitCount(i4) > 1 && (!jh6.a0 ? f < view.getMeasuredWidth() - am.M(75.0f) : f > am.M(75.0f)) && (a0 = ie6Var.a0(i4)) != -1) {
                    ie6Var.n[a0] = !zArr[a0];
                    ie6Var.e0();
                    ie6Var.d0();
                    return;
                } else {
                    if ((ae6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = ae6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    ae6.i = i2;
                    ae6.k();
                    ie6Var.e0();
                }
            }
            y35.f();
        }
    }

    @Override
    public final o93 createDataSource() {
        return ((m93) ((a55) this.b).a).createDataSource();
    }

    @Override
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).l0(i, view);
    }

    @Override
    public final boolean e(dd3 dd3Var, int i, Bundle bundle) {
        by2 by2Var;
        gq gqVar = (gq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((uv5) dd3Var.b).g();
                Parcelable parcelable = (Parcelable) ((uv5) dd3Var.b).l();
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
        uv5 uv5Var = (uv5) dd3Var.b;
        ClipData clipData = new ClipData(uv5Var.getDescription(), new ClipData.Item(uv5Var.e()));
        if (i2 >= 31) {
            by2Var = new ay2(clipData, 2);
        } else {
            cy2 cy2Var = new cy2();
            cy2Var.b = clipData;
            cy2Var.c = (byte) 2;
            by2Var = cy2Var;
        }
        by2Var.c(uv5Var.h());
        by2Var.setExtras(bundle);
        if (qpc.j(gqVar, by2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final long get() {
        return ((vj8) ((av4) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final void j() {
        float f;
        vj8 vj8Var = (vj8) this.b;
        TextView textView = vj8Var.Y0;
        boolean a = vj8Var.f0.a();
        ImageView imageView = vj8Var.W0;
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
    public final void o(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ci5 ci5Var = (ci5) obj;
                ei5 ei5Var = ci5Var.J;
                ei5Var.v0(ci5Var.I);
                if (ci5Var.h == null && !ci5Var.f.e() && ci5Var.b() == 0) {
                    ei5Var.s.e(false, true);
                }
                ci5Var.f();
                return;
            default:
                uy5 uy5Var = (uy5) obj;
                yy5 yy5Var = uy5Var.n;
                yy5Var.E0(uy5Var.f - 1);
                if (uy5Var.h == null && !uy5Var.e.e() && uy5Var.b() <= 2) {
                    yy5Var.p1.e(false, true);
                }
                uy5Var.f();
                return;
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void onFailure(Exception exc) {
        ((s46) this.b).r(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((t46) this.b).a((String) obj);
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e35) obj).z0();
                return;
            case 10:
                ((oi5) obj).a0(true);
                return;
            case 15:
                yy5 yy5Var = (yy5) obj;
                vn6 vn6Var = yy5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < vn6Var.m(); i2++) {
                    arrayList.add(li7.s1(yy5Var.a).X1(Long.valueOf(vn6Var.j(i2))));
                }
                yh5 yh5Var = yy5Var.b2;
                if (yh5Var != null) {
                    yh5Var.h(0, arrayList);
                }
                yy5Var.dismiss();
                return;
            case 18:
                ((kh8) obj).run();
                return;
            case 20:
                ((d46) obj).a.J1.p();
                return;
            case 24:
                String str = LaunchActivity.D1;
                am.g((StringBuilder) obj);
                return;
            case 27:
                zk6 zk6Var = (zk6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", zk6Var.J);
                bundle.putString("ephone", zk6Var.K);
                bundle.putString("phoneFormated", zk6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = zk6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = zk6Var.N;
                zk6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new rk6(zk6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 28:
                hl6 hl6Var = (hl6) obj;
                hl6Var.E.Q1(hl6Var.s, hl6Var.w, hl6Var.x);
                return;
            default:
                am6 am6Var = (am6) obj;
                nn6 nn6Var = am6Var.H;
                nn6Var.C1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(nn6.B0(nn6Var)).sendRequest(deleteaccount, new z65(am6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        ao2 ao2Var = (ao2) this.b;
        ao2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((am4) ((bm4) ao2Var.d)).c.q().delete();
            return ao2Var.E();
        }
        return task;
    }

    public c35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(ArrayList arrayList) {
    }

    private final void f(ArrayList arrayList) {
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
