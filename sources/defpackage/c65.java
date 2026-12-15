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
public final class c65 implements Continuation, r4a, vd, aj2, aa3, sw5, jjc, wd1, OnSuccessListener, OnFailureListener, wf9, yz7, vf9, qb4 {
    public final byte a;
    public final Object b;

    public c65(v65 v65Var, p32 p32Var) {
        this.a = (byte) 4;
        this.b = v65Var;
    }

    @Override
    public final wo6 S0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean T1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final void a() {
        rm5 rm5Var = (rm5) this.b;
        float progress = 1.0f - (rm5Var.w.getProgress() * 0.143f);
        mf0 mf0Var = rm5Var.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        rm5Var.invalidate();
    }

    @Override
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).l0(i, view);
    }

    @Override
    public final ca3 createDataSource() {
        return ((aa3) ((aj9) this.b).a).createDataSource();
    }

    @Override
    public final boolean d(xl4 xl4Var, int i, Bundle bundle) {
        ny2 ny2Var;
        hq hqVar = (hq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((uw5) xl4Var.b).h();
                Parcelable parcelable = (Parcelable) ((uw5) xl4Var.b).j();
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
        uw5 uw5Var = (uw5) xl4Var.b;
        ClipData clipData = new ClipData(uw5Var.getDescription(), new ClipData.Item(uw5Var.e()));
        if (i2 >= 31) {
            ny2Var = new my2(clipData, 2);
        } else {
            oy2 oy2Var = new oy2();
            oy2Var.b = clipData;
            oy2Var.c = (byte) 2;
            ny2Var = oy2Var;
        }
        ny2Var.c(uw5Var.i());
        ny2Var.setExtras(bundle);
        if (vrc.j(hqVar, ny2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        int i2;
        int a0;
        boolean[] zArr;
        jf6 jf6Var = (jf6) this.b;
        ArrayList arrayList = jf6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            df6 df6Var = (df6) arrayList.get(i);
            int i3 = df6Var.a;
            int i4 = df6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && df6Var.f) {
                    SharedPreferences e1 = oj7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    joa.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((avb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (bf6.f()) {
                    jf6Var.e = m41.b0(jf6Var).M(new mi0(0.1f, gyb.v0(null, gyb.S5, false)), ki6.M0(2131748587, null)).j();
                    return;
                } else if (df6Var.a == 3 && Integer.bitCount(i4) > 1 && (!ki6.a0 ? f < view.getMeasuredWidth() - bm.M(75.0f) : f > bm.M(75.0f)) && (a0 = jf6Var.a0(i4)) != -1) {
                    jf6Var.n[a0] = !zArr[a0];
                    jf6Var.e0();
                    jf6Var.d0();
                    return;
                } else {
                    if ((bf6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = bf6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    bf6.i = i2;
                    bf6.k();
                    jf6Var.e0();
                }
            }
            o45.f();
        }
    }

    @Override
    public final long get() {
        return ((bl8) ((w64) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final void i() {
        float f;
        bl8 bl8Var = (bl8) this.b;
        TextView textView = bl8Var.Z0;
        boolean a = bl8Var.g0.a();
        ImageView imageView = bl8Var.X0;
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
    public final void l2(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((oj5) obj).a0(true);
                return;
            case 14:
                zz5 zz5Var = (zz5) obj;
                wo6 wo6Var = zz5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < wo6Var.m(); i2++) {
                    arrayList.add(oj7.s1(zz5Var.a).X1(Long.valueOf(wo6Var.j(i2))));
                }
                yi5 yi5Var = zz5Var.b2;
                if (yi5Var != null) {
                    yi5Var.f(0, arrayList);
                }
                zz5Var.dismiss();
                return;
            case 17:
                ((ri8) obj).run();
                return;
            case 19:
                ((e56) obj).a.K1.p();
                return;
            case 23:
                String str = LaunchActivity.D1;
                bm.g((StringBuilder) obj);
                return;
            case 26:
                am6 am6Var = (am6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", am6Var.J);
                bundle.putString("ephone", am6Var.K);
                bundle.putString("phoneFormated", am6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = am6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = am6Var.N;
                am6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new sl6(am6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                im6 im6Var = (im6) obj;
                im6Var.E.Q1(im6Var.s, im6Var.w, im6Var.x);
                return;
            default:
                bn6 bn6Var = (bn6) obj;
                no6 no6Var = bn6Var.H;
                no6Var.C1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(no6.B0(no6Var)).sendRequest(deleteaccount, new u75(bn6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((t56) this.b).k(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((u56) this.b).a((String) obj);
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        u86 u86Var = (u86) this.b;
        xw5 I0 = bm.I0(rddVar, false);
        if (!u86Var.a.equals(I0)) {
            u86Var.a = I0;
            u86Var.requestLayout();
        }
        int childCount = u86Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            vrc.b(u86Var.getChildAt(i), rddVar);
        }
        return rddVar;
    }

    @Override
    public final void s(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                cj5 cj5Var = (cj5) obj;
                ej5 ej5Var = cj5Var.J;
                ej5Var.v0(cj5Var.I);
                if (cj5Var.h == null && !cj5Var.f.e() && cj5Var.b() == 0) {
                    ej5Var.s.e(false, true);
                }
                cj5Var.f();
                return;
            default:
                vz5 vz5Var = (vz5) obj;
                zz5 zz5Var = vz5Var.n;
                zz5Var.E0(vz5Var.f - 1);
                if (vz5Var.h == null && !vz5Var.e.e() && vz5Var.b() <= 2) {
                    zz5Var.p1.e(false, true);
                }
                vz5Var.f();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        mo2 mo2Var = (mo2) this.b;
        mo2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((rm4) ((sm4) mo2Var.d)).c.v().delete();
            return mo2Var.F();
        }
        return task;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        dq6 dq6Var = (dq6) this.b;
        dq6Var.setScaleX(bm.U1(1.0f, 1.019f, f));
        dq6Var.setScaleY(bm.U1(1.0f, 1.019f, f));
    }

    @Override
    public final wo6 u1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public c65(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(ArrayList arrayList) {
    }

    private final void e(ArrayList arrayList) {
    }

    @Override
    public final void E(float f, int i) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
