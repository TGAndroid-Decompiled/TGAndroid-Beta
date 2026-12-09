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
public final class c35 implements vd, Continuation, o3a, oi2, o93, tv5, qhc, td1, OnSuccessListener, OnFailureListener, xe9, gz7, we9 {
    public final byte a;
    public final Object b;

    public c35(a65 a65Var, t32 t32Var) {
        this.a = (byte) 5;
        this.b = a65Var;
    }

    @Override
    public final boolean D1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final wn6 E0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void Y1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final wn6 Z0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void a() {
        sl5 sl5Var = (sl5) this.b;
        float progress = 1.0f - (sl5Var.w.getProgress() * 0.143f);
        lf0 lf0Var = sl5Var.a;
        lf0Var.setScaleX(progress);
        lf0Var.setScaleY(progress);
        sl5Var.invalidate();
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        int i2;
        int Z;
        boolean[] zArr;
        je6 je6Var = (je6) this.b;
        ArrayList arrayList = je6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            de6 de6Var = (de6) arrayList.get(i);
            int i3 = de6Var.a;
            int i4 = de6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && de6Var.f) {
                    SharedPreferences e1 = xi7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    bna.x1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((gtb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (be6.f()) {
                    je6Var.e = m41.b0(je6Var).M(new li0(0.1f, nwb.x0(null, nwb.Y5, false)), kh6.M0(2131748604, null)).j();
                    return;
                } else if (de6Var.a == 3 && Integer.bitCount(i4) > 1 && (!kh6.a0 ? f < view.getMeasuredWidth() - bm.M(75.0f) : f > bm.M(75.0f)) && (Z = je6Var.Z(i4)) != -1) {
                    je6Var.n[Z] = !zArr[Z];
                    je6Var.d0();
                    je6Var.c0();
                    return;
                } else {
                    if ((be6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = be6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    be6.i = i2;
                    be6.k();
                    je6Var.d0();
                }
            }
            y35.f();
        }
    }

    @Override
    public final q93 createDataSource() {
        return ((o93) ((xu9) this.b).b).createDataSource();
    }

    @Override
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override
    public final boolean e(wr3 wr3Var, int i, Bundle bundle) {
        ey2 ey2Var;
        gq gqVar = (gq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((vv5) wr3Var.b).g();
                Parcelable parcelable = (Parcelable) ((vv5) wr3Var.b).l();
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
        vv5 vv5Var = (vv5) wr3Var.b;
        ClipData clipData = new ClipData(vv5Var.getDescription(), new ClipData.Item(vv5Var.e()));
        if (i2 >= 31) {
            ey2Var = new dy2(clipData, 2);
        } else {
            fy2 fy2Var = new fy2();
            fy2Var.b = clipData;
            fy2Var.c = (byte) 2;
            ey2Var = fy2Var;
        }
        ey2Var.c(vv5Var.h());
        ey2Var.setExtras(bundle);
        if (aqc.j(gqVar, ey2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        w76 w76Var = (w76) this.b;
        yv5 I0 = bm.I0(sbdVar, false);
        if (!w76Var.a.equals(I0)) {
            w76Var.a = I0;
            w76Var.requestLayout();
        }
        int childCount = w76Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            aqc.b(w76Var.getChildAt(i), sbdVar);
        }
        return sbdVar;
    }

    @Override
    public final long get() {
        return ((ek8) ((cv4) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final void h() {
        float f;
        ek8 ek8Var = (ek8) this.b;
        TextView textView = ek8Var.Y0;
        boolean a = ek8Var.f0.a();
        ImageView imageView = ek8Var.W0;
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
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e35) obj).z0();
                return;
            case 10:
                ((pi5) obj).Z(true);
                return;
            case 15:
                az5 az5Var = (az5) obj;
                wn6 wn6Var = az5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < wn6Var.m(); i2++) {
                    arrayList.add(xi7.s1(az5Var.a).X1(Long.valueOf(wn6Var.j(i2))));
                }
                yh5 yh5Var = az5Var.b2;
                if (yh5Var != null) {
                    yh5Var.h(0, arrayList);
                }
                az5Var.dismiss();
                return;
            case 18:
                ((th8) obj).run();
                return;
            case 20:
                ((f46) obj).a.J1.p();
                return;
            case 24:
                String str = LaunchActivity.C1;
                bm.g((StringBuilder) obj);
                return;
            case 27:
                al6 al6Var = (al6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", al6Var.J);
                bundle.putString("ephone", al6Var.K);
                bundle.putString("phoneFormated", al6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = al6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = al6Var.N;
                al6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new sk6(al6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 28:
                il6 il6Var = (il6) obj;
                il6Var.E.P1(il6Var.s, il6Var.w, il6Var.x);
                return;
            default:
                bm6 bm6Var = (bm6) obj;
                nn6 nn6Var = bm6Var.H;
                nn6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(nn6.A0(nn6Var)).sendRequest(deleteaccount, new z65(bm6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((v46) this.b).l(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((w46) this.b).a((String) obj);
    }

    @Override
    public final void p(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ci5 ci5Var = (ci5) obj;
                ei5 ei5Var = ci5Var.J;
                ei5Var.u0(ci5Var.I);
                if (ci5Var.h == null && !ci5Var.f.e() && ci5Var.b() == 0) {
                    ei5Var.s.e(false, true);
                }
                ci5Var.f();
                return;
            default:
                wy5 wy5Var = (wy5) obj;
                az5 az5Var = wy5Var.n;
                az5Var.E0(wy5Var.f - 1);
                if (wy5Var.h == null && !wy5Var.e.e() && wy5Var.b() <= 2) {
                    az5Var.p1.e(false, true);
                }
                wy5Var.f();
                return;
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        ao2 ao2Var = (ao2) this.b;
        ao2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((am4) ((bm4) ao2Var.d)).c.p().delete();
            return ao2Var.F();
        }
        return task;
    }

    public c35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(ArrayList arrayList) {
    }

    private final void f(ArrayList arrayList) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
