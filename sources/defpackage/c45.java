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
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class c45 implements vd, Continuation, l6a, aj2, v93, cx5, xlc, td1, OnSuccessListener, OnFailureListener, rh9, l18, qh9 {
    public final byte a;
    public final Object b;

    public c45(d75 d75Var, i32 i32Var) {
        this.a = (byte) 5;
        this.b = d75Var;
    }

    @Override
    public final boolean M1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final kp6 N0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        h96 h96Var = (h96) this.b;
        hx5 J0 = bm.J0(bhdVar, false);
        if (!h96Var.a.equals(J0)) {
            h96Var.a = J0;
            h96Var.requestLayout();
        }
        int childCount = h96Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            cvc.b(h96Var.getChildAt(i), bhdVar);
        }
        return bhdVar;
    }

    @Override
    public final boolean a(pr4 pr4Var, int i, Bundle bundle) {
        ky2 ky2Var;
        hq hqVar = (hq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ex5) pr4Var.b).h();
                Parcelable parcelable = (Parcelable) ((ex5) pr4Var.b).k();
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
        ex5 ex5Var = (ex5) pr4Var.b;
        ClipData clipData = new ClipData(ex5Var.getDescription(), new ClipData.Item(ex5Var.f()));
        if (i2 >= 31) {
            ky2Var = new jy2(clipData, 2);
        } else {
            ly2 ly2Var = new ly2();
            ly2Var.b = clipData;
            ly2Var.c = (byte) 2;
            ky2Var = ly2Var;
        }
        ky2Var.c(ex5Var.i());
        ky2Var.setExtras(bundle);
        if (cvc.j(hqVar, ky2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final x93 createDataSource() {
        return ((v93) ((mnd) this.b).b).createDataSource();
    }

    @Override
    public final void d() {
        cn5 cn5Var = (cn5) this.b;
        float progress = 1.0f - (cn5Var.w.getProgress() * 0.143f);
        mf0 mf0Var = cn5Var.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        cn5Var.invalidate();
    }

    @Override
    public final boolean e(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        int i2;
        int Z;
        boolean[] zArr;
        vf6 vf6Var = (vf6) this.b;
        ArrayList arrayList = vf6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            pf6 pf6Var = (pf6) arrayList.get(i);
            int i3 = pf6Var.a;
            int i4 = pf6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && pf6Var.f) {
                    SharedPreferences e1 = pk7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    hqa.z1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((gxb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (nf6.f()) {
                    vf6Var.e = j41.b0(vf6Var).M(new mi0(0.1f, p0c.v0(null, p0c.S5, false)), wi6.M0(2131748538, null)).j();
                    return;
                } else if (pf6Var.a == 3 && Integer.bitCount(i4) > 1 && (!wi6.a0 ? f < view.getMeasuredWidth() - bm.M(75.0f) : f > bm.M(75.0f)) && (Z = vf6Var.Z(i4)) != -1) {
                    vf6Var.n[Z] = !zArr[Z];
                    vf6Var.d0();
                    vf6Var.c0();
                    return;
                } else {
                    if ((nf6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = nf6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    nf6.i = i2;
                    nf6.k();
                    vf6Var.d0();
                }
            }
            x45.f();
        }
    }

    @Override
    public final long get() {
        return ((sm8) ((zd3) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final void k2(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void l() {
        float f;
        sm8 sm8Var = (sm8) this.b;
        TextView textView = sm8Var.a1;
        boolean a = sm8Var.g0.a();
        ImageView imageView = sm8Var.X0;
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
    public final kp6 m1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        ((f66) this.b).l(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((g66) this.b).a((String) obj);
    }

    @Override
    public final void q(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                nj5 nj5Var = (nj5) obj;
                pj5 pj5Var = nj5Var.J;
                pj5Var.v0(nj5Var.I);
                if (nj5Var.h == null && !nj5Var.f.e() && nj5Var.b() == 0) {
                    pj5Var.s.e(false, true);
                }
                nj5Var.f();
                return;
            default:
                g06 g06Var = (g06) obj;
                k06 k06Var = g06Var.n;
                k06Var.F0(g06Var.f - 1);
                if (g06Var.h == null && !g06Var.e.e() && g06Var.b() <= 2) {
                    k06Var.p1.e(false, true);
                }
                g06Var.f();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        ko2 ko2Var = (ko2) this.b;
        ko2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((km4) ((lm4) ko2Var.d)).c.p().delete();
            return ko2Var.D();
        }
        return task;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e45) obj).A0();
                return;
            case 10:
                ((zj5) obj).Z(true);
                return;
            case 15:
                k06 k06Var = (k06) obj;
                kp6 kp6Var = k06Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < kp6Var.m(); i2++) {
                    arrayList.add(pk7.u1(k06Var.a).Z1(Long.valueOf(kp6Var.j(i2))));
                }
                jj5 jj5Var = k06Var.b2;
                if (jj5Var != null) {
                    jj5Var.h(0, arrayList);
                }
                k06Var.dismiss();
                return;
            case 18:
                ((gk8) obj).run();
                return;
            case 20:
                ((q56) obj).a.L1.p();
                return;
            case 24:
                String str = LaunchActivity.G1;
                bm.g((StringBuilder) obj);
                return;
            case 27:
                nm6 nm6Var = (nm6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", nm6Var.J);
                bundle.putString("ephone", nm6Var.K);
                bundle.putString("phoneFormated", nm6Var.M);
                TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = new TLMethod_auth_resetLoginEmail();
                tLMethod_auth_resetLoginEmail.phone_number = nm6Var.M;
                tLMethod_auth_resetLoginEmail.phone_code_hash = nm6Var.N;
                nm6Var.a0.getConnectionsManager().sendRequest(tLMethod_auth_resetLoginEmail, new fm6(nm6Var, bundle, tLMethod_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 28:
                vm6 vm6Var = (vm6) obj;
                vm6Var.E.Y1(vm6Var.s, vm6Var.w, vm6Var.x);
                return;
            default:
                on6 on6Var = (on6) obj;
                cp6 cp6Var = on6Var.H;
                cp6Var.K1(0, true);
                TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
                tLMethod_account_deleteAccount_layer142.reason = "Forgot password";
                ConnectionsManager.getInstance(cp6.J0(cp6Var)).sendRequest(tLMethod_account_deleteAccount_layer142, new ef5(on6Var, (byte) 5), 10);
                return;
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    public c45(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(ArrayList arrayList) {
    }

    private final void c(ArrayList arrayList) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
