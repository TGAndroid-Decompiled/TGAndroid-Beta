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
public final class p35 implements Continuation, b1a, nd, gi2, f93, bu5, afc, jd1, OnSuccessListener, OnFailureListener, cc9, lw7, bc9, ta4 {
    public final byte a;
    public final Object b;

    public p35(i45 i45Var, l32 l32Var) {
        this.a = (byte) 4;
        this.b = i45Var;
    }

    @Override
    public final boolean C1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        in6 in6Var = (in6) this.b;
        in6Var.setScaleX(pl.T1(1.0f, 1.019f, f));
        in6Var.setScaleY(pl.T1(1.0f, 1.019f, f));
    }

    @Override
    public final bm6 D0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final boolean a(do4 do4Var, int i, Bundle bundle) {
        vx2 vx2Var;
        up upVar = (up) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((du5) do4Var.b).h();
                Parcelable parcelable = (Parcelable) ((du5) do4Var.b).l();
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
        du5 du5Var = (du5) do4Var.b;
        ClipData clipData = new ClipData(du5Var.getDescription(), new ClipData.Item(du5Var.f()));
        if (i2 >= 31) {
            vx2Var = new ux2(clipData, 2);
        } else {
            wx2 wx2Var = new wx2();
            wx2Var.b = clipData;
            wx2Var.c = (byte) 2;
            vx2Var = wx2Var;
        }
        vx2Var.c(du5Var.i());
        vx2Var.setExtras(bundle);
        if (knc.j(upVar, vx2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final bm6 a1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void b() {
        ak5 ak5Var = (ak5) this.b;
        float progress = 1.0f - (ak5Var.w.getProgress() * 0.143f);
        bf0 bf0Var = ak5Var.a;
        bf0Var.setScaleX(progress);
        bf0Var.setScaleY(progress);
        ak5Var.invalidate();
    }

    @Override
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override
    public final h93 createDataSource() {
        return ((f93) ((vu2) this.b).a).createDataSource();
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final long get() {
        return ((kh8) ((ap3) this.b).b).getCaptionsVideoPosition();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int Z;
        boolean[] zArr;
        pc6 pc6Var = (pc6) this.b;
        ArrayList arrayList = pc6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            jc6 jc6Var = (jc6) arrayList.get(i);
            int i3 = jc6Var.a;
            int i4 = jc6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && jc6Var.f) {
                    SharedPreferences e1 = ah7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    mka.x1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((qqb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (hc6.f()) {
                    pc6Var.e = c41.b0(pc6Var).M(new bi0(0.1f, wtb.w0(null, wtb.Y5, false)), qf6.M0(2131748612, null)).j();
                    return;
                } else if (jc6Var.a == 3 && Integer.bitCount(i4) > 1 && (!qf6.a0 ? f < view.getMeasuredWidth() - pl.M(75.0f) : f > pl.M(75.0f)) && (Z = pc6Var.Z(i4)) != -1) {
                    pc6Var.n[Z] = !zArr[Z];
                    pc6Var.d0();
                    pc6Var.c0();
                    return;
                } else {
                    if ((hc6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = hc6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    hc6.i = i2;
                    hc6.k();
                    pc6Var.d0();
                }
            }
            f25.f();
        }
    }

    @Override
    public final void i() {
        float f;
        kh8 kh8Var = (kh8) this.b;
        TextView textView = kh8Var.s1;
        boolean a = kh8Var.z0.a();
        ImageView imageView = kh8Var.q1;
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
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((yg5) obj).Z(true);
                return;
            case 14:
                ix5 ix5Var = (ix5) obj;
                bm6 bm6Var = ix5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < bm6Var.m(); i2++) {
                    arrayList.add(ah7.s1(ix5Var.a).X1(Long.valueOf(bm6Var.j(i2))));
                }
                hg5 hg5Var = ix5Var.b2;
                if (hg5Var != null) {
                    hg5Var.g(0, arrayList);
                }
                ix5Var.dismiss();
                return;
            case 17:
                ((ze8) obj).run();
                return;
            case 19:
                ((m26) obj).a.d2.p();
                return;
            case 23:
                String str = LaunchActivity.C1;
                pl.g((StringBuilder) obj);
                return;
            case 26:
                gj6 gj6Var = (gj6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", gj6Var.J);
                bundle.putString("ephone", gj6Var.K);
                bundle.putString("phoneFormated", gj6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = gj6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = gj6Var.N;
                gj6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new yi6(gj6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                oj6 oj6Var = (oj6) obj;
                oj6Var.E.O1(oj6Var.s, oj6Var.w, oj6Var.x);
                return;
            default:
                gk6 gk6Var = (gk6) obj;
                tl6 tl6Var = gk6Var.H;
                tl6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(tl6.A0(tl6Var)).sendRequest(deleteaccount, new h55(gk6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final void o(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                lg5 lg5Var = (lg5) obj;
                ng5 ng5Var = lg5Var.J;
                ng5Var.u0(lg5Var.I);
                if (lg5Var.h == null && !lg5Var.f.e() && lg5Var.b() == 0) {
                    ng5Var.s.e(false, true);
                }
                lg5Var.f();
                return;
            default:
                ex5 ex5Var = (ex5) obj;
                ix5 ix5Var = ex5Var.n;
                ix5Var.E0(ex5Var.f - 1);
                if (ex5Var.h == null && !ex5Var.e.e() && ex5Var.b() <= 2) {
                    ix5Var.p1.e(false, true);
                }
                ex5Var.f();
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((b36) this.b).l(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((c36) this.b).a((String) obj);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        a66 a66Var = (a66) this.b;
        gu5 I0 = pl.I0(d9dVar, false);
        if (!a66Var.a.equals(I0)) {
            a66Var.a = I0;
            a66Var.requestLayout();
        }
        int childCount = a66Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            knc.b(a66Var.getChildAt(i), d9dVar);
        }
        return d9dVar;
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        sn2 sn2Var = (sn2) this.b;
        sn2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((kl4) ((ll4) sn2Var.d)).c.m().delete();
            return sn2Var.E();
        }
        return task;
    }

    public p35(Object obj, byte b) {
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
