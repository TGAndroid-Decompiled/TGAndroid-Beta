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
public final class u25 implements Continuation, k0a, ed, sh2, l83, gt5, dec, wc1, OnSuccessListener, OnFailureListener, jb9, uv7, ib9, z94 {
    public final byte a;
    public final Object b;

    public u25(n35 n35Var, x22 x22Var) {
        this.a = (byte) 4;
        this.b = n35Var;
    }

    @Override
    public final boolean F1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final gl6 G0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void a() {
        fj5 fj5Var = (fj5) this.b;
        float progress = 1.0f - (fj5Var.w.getProgress() * 0.143f);
        ne0 ne0Var = fj5Var.a;
        ne0Var.setScaleX(progress);
        ne0Var.setScaleY(progress);
        fj5Var.invalidate();
    }

    @Override
    public final void a2(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final boolean b(uh4 uh4Var, int i, Bundle bundle) {
        bx2 bx2Var;
        gp gpVar = (gp) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((it5) uh4Var.b).i();
                Parcelable parcelable = (Parcelable) ((it5) uh4Var.b).l();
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
        it5 it5Var = (it5) uh4Var.b;
        ClipData clipData = new ClipData(it5Var.getDescription(), new ClipData.Item(it5Var.g()));
        if (i2 >= 31) {
            bx2Var = new ax2(clipData, 2);
        } else {
            cx2 cx2Var = new cx2();
            cx2Var.b = clipData;
            cx2Var.c = (byte) 2;
            bx2Var = cx2Var;
        }
        bx2Var.c(it5Var.j());
        bx2Var.setExtras(bundle);
        if (lmc.j(gpVar, bx2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).j0(i, view);
    }

    @Override
    public final n83 createDataSource() {
        return ((l83) ((m25) this.b).a).createDataSource();
    }

    @Override
    public final gl6 e1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final long get() {
        return ((tg8) ((fo3) this.b).b).getCaptionsVideoPosition();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int Y;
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
                    vja.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((vpb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (mb6.f()) {
                    ub6Var.e = p31.b0(ub6Var).M(new nh0(0.1f, ctb.w0(null, ctb.Y5, false)), ve6.M0(2131748615, null)).j();
                    return;
                } else if (ob6Var.a == 3 && Integer.bitCount(i4) > 1 && (!ve6.a0 ? f < view.getMeasuredWidth() - gl.M(75.0f) : f > gl.M(75.0f)) && (Y = ub6Var.Y(i4)) != -1) {
                    ub6Var.n[Y] = !zArr[Y];
                    ub6Var.c0();
                    ub6Var.b0();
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
                    ub6Var.c0();
                }
            }
            k15.f();
        }
    }

    @Override
    public final void i() {
        float f;
        tg8 tg8Var = (tg8) this.b;
        TextView textView = tg8Var.o1;
        boolean a = tg8Var.v0.a();
        ImageView imageView = tg8Var.m1;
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
                qf5 qf5Var = (qf5) obj;
                sf5 sf5Var = qf5Var.J;
                sf5Var.t0(qf5Var.I);
                if (qf5Var.h == null && !qf5Var.f.e() && qf5Var.b() == 0) {
                    sf5Var.s.e(false, true);
                }
                qf5Var.f();
                return;
            default:
                jw5 jw5Var = (jw5) obj;
                nw5 nw5Var = jw5Var.n;
                nw5Var.E0(jw5Var.f - 1);
                if (jw5Var.h == null && !jw5Var.e.e() && jw5Var.b() <= 2) {
                    nw5Var.p1.e(false, true);
                }
                jw5Var.f();
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((g26) this.b).o(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((h26) this.b).a((String) obj);
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        f56 f56Var = (f56) this.b;
        lt5 I0 = gl.I0(e8dVar, false);
        if (!f56Var.a.equals(I0)) {
            f56Var.a = I0;
            f56Var.requestLayout();
        }
        int childCount = f56Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            lmc.b(f56Var.getChildAt(i), e8dVar);
        }
        return e8dVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((dg5) obj).Y(true);
                return;
            case 14:
                nw5 nw5Var = (nw5) obj;
                gl6 gl6Var = nw5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < gl6Var.m(); i2++) {
                    arrayList.add(fg7.s1(nw5Var.a).X1(Long.valueOf(gl6Var.j(i2))));
                }
                mf5 mf5Var = nw5Var.b2;
                if (mf5Var != null) {
                    mf5Var.g(0, arrayList);
                }
                nw5Var.dismiss();
                return;
            case 17:
                ((ie8) obj).run();
                return;
            case 19:
                ((r16) obj).a.Z1.p();
                return;
            case 23:
                String str = LaunchActivity.C1;
                gl.g((StringBuilder) obj);
                return;
            case 26:
                li6 li6Var = (li6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", li6Var.J);
                bundle.putString("ephone", li6Var.K);
                bundle.putString("phoneFormated", li6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = li6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = li6Var.N;
                li6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new di6(li6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                ti6 ti6Var = (ti6) obj;
                ti6Var.E.N1(ti6Var.s, ti6Var.w, ti6Var.x);
                return;
            default:
                lj6 lj6Var = (lj6) obj;
                yk6 yk6Var = lj6Var.H;
                yk6Var.A1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                ConnectionsManager.getInstance(yk6.z0(yk6Var)).sendRequest(deleteaccount, new m45(lj6Var, (byte) 7), 10);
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
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        om6 om6Var = (om6) this.b;
        om6Var.setScaleX(gl.S1(1.0f, 1.019f, f));
        om6Var.setScaleY(gl.S1(1.0f, 1.019f, f));
    }

    public u25(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void d(ArrayList arrayList) {
    }

    private final void e(ArrayList arrayList) {
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
