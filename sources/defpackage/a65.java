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
public final class a65 implements Continuation, p4a, vd, aj2, aa3, qw5, hjc, wd1, OnSuccessListener, OnFailureListener, uf9, wz7, tf9, qb4 {
    public final byte a;
    public final Object b;

    public a65(t65 t65Var, p32 p32Var) {
        this.a = (byte) 4;
        this.b = t65Var;
    }

    @Override
    public final uo6 S0() {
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
        pm5 pm5Var = (pm5) this.b;
        float progress = 1.0f - (pm5Var.w.getProgress() * 0.143f);
        mf0 mf0Var = pm5Var.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        pm5Var.invalidate();
    }

    @Override
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).l0(i, view);
    }

    @Override
    public final ca3 createDataSource() {
        return ((aa3) ((yi9) this.b).a).createDataSource();
    }

    @Override
    public final boolean d(xl4 xl4Var, int i, Bundle bundle) {
        ny2 ny2Var;
        hq hqVar = (hq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((sw5) xl4Var.b).h();
                Parcelable parcelable = (Parcelable) ((sw5) xl4Var.b).j();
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
        sw5 sw5Var = (sw5) xl4Var.b;
        ClipData clipData = new ClipData(sw5Var.getDescription(), new ClipData.Item(sw5Var.e()));
        if (i2 >= 31) {
            ny2Var = new my2(clipData, 2);
        } else {
            oy2 oy2Var = new oy2();
            oy2Var.b = clipData;
            oy2Var.c = (byte) 2;
            ny2Var = oy2Var;
        }
        ny2Var.c(sw5Var.i());
        ny2Var.setExtras(bundle);
        if (trc.j(hqVar, ny2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        int i2;
        int a0;
        boolean[] zArr;
        hf6 hf6Var = (hf6) this.b;
        ArrayList arrayList = hf6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            bf6 bf6Var = (bf6) arrayList.get(i);
            int i3 = bf6Var.a;
            int i4 = bf6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && bf6Var.f) {
                    SharedPreferences e1 = mj7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    hoa.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((yub) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (ze6.f()) {
                    hf6Var.e = m41.b0(hf6Var).M(new mi0(0.1f, eyb.v0(null, eyb.S5, false)), ii6.M0(2131748587, null)).j();
                    return;
                } else if (bf6Var.a == 3 && Integer.bitCount(i4) > 1 && (!ii6.a0 ? f < view.getMeasuredWidth() - bm.M(75.0f) : f > bm.M(75.0f)) && (a0 = hf6Var.a0(i4)) != -1) {
                    hf6Var.n[a0] = !zArr[a0];
                    hf6Var.e0();
                    hf6Var.d0();
                    return;
                } else {
                    if ((ze6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = ze6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    ze6.i = i2;
                    ze6.k();
                    hf6Var.e0();
                }
            }
            m45.f();
        }
    }

    @Override
    public final long get() {
        return ((zk8) ((w64) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final void i() {
        float f;
        zk8 zk8Var = (zk8) this.b;
        TextView textView = zk8Var.Z0;
        boolean a = zk8Var.g0.a();
        ImageView imageView = zk8Var.X0;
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
                ((mj5) obj).a0(true);
                return;
            case 14:
                xz5 xz5Var = (xz5) obj;
                uo6 uo6Var = xz5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < uo6Var.m(); i2++) {
                    arrayList.add(mj7.s1(xz5Var.a).X1(Long.valueOf(uo6Var.j(i2))));
                }
                wi5 wi5Var = xz5Var.b2;
                if (wi5Var != null) {
                    wi5Var.f(0, arrayList);
                }
                xz5Var.dismiss();
                return;
            case 17:
                ((pi8) obj).run();
                return;
            case 19:
                ((c56) obj).a.K1.p();
                return;
            case 23:
                String str = LaunchActivity.D1;
                bm.g((StringBuilder) obj);
                return;
            case 26:
                yl6 yl6Var = (yl6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", yl6Var.J);
                bundle.putString("ephone", yl6Var.K);
                bundle.putString("phoneFormated", yl6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = yl6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = yl6Var.N;
                yl6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new ql6(yl6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                gm6 gm6Var = (gm6) obj;
                gm6Var.E.Q1(gm6Var.s, gm6Var.w, gm6Var.x);
                return;
            default:
                zm6 zm6Var = (zm6) obj;
                lo6 lo6Var = zm6Var.H;
                lo6Var.C1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(lo6.B0(lo6Var)).sendRequest(deleteaccount, new s75(zm6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((r56) this.b).k(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((s56) this.b).a((String) obj);
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        s86 s86Var = (s86) this.b;
        vw5 I0 = bm.I0(pddVar, false);
        if (!s86Var.a.equals(I0)) {
            s86Var.a = I0;
            s86Var.requestLayout();
        }
        int childCount = s86Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            trc.b(s86Var.getChildAt(i), pddVar);
        }
        return pddVar;
    }

    @Override
    public final void s(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                aj5 aj5Var = (aj5) obj;
                cj5 cj5Var = aj5Var.J;
                cj5Var.v0(aj5Var.I);
                if (aj5Var.h == null && !aj5Var.f.e() && aj5Var.b() == 0) {
                    cj5Var.s.e(false, true);
                }
                aj5Var.f();
                return;
            default:
                tz5 tz5Var = (tz5) obj;
                xz5 xz5Var = tz5Var.n;
                xz5Var.E0(tz5Var.f - 1);
                if (tz5Var.h == null && !tz5Var.e.e() && tz5Var.b() <= 2) {
                    xz5Var.p1.e(false, true);
                }
                tz5Var.f();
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
        bq6 bq6Var = (bq6) this.b;
        bq6Var.setScaleX(bm.U1(1.0f, 1.019f, f));
        bq6Var.setScaleY(bm.U1(1.0f, 1.019f, f));
    }

    @Override
    public final uo6 u1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public a65(Object obj, byte b) {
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
