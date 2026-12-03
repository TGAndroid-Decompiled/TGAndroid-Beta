package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class fw8 implements w70, vmc, rk9, vn9, ll9, ga4, flc, a1a, d4a, hr5, OnCompleteListener, yx4, e9, rb8, bf9, OnSuccessListener {
    public final byte a;
    public Object b;

    public fw8(Context context) {
        boolean isEmpty;
        this.a = (byte) 17;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    synchronized (this) {
                        isEmpty = sharedPreferences.getAll().isEmpty();
                    }
                    if (!isEmpty) {
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        k();
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public final int A() {
        return ((zc9) this.b).F();
    }

    @Override
    public final void B() {
        ((ga4) this.b).B();
    }

    @Override
    public final void B1() {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null) {
                    xn9 xn9Var = rn9Var.a;
                    km9 km9Var = xn9Var.R3;
                    if (km9Var != null) {
                        km9Var.g();
                    }
                    xn9Var.p3.onContentChanged();
                    return;
                }
                return;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null) {
                    xn9 xn9Var2 = qn9Var.a;
                    km9 km9Var2 = xn9Var2.R3;
                    if (km9Var2 != null) {
                        km9Var2.g();
                    }
                    xn9Var2.p3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean C1(int i) {
        if (i == ((vja) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final Object D(sj9 sj9Var) {
        cy9 cy9Var = (cy9) this.b;
        cy9Var.a = sj9Var;
        return cy9Var;
    }

    @Override
    public final zl6 D0() {
        return null;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        k79 y;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
            y.J(0, false, false);
            ol.d3(new am1(y, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final yrb E0() {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var == null) {
                    return null;
                }
                return rn9Var.a.getTextSelectionHelper();
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var == null) {
                    return null;
                }
                return qn9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final boolean F(ml9 ml9Var) {
        return false;
    }

    @Override
    public final void I() {
        gm9 gm9Var = (gm9) this.b;
        int i = 0;
        gm9Var.z0(false, true);
        int i2 = gm9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        gm9Var.C0(i, true);
    }

    @Override
    public final by5 J(View view) {
        return by5.K((gm9) this.b, view);
    }

    @Override
    public final int K() {
        zc9 zc9Var = (zc9) this.b;
        return zc9Var.n - zc9Var.B();
    }

    @Override
    public final void L() {
        gm9 gm9Var = (gm9) this.b;
        gm9Var.E0();
        bk3 bk3Var = gm9Var.z0;
        if (bk3Var == null) {
            return;
        }
        bk3Var.setLocked(gm9Var.j0());
    }

    @Override
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null && charSequence != null && charSequence.length() > 0) {
                    rn9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null && charSequence != null && charSequence.length() > 0) {
                    qn9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        fn9 fn9Var = ((gr9) this.b).F;
        if (fn9Var != null && charSequence != null && charSequence.length() > 0) {
            fn9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.Z6;
        long a = profileActivity.a();
        profileActivity.getMessagesController().U4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        if (userFull != null) {
            i3 = userFull.ttl_period;
        } else {
            i3 = profileActivity.v2.ttl_period;
        }
        undoView.k(a, i2, X1, Integer.valueOf(i3), null, null);
    }

    @Override
    public final void O(Editable editable) {
        gr9 gr9Var = (gr9) this.b;
        jl0 jl0Var = gr9Var.a;
        if (jl0Var != null) {
            jl0Var.s = true;
            jl0Var.r = gr9Var.r.r2;
        }
        gr9Var.w();
        fn9 fn9Var = gr9Var.F;
        if (fn9Var != null && gr9Var.a != null) {
            fn9Var.a();
        }
    }

    @Override
    public final void Q() {
        ((ProfileActivity) this.b).presentFragment(new t70());
        dismiss();
    }

    @Override
    public final View R(int i) {
        return ((zc9) this.b).q(i);
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final xrb S0() {
        switch (this.a) {
            case 6:
                return (hk9) this.b;
            default:
                return (uo9) this.b;
        }
    }

    @Override
    public final int T(View view) {
        return zc9.v(view) + ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final void U(un9 un9Var, View view) {
        gm9 gm9Var = (gm9) this.b;
        by5 K = by5.K(gm9Var, view);
        K.b0 = true;
        gm9Var.y0 = ko9.c(K, gm9Var, gm9Var.getParentActivity(), gm9Var.getResourceProvider(), un9Var, false);
    }

    public final void V(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final jl0 Y0() {
        switch (this.a) {
            case 6:
                return ((hk9) this.b).a;
            default:
                return ((uo9) this.b).a;
        }
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        gm9 gm9Var = (gm9) this.b;
        FrameLayout frameLayout = gm9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        gm9Var.z0(z, true);
        return z;
    }

    @Override
    public final zl6 a1() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        xed xedVar = new xed((TaskCompletionSource) obj2);
        ufd ufdVar = (ufd) ((afd) obj).k();
        Parcel e = ufdVar.e();
        int i = ffd.a;
        e.writeStrongBinder(xedVar);
        ffd.c(e, (fi0) this.b);
        ufdVar.f(e, 1);
    }

    @Override
    public final void b(tr9 tr9Var, String str) {
        gm9 gm9Var = (gm9) this.b;
        n3c n3cVar = gm9Var.A0;
        if (n3cVar == null) {
            n3cVar = new n3c(new ik9(this, (byte) 2), gm9Var.getResourceProvider());
            gm9Var.A0 = n3cVar;
        }
        n3cVar.e(tr9Var, str);
    }

    @Override
    public final void c(int i) {
        ((gm9) this.b).q0(74, i);
    }

    @Override
    public final void d() {
        int i;
        gm9 gm9Var = (gm9) this.b;
        ln9 ln9Var = gm9Var.Q.v3;
        if (ln9Var != null && ln9Var.w() && gm9Var.Q.L4()) {
            i = 1;
        } else {
            i = 0;
        }
        gm9Var.C0(i, true);
        gm9Var.D0();
        gm9Var.B0();
    }

    @Override
    public final boolean d1() {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var == null || !rn9Var.a.c5()) {
                    return false;
                }
                return true;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var == null || !qn9Var.a.c5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void dismiss() {
        ((ProfileActivity) this.b).T0.U(null, null);
    }

    @Override
    public final void e(ml9 ml9Var) {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null) {
                    xn9 xn9Var = rn9Var.a;
                    xn9Var.p4(ml9Var);
                    xn9Var.p3.g(ml9Var, true);
                    return;
                }
                return;
            case 7:
            default:
                fn9 fn9Var = ((gr9) this.b).F;
                if (fn9Var != null) {
                    xn9 xn9Var2 = fn9Var.a;
                    xn9Var2.p4(ml9Var);
                    xn9Var2.p3.g(ml9Var, true);
                    return;
                }
                return;
            case 8:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null) {
                    xn9 xn9Var3 = qn9Var.a;
                    xn9Var3.p4(ml9Var);
                    xn9Var3.p3.g(ml9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final u7c e0(int i, int i2) {
        u7c e0 = ((ga4) this.b).e0(i, i2);
        if (i2 != 1) {
            return e0;
        }
        return new qr4(e0);
    }

    @Override
    public final void f() {
        gm9 gm9Var = (gm9) this.b;
        gm9Var.J0 = gm9Var.L0;
        gm9Var.z0(false, false);
        gm9Var.C0(2, true);
    }

    @Override
    public final void f2() {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null) {
                    rn9Var.a.d4();
                    return;
                }
                return;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null) {
                    qn9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        jic jicVar;
        tsa tsaVar = (tsa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(tsaVar.s)) {
                sb.append(tsaVar.s);
            }
            ssa ssaVar = tsaVar.r;
            if (ssaVar != null && (jicVar = ssaVar.e) != null) {
                CharSequence charSequence = (CharSequence) jicVar.g(0, Integer.valueOf(tsaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) tsaVar.r.e.g(-1, Integer.valueOf(tsaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) tsaVar.r.e.g(1, Integer.valueOf(tsaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            ue4.g(th, true);
            return tsaVar.s;
        }
    }

    @Override
    public final boolean h() {
        gr9 gr9Var = (gr9) this.b;
        fn9 fn9Var = gr9Var.F;
        if (fn9Var != null && gr9Var.a != null) {
            return fn9Var.a.c5();
        }
        return false;
    }

    @Override
    public final boolean i() {
        if (((u3a) this.b).W.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int i0() {
        ssa ssaVar = ((tsa) this.b).r;
        if (ssaVar == null) {
            return 0;
        }
        int[] iArr = ssaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * ssaVar.d;
        }
        return ssaVar.a() - ssaVar.b();
    }

    public final defpackage.no3 j(defpackage.aj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw8.j(aj2):no3");
    }

    public final synchronized void k() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final void m(jl0 jl0Var) {
        gm9 gm9Var = (gm9) this.b;
        if (jl0Var != null && (jl0Var.b instanceof TL_iv.pageBlockMap) && ol.I1(gm9Var)) {
            w22 w22Var = new w22(gm9Var.getParentActivity(), gm9Var, false, false, false, gm9Var.getResourceProvider());
            w22Var.d3 = new jqf((byte) 24);
            w22Var.Q0 = true;
            w22Var.B2.setVisibility(8);
            w22Var.v4 = new n98(gm9Var, jl0Var, w22Var, (byte) 6);
            w22Var.v0();
            w22Var.show();
        }
    }

    @Override
    public final void m0(j4a j4aVar) {
        ((ga4) this.b).m0(j4aVar);
    }

    @Override
    public final void n(boolean z, float f) {
        int[] iArr;
        int round;
        tsa tsaVar = (tsa) this.b;
        ssa ssaVar = tsaVar.r;
        if (ssaVar != null && tsaVar.n != null) {
            if (ssaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), tsaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), tsaVar.r.c.length - 1, 0);
                int[] iArr2 = tsaVar.r.c;
                round = Math.round(ol.V1(Math.round(((float) (length - Math.floor(length))) * tsaVar.r.d) / tsaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((tsaVar.r.a() - tsaVar.r.b()) * f) + ssaVar.b());
            }
            int i = tsaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = tsaVar.f;
            if (i2 != round) {
                if (tsaVar.c(i2) != tsaVar.c(round)) {
                    ol.X3(tsaVar.e);
                }
                tsaVar.f = round;
                tsaVar.e(round, true);
                pic picVar = tsaVar.n;
                if (picVar != null) {
                    picVar.a(Integer.valueOf(tsaVar.f));
                }
            }
        }
    }

    @Override
    public final void o(int i) {
        vja vjaVar = (vja) this.b;
        yja yjaVar = vjaVar.L;
        vjaVar.s = i;
        if (vjaVar.w != i) {
            vjaVar.d.clear();
        }
        int i2 = vjaVar.K;
        if (vjaVar.b() == 0 && !vjaVar.e.e() && !vjaVar.J) {
            yjaVar.H1.e(false, true);
        } else {
            yjaVar.o2.b(i2);
        }
        vjaVar.f();
        int i3 = yja.P2;
        yjaVar.y0(true);
    }

    @Override
    public final void o1(int i, int i2) {
        km9 km9Var;
        km9 km9Var2;
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null && (km9Var = rn9Var.a.R3) != null) {
                    km9Var.f(i, i2);
                    return;
                }
                return;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null && (km9Var2 = qn9Var.a.R3) != null) {
                    km9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        vb1 vb1Var = (vb1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                vb1Var.m(null);
                return;
            } else {
                vb1Var.resumeWith(task.getResult());
                return;
            }
        }
        vb1Var.resumeWith(new qj9(exception));
    }

    @Override
    public final void onContentChanged() {
        gm9 gm9Var = (gm9) this.b;
        if (gm9Var.z0 != null) {
            boolean p3 = gm9Var.Q.p3();
            gm9Var.M0 = p3;
            gm9Var.z0.h(p3);
            gm9Var.z0.invalidate();
        }
        bk3 bk3Var = gm9Var.z0;
        if (bk3Var != null) {
            bk3Var.setLocked(gm9Var.j0());
        }
        Runnable runnable = gm9Var.N0;
        ol.r(runnable);
        ol.e3(runnable, 1000L);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((mwb) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mwb mwbVar = (mwb) this.b;
        Scroller scroller = mwbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            mwbVar.c.fling((int) mwbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) mwbVar.Y1, 0, Integer.MAX_VALUE);
            mwbVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mwb mwbVar = (mwb) this.b;
        Scroller scroller = mwbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        mwbVar.Z1 = Utilities.i(mwbVar.Z1 + f, mwbVar.Y1, 0.0f);
        mwbVar.X0();
        mwbVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        ipd ipdVar = (ipd) this.b;
        ipdVar.h = (tfa) obj;
        ta1 ta1Var = ipdVar.g;
        if (ta1Var != null) {
            ta1Var.a();
        }
    }

    @Override
    public final void p(int i, int i2) {
        km9 km9Var;
        gr9 gr9Var = (gr9) this.b;
        fn9 fn9Var = gr9Var.F;
        if (fn9Var != null && gr9Var.a != null && (km9Var = fn9Var.a.R3) != null) {
            km9Var.f(i, i2);
        }
    }

    @Override
    public final void q() {
        switch (this.a) {
            case 6:
                hk9 hk9Var = (hk9) this.b;
                rn9 rn9Var = hk9Var.P;
                if (rn9Var != null) {
                    rn9Var.a.a4(hk9Var.a);
                    return;
                }
                return;
            default:
                uo9 uo9Var = (uo9) this.b;
                qn9 qn9Var = uo9Var.O;
                if (qn9Var != null) {
                    qn9Var.a.a4(uo9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final int r(View view) {
        return zc9.y(view) - ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void s(ml9 ml9Var, int i, int i2) {
        fn9 fn9Var;
        yrb textSelectionHelper;
        gr9 gr9Var = (gr9) this.b;
        if (!gr9Var.H && i != i2 && (fn9Var = gr9Var.F) != null && (textSelectionHelper = fn9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != gr9Var) {
                gr9Var.post(new f01(this, ml9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void t(boolean z, float[] fArr) {
        ((u3a) this.b).W.d(z, fArr);
    }

    @Override
    public final void v(wn9 wn9Var, View view) {
        gm9 gm9Var = (gm9) this.b;
        by5 K = by5.K(gm9Var, view);
        K.b0 = true;
        gm9Var.getParentActivity();
        gm9Var.getResourceProvider();
        gm9Var.y0 = ko9.b(K, gm9Var, wn9Var, false);
    }

    public final void y(xs9 xs9Var) {
        n3c n3cVar = (n3c) this.b;
        n3cVar.b = xs9Var;
        Iterator it = ((LinkedList) n3cVar.c).iterator();
        while (it.hasNext()) {
            ((ldd) it.next()).b();
        }
        ((LinkedList) n3cVar.c).clear();
    }

    @Override
    public final boolean z(ml9 ml9Var) {
        return false;
    }

    @Override
    public final void C() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void P(ml9 ml9Var) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void u(int i) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }

    @Override
    public final void g(ml9 ml9Var, boolean z) {
    }

    public fw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fw8(zed zedVar, fi0 fi0Var) {
        this.a = (byte) 27;
        this.b = fi0Var;
    }

    public fw8() {
        this.a = (byte) 1;
        this.b = new uu2((byte) 21);
    }

    public fw8(byte b) {
        this.a = b;
    }
}
