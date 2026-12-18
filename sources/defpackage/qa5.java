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
public final class qa5 implements Continuation, hca, wd, dk2, gb3, n16, yrc, ne1, OnSuccessListener, OnFailureListener, rm9, i68, qm9, df4 {
    public final byte a;
    public final Object b;

    public qa5(jb5 jb5Var, dz1 dz1Var) {
        this.a = (byte) 4;
        this.b = jb5Var;
    }

    @Override
    public final cu6 A0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean B1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        zd6 zd6Var = (zd6) this.b;
        u16 I0 = cm.I0(codVar, false);
        if (!zd6Var.a.equals(I0)) {
            zd6Var.a = I0;
            zd6Var.requestLayout();
        }
        int childCount = zd6Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            c2d.b(zd6Var.getChildAt(i), codVar);
        }
        return codVar;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        kv6 kv6Var = (kv6) this.b;
        kv6Var.setScaleX(cm.U1(1.0f, 1.019f, f));
        kv6Var.setScaleY(cm.U1(1.0f, 1.019f, f));
    }

    @Override
    public final void V1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void a() {
        float f;
        sr8 sr8Var = (sr8) this.b;
        TextView textView = sr8Var.c1;
        boolean a = sr8Var.j0.a();
        ImageView imageView = sr8Var.a1;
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
    public final boolean b(kn4 kn4Var, int i, Bundle bundle) {
        tz2 tz2Var;
        iq iqVar = (iq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((p16) kn4Var.a).e();
                Parcelable parcelable = (Parcelable) ((p16) kn4Var.a).h();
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
        p16 p16Var = (p16) kn4Var.a;
        ClipData clipData = new ClipData(p16Var.getDescription(), new ClipData.Item(p16Var.d()));
        if (i2 >= 31) {
            tz2Var = new sz2(clipData, 2);
        } else {
            uz2 uz2Var = new uz2();
            uz2Var.b = clipData;
            uz2Var.c = (byte) 2;
            tz2Var = uz2Var;
        }
        tz2Var.c(p16Var.f());
        tz2Var.setExtras(bundle);
        if (c2d.j(iqVar, tz2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final cu6 c1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final ib3 createDataSource() {
        return ((gb3) ((ha5) this.b).a).createDataSource();
    }

    @Override
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).r0(i, view);
    }

    @Override
    public final void e() {
        jr5 jr5Var = (jr5) this.b;
        float progress = 1.0f - (jr5Var.w.getProgress() * 0.143f);
        xf0 xf0Var = jr5Var.a;
        xf0Var.setScaleX(progress);
        xf0Var.setScaleY(progress);
        jr5Var.invalidate();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        int i2;
        int g0;
        boolean[] zArr;
        nk6 nk6Var = (nk6) this.b;
        ArrayList arrayList = nk6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            hk6 hk6Var = (hk6) arrayList.get(i);
            int i3 = hk6Var.a;
            int i4 = hk6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && hk6Var.f) {
                    SharedPreferences e1 = ep7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    hwa.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((b3c) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (fk6.f()) {
                    nk6Var.e = d51.b0(nk6Var).M(new yi0(0.1f, j6c.v0(null, j6c.S5, false)), on6.M0(2131748551, null)).j();
                    return;
                } else if (hk6Var.a == 3 && Integer.bitCount(i4) > 1 && (!on6.a0 ? f < view.getMeasuredWidth() - cm.M(75.0f) : f > cm.M(75.0f)) && (g0 = nk6Var.g0(i4)) != -1) {
                    nk6Var.n[g0] = !zArr[g0];
                    nk6Var.k0();
                    nk6Var.j0();
                    return;
                } else {
                    if ((fk6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = fk6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    fk6.i = i2;
                    fk6.k();
                    nk6Var.k0();
                }
            }
            b95.f();
        }
    }

    @Override
    public final long get() {
        return ((sr8) ((hn4) this.b).b).getCaptionsVideoPosition();
    }

    @Override
    public final void o(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                vn5 vn5Var = (vn5) obj;
                xn5 xn5Var = vn5Var.M;
                xn5Var.C0(vn5Var.L);
                if (vn5Var.h == null && !vn5Var.f.e() && vn5Var.b() == 0) {
                    xn5Var.s.e(false, true);
                }
                vn5Var.f();
                return;
            default:
                y46 y46Var = (y46) obj;
                c56 c56Var = y46Var.n;
                c56Var.E0(y46Var.f - 1);
                if (y46Var.h == null && !y46Var.e.e() && y46Var.b() <= 2) {
                    c56Var.s1.e(false, true);
                }
                y46Var.f();
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((ya6) this.b).j(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((za6) this.b).a((String) obj);
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((ho5) obj).g0(true);
                return;
            case 14:
                c56 c56Var = (c56) obj;
                cu6 cu6Var = c56Var.Y1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < cu6Var.m(); i2++) {
                    arrayList.add(ep7.s1(c56Var.a).X1(Long.valueOf(cu6Var.j(i2))));
                }
                rn5 rn5Var = c56Var.e2;
                if (rn5Var != null) {
                    rn5Var.h(0, arrayList);
                }
                c56Var.dismiss();
                return;
            case 17:
                ((hp8) obj).run();
                return;
            case 19:
                ((ia6) obj).a.N1.p();
                return;
            case 23:
                String str = LaunchActivity.G1;
                cm.g((StringBuilder) obj);
                return;
            case 26:
                fr6 fr6Var = (fr6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", fr6Var.M);
                bundle.putString("ephone", fr6Var.N);
                bundle.putString("phoneFormated", fr6Var.P);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = fr6Var.P;
                tL_auth_resetLoginEmail.phone_code_hash = fr6Var.Q;
                fr6Var.d0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new xq6(fr6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                nr6 nr6Var = (nr6) obj;
                nr6Var.H.X1(nr6Var.s, nr6Var.w, nr6Var.x);
                return;
            default:
                gs6 gs6Var = (gs6) obj;
                ut6 ut6Var = gs6Var.K;
                ut6Var.J1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(ut6.I0(ut6Var)).sendRequest(deleteaccount, new ic5(gs6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        pp2 pp2Var = (pp2) this.b;
        pp2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((iq4) ((jq4) pp2Var.d)).c.p().delete();
            return pp2Var.F();
        }
        return task;
    }

    public qa5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(ArrayList arrayList) {
    }

    private final void g(ArrayList arrayList) {
    }

    @Override
    public final void z0(float f, int i) {
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
