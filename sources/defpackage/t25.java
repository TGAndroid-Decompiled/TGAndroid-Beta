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
public final class t25 implements Continuation, l0a, ed, sh2, l83, ft5, fec, wc1, OnSuccessListener, OnFailureListener, kb9, vv7, jb9, y94 {
    public final byte a;
    public final Object b;

    public t25(m35 m35Var, x22 x22Var) {
        this.a = (byte) 4;
        this.b = m35Var;
    }

    @Override
    public final boolean F1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final fl6 G0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void a2(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void b() {
        ej5 ej5Var = (ej5) this.b;
        float progress = 1.0f - (ej5Var.w.getProgress() * 0.143f);
        ne0 ne0Var = ej5Var.a;
        ne0Var.setScaleX(progress);
        ne0Var.setScaleY(progress);
        ej5Var.invalidate();
    }

    @Override
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override
    public final n83 createDataSource() {
        return ((l83) ((l25) this.b).a).createDataSource();
    }

    @Override
    public final fl6 e1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final boolean g(th4 th4Var, int i, Bundle bundle) {
        bx2 bx2Var;
        gp gpVar = (gp) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ht5) th4Var.b).h();
                Parcelable parcelable = (Parcelable) ((ht5) th4Var.b).k();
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
        ht5 ht5Var = (ht5) th4Var.b;
        ClipData clipData = new ClipData(ht5Var.getDescription(), new ClipData.Item(ht5Var.f()));
        if (i2 >= 31) {
            bx2Var = new ax2(clipData, 2);
        } else {
            cx2 cx2Var = new cx2();
            cx2Var.b = clipData;
            cx2Var.c = (byte) 2;
            bx2Var = cx2Var;
        }
        bx2Var.c(ht5Var.i());
        bx2Var.setExtras(bundle);
        if (pmc.j(gpVar, bx2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final long get() {
        return ((ug8) ((eo3) this.b).b).getCaptionsVideoPosition();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int Z;
        boolean[] zArr;
        ub6 ub6Var = (ub6) this.b;
        ArrayList arrayList = ub6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            ob6 ob6Var = (ob6) arrayList.get(i);
            int i3 = ob6Var.a;
            int i4 = ob6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && ob6Var.f) {
                    SharedPreferences e1 = fg7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    wja.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((xpb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (mb6.f()) {
                    ub6Var.e = p31.b0(ub6Var).M(new nh0(0.1f, etb.w0(null, etb.Y5, false)), ue6.M0(2131748615, null)).j();
                    return;
                } else if (ob6Var.a == 3 && Integer.bitCount(i4) > 1 && (!ue6.a0 ? f < view.getMeasuredWidth() - gl.M(75.0f) : f > gl.M(75.0f)) && (Z = ub6Var.Z(i4)) != -1) {
                    ub6Var.n[Z] = !zArr[Z];
                    ub6Var.d0();
                    ub6Var.c0();
                    return;
                } else {
                    if ((mb6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = mb6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    mb6.i = i2;
                    mb6.k();
                    ub6Var.d0();
                }
            }
            j15.f();
        }
    }

    @Override
    public final void i() {
        float f;
        ug8 ug8Var = (ug8) this.b;
        TextView textView = ug8Var.o1;
        boolean a = ug8Var.v0.a();
        ImageView imageView = ug8Var.m1;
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
            case 8:
                pf5 pf5Var = (pf5) obj;
                rf5 rf5Var = pf5Var.J;
                rf5Var.u0(pf5Var.I);
                if (pf5Var.h == null && !pf5Var.f.e() && pf5Var.b() == 0) {
                    rf5Var.s.e(false, true);
                }
                pf5Var.f();
                return;
            default:
                iw5 iw5Var = (iw5) obj;
                mw5 mw5Var = iw5Var.n;
                mw5Var.E0(iw5Var.f - 1);
                if (iw5Var.h == null && !iw5Var.e.e() && iw5Var.b() <= 2) {
                    mw5Var.p1.e(false, true);
                }
                iw5Var.f();
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((f26) this.b).l(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((g26) this.b).a((String) obj);
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        e56 e56Var = (e56) this.b;
        kt5 I0 = gl.I0(f8dVar, false);
        if (!e56Var.a.equals(I0)) {
            e56Var.a = I0;
            e56Var.requestLayout();
        }
        int childCount = e56Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            pmc.b(e56Var.getChildAt(i), f8dVar);
        }
        return f8dVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((cg5) obj).Z(true);
                return;
            case 14:
                mw5 mw5Var = (mw5) obj;
                fl6 fl6Var = mw5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < fl6Var.m(); i2++) {
                    arrayList.add(fg7.s1(mw5Var.a).X1(Long.valueOf(fl6Var.j(i2))));
                }
                lf5 lf5Var = mw5Var.b2;
                if (lf5Var != null) {
                    lf5Var.g(0, arrayList);
                }
                mw5Var.dismiss();
                return;
            case 17:
                ((je8) obj).run();
                return;
            case 19:
                ((q16) obj).a.Z1.p();
                return;
            case 23:
                String str = LaunchActivity.C1;
                gl.g((StringBuilder) obj);
                return;
            case 26:
                ki6 ki6Var = (ki6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", ki6Var.J);
                bundle.putString("ephone", ki6Var.K);
                bundle.putString("phoneFormated", ki6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = ki6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = ki6Var.N;
                ki6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new ci6(ki6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                si6 si6Var = (si6) obj;
                si6Var.E.O1(si6Var.s, si6Var.w, si6Var.x);
                return;
            default:
                kj6 kj6Var = (kj6) obj;
                xk6 xk6Var = kj6Var.H;
                xk6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(xk6.A0(xk6Var)).sendRequest(deleteaccount, new l45(kj6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        dn2 dn2Var = (dn2) this.b;
        dn2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((qk4) ((rk4) dn2Var.d)).c.j().delete();
            return dn2Var.F();
        }
        return task;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        nm6 nm6Var = (nm6) this.b;
        nm6Var.setScaleX(gl.S1(1.0f, 1.019f, f));
        nm6Var.setScaleY(gl.S1(1.0f, 1.019f, f));
    }

    public t25(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(ArrayList arrayList) {
    }

    private final void d(ArrayList arrayList) {
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
