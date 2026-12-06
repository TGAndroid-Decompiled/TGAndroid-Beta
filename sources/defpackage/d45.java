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
public final class d45 implements Continuation, t2a, td, ki2, j93, pu5, wgc, od1, OnSuccessListener, OnFailureListener, sd9, by7, rd9, wa4 {
    public final byte a;
    public final Object b;

    public d45(w45 w45Var, p32 p32Var) {
        this.a = (byte) 4;
        this.b = w45Var;
    }

    @Override
    public final qm6 C0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final qm6 V0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void W1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void b() {
        ok5 ok5Var = (ok5) this.b;
        float progress = 1.0f - (ok5Var.w.getProgress() * 0.143f);
        gf0 gf0Var = ok5Var.a;
        gf0Var.setScaleX(progress);
        gf0Var.setScaleY(progress);
        ok5Var.invalidate();
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        int i2;
        int Z;
        boolean[] zArr;
        ed6 ed6Var = (ed6) this.b;
        ArrayList arrayList = ed6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            yc6 yc6Var = (yc6) arrayList.get(i);
            int i3 = yc6Var.a;
            int i4 = yc6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && yc6Var.f) {
                    SharedPreferences e1 = qh7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    fma.x1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((ksb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (wc6.f()) {
                    ed6Var.e = h41.b0(ed6Var).M(new gi0(0.1f, svb.x0(null, svb.Y5, false)), fg6.M0(2131748613, null)).j();
                    return;
                } else if (yc6Var.a == 3 && Integer.bitCount(i4) > 1 && (!fg6.a0 ? f < view.getMeasuredWidth() - ul.M(75.0f) : f > ul.M(75.0f)) && (Z = ed6Var.Z(i4)) != -1) {
                    ed6Var.n[Z] = !zArr[Z];
                    ed6Var.d0();
                    ed6Var.c0();
                    return;
                } else {
                    if ((wc6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = wc6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    wc6.i = i2;
                    wc6.k();
                    ed6Var.d0();
                }
            }
            t25.f();
        }
    }

    @Override
    public final l93 createDataSource() {
        return ((j93) ((bu9) this.b).b).createDataSource();
    }

    @Override
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override
    public final boolean e(kt4 kt4Var, int i, Bundle bundle) {
        zx2 zx2Var;
        zp zpVar = (zp) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ru5) kt4Var.b).g();
                Parcelable parcelable = (Parcelable) ((ru5) kt4Var.b).l();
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
        ru5 ru5Var = (ru5) kt4Var.b;
        ClipData clipData = new ClipData(ru5Var.getDescription(), new ClipData.Item(ru5Var.e()));
        if (i2 >= 31) {
            zx2Var = new yx2(clipData, 2);
        } else {
            ay2 ay2Var = new ay2();
            ay2Var.b = clipData;
            ay2Var.c = (byte) 2;
            zx2Var = ay2Var;
        }
        zx2Var.c(ru5Var.i());
        zx2Var.setExtras(bundle);
        if (gpc.j(zpVar, zx2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final long get() {
        return ((zi8) ((pm4) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final void j() {
        float f;
        zi8 zi8Var = (zi8) this.b;
        TextView textView = zi8Var.Y0;
        boolean a = zi8Var.f0.a();
        ImageView imageView = zi8Var.W0;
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
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void onFailure(Exception exc) {
        ((p36) this.b).n(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((q36) this.b).a((String) obj);
    }

    @Override
    public final void p(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                yg5 yg5Var = (yg5) obj;
                ah5 ah5Var = yg5Var.J;
                ah5Var.u0(yg5Var.I);
                if (yg5Var.h == null && !yg5Var.f.e() && yg5Var.b() == 0) {
                    ah5Var.s.e(false, true);
                }
                yg5Var.f();
                return;
            default:
                rx5 rx5Var = (rx5) obj;
                vx5 vx5Var = rx5Var.n;
                vx5Var.E0(rx5Var.f - 1);
                if (rx5Var.h == null && !rx5Var.e.e() && rx5Var.b() <= 2) {
                    vx5Var.p1.e(false, true);
                }
                rx5Var.f();
                return;
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        yn6 yn6Var = (yn6) this.b;
        yn6Var.setScaleX(ul.T1(1.0f, 1.019f, f));
        yn6Var.setScaleY(ul.T1(1.0f, 1.019f, f));
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((lh5) obj).Z(true);
                return;
            case 14:
                vx5 vx5Var = (vx5) obj;
                qm6 qm6Var = vx5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < qm6Var.m(); i2++) {
                    arrayList.add(qh7.s1(vx5Var.a).X1(Long.valueOf(qm6Var.j(i2))));
                }
                ug5 ug5Var = vx5Var.b2;
                if (ug5Var != null) {
                    ug5Var.g(0, arrayList);
                }
                vx5Var.dismiss();
                return;
            case 17:
                ((og8) obj).run();
                return;
            case 19:
                ((a36) obj).a.J1.p();
                return;
            case 23:
                String str = LaunchActivity.C1;
                ul.g((StringBuilder) obj);
                return;
            case 26:
                vj6 vj6Var = (vj6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", vj6Var.J);
                bundle.putString("ephone", vj6Var.K);
                bundle.putString("phoneFormated", vj6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = vj6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = vj6Var.N;
                vj6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new nj6(vj6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                dk6 dk6Var = (dk6) obj;
                dk6Var.E.O1(dk6Var.s, dk6Var.w, dk6Var.x);
                return;
            default:
                vk6 vk6Var = (vk6) obj;
                im6 im6Var = vk6Var.H;
                im6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(im6.A0(im6Var)).sendRequest(deleteaccount, new v55(vk6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final boolean s1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        vn2 vn2Var = (vn2) this.b;
        vn2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((wl4) ((xl4) vn2Var.d)).c.p().delete();
            return vn2Var.E();
        }
        return task;
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        o66 o66Var = (o66) this.b;
        uu5 I0 = ul.I0(zadVar, false);
        if (!o66Var.a.equals(I0)) {
            o66Var.a = I0;
            o66Var.requestLayout();
        }
        int childCount = o66Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            gpc.b(o66Var.getChildAt(i), zadVar);
        }
        return zadVar;
    }

    public d45(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(ArrayList arrayList) {
    }

    private final void f(ArrayList arrayList) {
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
