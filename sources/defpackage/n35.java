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
public final class n35 implements Continuation, a1a, md, fi2, e93, zt5, zec, id1, OnSuccessListener, OnFailureListener, bc9, kw7, ac9, sa4 {
    public final byte a;
    public final Object b;

    public n35(g45 g45Var, k32 k32Var) {
        this.a = (byte) 4;
        this.b = g45Var;
    }

    @Override
    public final boolean C1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        gn6 gn6Var = (gn6) this.b;
        gn6Var.setScaleX(ol.S1(1.0f, 1.019f, f));
        gn6Var.setScaleY(ol.S1(1.0f, 1.019f, f));
    }

    @Override
    public final zl6 D0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final boolean a(bo4 bo4Var, int i, Bundle bundle) {
        ux2 ux2Var;
        tp tpVar = (tp) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((bu5) bo4Var.b).h();
                Parcelable parcelable = (Parcelable) ((bu5) bo4Var.b).l();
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
        bu5 bu5Var = (bu5) bo4Var.b;
        ClipData clipData = new ClipData(bu5Var.getDescription(), new ClipData.Item(bu5Var.f()));
        if (i2 >= 31) {
            ux2Var = new tx2(clipData, 2);
        } else {
            vx2 vx2Var = new vx2();
            vx2Var.b = clipData;
            vx2Var.c = (byte) 2;
            ux2Var = vx2Var;
        }
        ux2Var.c(bu5Var.i());
        ux2Var.setExtras(bundle);
        if (jnc.j(tpVar, ux2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final zl6 a1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void b() {
        yj5 yj5Var = (yj5) this.b;
        float progress = 1.0f - (yj5Var.w.getProgress() * 0.143f);
        af0 af0Var = yj5Var.a;
        af0Var.setScaleX(progress);
        af0Var.setScaleY(progress);
        yj5Var.invalidate();
    }

    @Override
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override
    public final g93 createDataSource() {
        return ((e93) ((uu2) this.b).a).createDataSource();
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final long get() {
        return ((jh8) ((zo3) this.b).b).getCaptionsVideoPosition();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int Z;
        boolean[] zArr;
        nc6 nc6Var = (nc6) this.b;
        ArrayList arrayList = nc6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            hc6 hc6Var = (hc6) arrayList.get(i);
            int i3 = hc6Var.a;
            int i4 = hc6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && hc6Var.f) {
                    SharedPreferences e1 = yg7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    lka.x1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((pqb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (fc6.f()) {
                    nc6Var.e = b41.b0(nc6Var).M(new ai0(0.1f, wtb.w0(null, wtb.Y5, false)), of6.M0(2131748612, null)).j();
                    return;
                } else if (hc6Var.a == 3 && Integer.bitCount(i4) > 1 && (!of6.a0 ? f < view.getMeasuredWidth() - ol.M(75.0f) : f > ol.M(75.0f)) && (Z = nc6Var.Z(i4)) != -1) {
                    nc6Var.n[Z] = !zArr[Z];
                    nc6Var.d0();
                    nc6Var.c0();
                    return;
                } else {
                    if ((fc6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = fc6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    fc6.i = i2;
                    fc6.k();
                    nc6Var.d0();
                }
            }
            d25.f();
        }
    }

    @Override
    public final void i() {
        float f;
        jh8 jh8Var = (jh8) this.b;
        TextView textView = jh8Var.s1;
        boolean a = jh8Var.z0.a();
        ImageView imageView = jh8Var.q1;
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
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((wg5) obj).Z(true);
                return;
            case 14:
                gx5 gx5Var = (gx5) obj;
                zl6 zl6Var = gx5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < zl6Var.m(); i2++) {
                    arrayList.add(yg7.s1(gx5Var.a).X1(Long.valueOf(zl6Var.j(i2))));
                }
                fg5 fg5Var = gx5Var.b2;
                if (fg5Var != null) {
                    fg5Var.g(0, arrayList);
                }
                gx5Var.dismiss();
                return;
            case 17:
                ((ye8) obj).run();
                return;
            case 19:
                ((k26) obj).a.d2.p();
                return;
            case 23:
                String str = LaunchActivity.C1;
                ol.g((StringBuilder) obj);
                return;
            case 26:
                ej6 ej6Var = (ej6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", ej6Var.J);
                bundle.putString("ephone", ej6Var.K);
                bundle.putString("phoneFormated", ej6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = ej6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = ej6Var.N;
                ej6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new wi6(ej6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                mj6 mj6Var = (mj6) obj;
                mj6Var.E.O1(mj6Var.s, mj6Var.w, mj6Var.x);
                return;
            default:
                ek6 ek6Var = (ek6) obj;
                rl6 rl6Var = ek6Var.H;
                rl6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(rl6.A0(rl6Var)).sendRequest(deleteaccount, new f55(ek6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final void o(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                jg5 jg5Var = (jg5) obj;
                lg5 lg5Var = jg5Var.J;
                lg5Var.u0(jg5Var.I);
                if (jg5Var.h == null && !jg5Var.f.e() && jg5Var.b() == 0) {
                    lg5Var.s.e(false, true);
                }
                jg5Var.f();
                return;
            default:
                cx5 cx5Var = (cx5) obj;
                gx5 gx5Var = cx5Var.n;
                gx5Var.E0(cx5Var.f - 1);
                if (cx5Var.h == null && !cx5Var.e.e() && cx5Var.b() <= 2) {
                    gx5Var.p1.e(false, true);
                }
                cx5Var.f();
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((z26) this.b).l(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((a36) this.b).a((String) obj);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        y56 y56Var = (y56) this.b;
        eu5 I0 = ol.I0(d9dVar, false);
        if (!y56Var.a.equals(I0)) {
            y56Var.a = I0;
            y56Var.requestLayout();
        }
        int childCount = y56Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            jnc.b(y56Var.getChildAt(i), d9dVar);
        }
        return d9dVar;
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        rn2 rn2Var = (rn2) this.b;
        rn2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((jl4) ((kl4) rn2Var.d)).c.m().delete();
            return rn2Var.E();
        }
        return task;
    }

    public n35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void d(ArrayList arrayList) {
    }

    private final void e(ArrayList arrayList) {
    }

    @Override
    public final void G(float f, int i) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
