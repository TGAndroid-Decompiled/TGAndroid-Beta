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
public final class b15 implements Continuation, by9, ed, yg2, o73, fr5, rbc, kc1, OnSuccessListener, OnFailureListener, b99, it7, a99, b94 {
    public final byte a;
    public final Object b;

    public b15(u15 u15Var, h22 h22Var) {
        this.a = (byte) 4;
        this.b = u15Var;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final boolean C1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final ej6 D0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        e36 e36Var = (e36) this.b;
        lr5 I0 = gl.I0(i5dVar, false);
        if (!e36Var.a.equals(I0)) {
            e36Var.a = I0;
            e36Var.requestLayout();
        }
        int childCount = e36Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            zjc.b(e36Var.getChildAt(i), i5dVar);
        }
        return i5dVar;
    }

    @Override
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final ej6 Z0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean a(hk4 hk4Var, int i, Bundle bundle) {
        gw2 gw2Var;
        hp hpVar = (hp) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((hr5) hk4Var.b).g();
                Parcelable parcelable = (Parcelable) ((hr5) hk4Var.b).j();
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
        hr5 hr5Var = (hr5) hk4Var.b;
        ClipData clipData = new ClipData(hr5Var.getDescription(), new ClipData.Item(hr5Var.e()));
        if (i2 >= 31) {
            gw2Var = new fw2(clipData, 2);
        } else {
            hw2 hw2Var = new hw2();
            hw2Var.b = clipData;
            hw2Var.c = (byte) 2;
            gw2Var = hw2Var;
        }
        gw2Var.c(hr5Var.h());
        gw2Var.setExtras(bundle);
        if (zjc.j(hpVar, gw2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void b() {
        dh5 dh5Var = (dh5) this.b;
        float progress = 1.0f - (dh5Var.w.getProgress() * 0.143f);
        de0 de0Var = dh5Var.a;
        de0Var.setScaleX(progress);
        de0Var.setScaleY(progress);
        dh5Var.invalidate();
    }

    @Override
    public final q73 createDataSource() {
        return ((o73) ((wbd) this.b).b).createDataSource();
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        int i2;
        int X;
        boolean[] zArr;
        t96 t96Var = (t96) this.b;
        ArrayList arrayList = t96Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            n96 n96Var = (n96) arrayList.get(i);
            int i3 = n96Var.a;
            int i4 = n96Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && n96Var.f) {
                    SharedPreferences e1 = ce7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    kha.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((hnb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (l96.f()) {
                    t96Var.e = e31.b0(t96Var).M(new dh0(0.1f, pqb.w0(null, pqb.Y5, false)), sc6.M0(2131748615, null)).j();
                    return;
                } else if (n96Var.a == 3 && Integer.bitCount(i4) > 1 && (!sc6.a0 ? f < view.getMeasuredWidth() - gl.M(75.0f) : f > gl.M(75.0f)) && (X = t96Var.X(i4)) != -1) {
                    t96Var.n[X] = !zArr[X];
                    t96Var.b0();
                    t96Var.a0();
                    return;
                } else {
                    if ((l96.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = l96.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    l96.i = i2;
                    l96.k();
                    t96Var.b0();
                }
            }
            sz4.f();
        }
    }

    @Override
    public final boolean e(int i, View view) {
        return ((LanguageSelectActivity) this.b).i0(i, view);
    }

    @Override
    public final void f() {
        float f;
        he8 he8Var = (he8) this.b;
        TextView textView = he8Var.i1;
        boolean a = he8Var.p0.a();
        ImageView imageView = he8Var.g1;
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
        return ((he8) ((jj3) this.b).b).getCaptionsVideoPosition();
    }

    @Override
    public final void onFailure(Exception exc) {
        ((f06) this.b).l(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((g06) this.b).a((String) obj);
    }

    @Override
    public final void p(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                nd5 nd5Var = (nd5) obj;
                pd5 pd5Var = nd5Var.J;
                pd5Var.s0(nd5Var.I);
                if (nd5Var.h == null && !nd5Var.f.e() && nd5Var.b() == 0) {
                    pd5Var.s.e(false, true);
                }
                nd5Var.f();
                return;
            default:
                hu5 hu5Var = (hu5) obj;
                lu5 lu5Var = hu5Var.n;
                lu5Var.K0(hu5Var.f - 1);
                if (hu5Var.h == null && !hu5Var.e.e() && hu5Var.b() <= 2) {
                    lu5Var.t1.e(false, true);
                }
                hu5Var.f();
                return;
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        mk6 mk6Var = (mk6) this.b;
        mk6Var.setScaleX(gl.S1(1.0f, 1.019f, f));
        mk6Var.setScaleY(gl.S1(1.0f, 1.019f, f));
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        jm2 jm2Var = (jm2) this.b;
        jm2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((nj4) ((oj4) jm2Var.d)).c.B().delete();
            return jm2Var.E();
        }
        return task;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((be5) obj).X(true);
                return;
            case 14:
                lu5 lu5Var = (lu5) obj;
                ej6 ej6Var = lu5Var.Z1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < ej6Var.m(); i2++) {
                    arrayList.add(ce7.s1(lu5Var.a).X1(Long.valueOf(ej6Var.j(i2))));
                }
                jd5 jd5Var = lu5Var.f2;
                if (jd5Var != null) {
                    jd5Var.f(0, arrayList);
                }
                lu5Var.dismiss();
                return;
            case 17:
                ((yb8) obj).run();
                return;
            case 19:
                ((qz5) obj).a.T1.p();
                return;
            case 23:
                String str = LaunchActivity.C1;
                gl.g((StringBuilder) obj);
                return;
            case 26:
                ig6 ig6Var = (ig6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", ig6Var.J);
                bundle.putString("ephone", ig6Var.K);
                bundle.putString("phoneFormated", ig6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = ig6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = ig6Var.N;
                ig6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new ag6(ig6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                qg6 qg6Var = (qg6) obj;
                qg6Var.E.N1(qg6Var.s, qg6Var.w, qg6Var.x);
                return;
            default:
                ih6 ih6Var = (ih6) obj;
                vi6 vi6Var = ih6Var.H;
                vi6Var.A1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(vi6.z0(vi6Var)).sendRequest(deleteaccount, new t25(ih6Var, (byte) 7), 10);
                return;
        }
    }

    public b15(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(ArrayList arrayList) {
    }

    private final void g(ArrayList arrayList) {
    }

    @Override
    public final void v0(float f, int i) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
