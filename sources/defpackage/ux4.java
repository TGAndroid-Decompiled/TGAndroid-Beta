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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class ux4 implements st7, l05, fe, Continuation, jy9, xh2, n83, bs5, ccc, kd1, OnSuccessListener, OnFailureListener, k99, j99 {
    public final byte a;
    public final Object b;

    public ux4(p25 p25Var, d32 d32Var) {
        this.a = (byte) 7;
        this.b = p25Var;
    }

    @Override
    public final boolean C1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final zj6 D0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ay4) obj).q1.j(t5dVar);
                return t5d.b;
            default:
                z36 z36Var = (z36) obj;
                gs5 H0 = hm.H0(t5dVar, false);
                if (!z36Var.a.equals(H0)) {
                    z36Var.a = H0;
                    z36Var.requestLayout();
                }
                int childCount = z36Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    lkc.b(z36Var.getChildAt(i), t5dVar);
                }
                return t5dVar;
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void a() {
        float f;
        re8 re8Var = (re8) this.b;
        TextView textView = re8Var.o1;
        boolean a = re8Var.v0.a();
        ImageView imageView = re8Var.m1;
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
    public final zj6 a1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean b(dj4 dj4Var, int i, Bundle bundle) {
        dx2 dx2Var;
        hq hqVar = (hq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ds5) dj4Var.b).g();
                Parcelable parcelable = (Parcelable) ((ds5) dj4Var.b).k();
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
        ds5 ds5Var = (ds5) dj4Var.b;
        ClipData clipData = new ClipData(ds5Var.getDescription(), new ClipData.Item(ds5Var.e()));
        if (i2 >= 31) {
            dx2Var = new cx2(clipData, 2);
        } else {
            ex2 ex2Var = new ex2();
            ex2Var.b = clipData;
            ex2Var.c = (byte) 2;
            dx2Var = ex2Var;
        }
        dx2Var.c(ds5Var.h());
        dx2Var.setExtras(bundle);
        if (lkc.j(hqVar, dx2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final p83 createDataSource() {
        return ((n83) ((jcd) this.b).b).createDataSource();
    }

    @Override
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override
    public final void e() {
        yh5 yh5Var = (yh5) this.b;
        float progress = 1.0f - (yh5Var.w.getProgress() * 0.143f);
        df0 df0Var = yh5Var.a;
        df0Var.setScaleX(progress);
        df0Var.setScaleY(progress);
        yh5Var.invalidate();
    }

    @Override
    public final long get() {
        return ((re8) ((a54) this.b).b).getCaptionsVideoPosition();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int Z;
        boolean[] zArr;
        oa6 oa6Var = (oa6) this.b;
        ArrayList arrayList = oa6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            ia6 ia6Var = (ia6) arrayList.get(i);
            int i3 = ia6Var.a;
            int i4 = ia6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && ia6Var.f) {
                    SharedPreferences f1 = ye7.f1();
                    boolean z = f1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = f1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    rha.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((tnb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (ga6.f()) {
                    oa6Var.e = d41.b0(oa6Var).M(new di0(0.1f, brb.w0(null, brb.Y5, false)), nd6.M0(2131748591, null)).j();
                    return;
                } else if (ia6Var.a == 3 && Integer.bitCount(i4) > 1 && (!nd6.a0 ? f < view.getMeasuredWidth() - hm.L(75.0f) : f > hm.L(75.0f)) && (Z = oa6Var.Z(i4)) != -1) {
                    oa6Var.n[Z] = !zArr[Z];
                    oa6Var.d0();
                    oa6Var.c0();
                    return;
                } else {
                    if ((ga6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = ga6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    ga6.i = i2;
                    ga6.k();
                    oa6Var.d0();
                }
            }
            o05.f();
        }
    }

    @Override
    public final int i() {
        return brb.v0(brb.a7, ((uy4) this.b).J0);
    }

    @Override
    public final void onFailure(Exception exc) {
        ((a16) this.b).n(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((b16) this.b).a((String) obj);
    }

    @Override
    public final void p(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                je5 je5Var = (je5) obj;
                le5 le5Var = je5Var.J;
                le5Var.u0(je5Var.I);
                if (je5Var.h == null && !je5Var.f.e() && je5Var.b() == 0) {
                    le5Var.s.e(false, true);
                }
                je5Var.f();
                return;
            default:
                cv5 cv5Var = (cv5) obj;
                gv5 gv5Var = cv5Var.n;
                gv5Var.K0(cv5Var.f - 1);
                if (cv5Var.h == null && !cv5Var.e.e() && cv5Var.b() <= 2) {
                    gv5Var.t1.e(false, true);
                }
                cv5Var.f();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        hn2 hn2Var = (hn2) this.b;
        hn2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((wj4) ((xj4) hn2Var.d)).c.m().delete();
            return hn2Var.E();
        }
        return task;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((uz4) obj).F0();
                return;
            case 12:
                ((we5) obj).Z(true);
                return;
            case 17:
                gv5 gv5Var = (gv5) obj;
                zj6 zj6Var = gv5Var.Z1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < zj6Var.m(); i2++) {
                    arrayList.add(ye7.t1(gv5Var.a).Y1(Long.valueOf(zj6Var.j(i2))));
                }
                fe5 fe5Var = gv5Var.f2;
                if (fe5Var != null) {
                    fe5Var.g(0, arrayList);
                }
                gv5Var.dismiss();
                return;
            case 20:
                ((hc8) obj).run();
                return;
            case 22:
                ((l06) obj).a.Z1.p();
                return;
            case 26:
                String str = LaunchActivity.C1;
                hm.g((StringBuilder) obj);
                return;
            default:
                dh6 dh6Var = (dh6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", dh6Var.J);
                bundle.putString("ephone", dh6Var.K);
                bundle.putString("phoneFormated", dh6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = dh6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = dh6Var.N;
                dh6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new vg6(dh6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
        }
    }

    public ux4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(ArrayList arrayList) {
    }

    private final void f(ArrayList arrayList) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
