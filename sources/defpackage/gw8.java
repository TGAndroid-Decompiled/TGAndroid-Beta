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
public final class gw8 implements w70, wmc, sk9, wn9, ml9, ha4, glc, b1a, e4a, ir5, OnCompleteListener, zx4, e9, sb8, cf9, OnSuccessListener {
    public final byte a;
    public Object b;

    public gw8(Context context) {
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
        return ((ad9) this.b).F();
    }

    @Override
    public final void B() {
        ((ha4) this.b).B();
    }

    @Override
    public final void B1() {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null) {
                    yn9 yn9Var = sn9Var.a;
                    lm9 lm9Var = yn9Var.R3;
                    if (lm9Var != null) {
                        lm9Var.g();
                    }
                    yn9Var.p3.onContentChanged();
                    return;
                }
                return;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null) {
                    yn9 yn9Var2 = rn9Var.a;
                    lm9 lm9Var2 = yn9Var2.R3;
                    if (lm9Var2 != null) {
                        lm9Var2.g();
                    }
                    yn9Var2.p3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean C1(int i) {
        if (i == ((wja) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final Object D(tj9 tj9Var) {
        dy9 dy9Var = (dy9) this.b;
        dy9Var.a = tj9Var;
        return dy9Var;
    }

    @Override
    public final am6 D0() {
        return null;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        l79 y;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
            y.I(0, false, false);
            ol.d3(new am1(y, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final zrb E0() {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var == null) {
                    return null;
                }
                return sn9Var.a.getTextSelectionHelper();
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var == null) {
                    return null;
                }
                return rn9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final boolean F(nl9 nl9Var) {
        return false;
    }

    @Override
    public final void I() {
        hm9 hm9Var = (hm9) this.b;
        int i = 0;
        hm9Var.z0(false, true);
        int i2 = hm9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        hm9Var.C0(i, true);
    }

    @Override
    public final cy5 J(View view) {
        return cy5.K((hm9) this.b, view);
    }

    @Override
    public final int K() {
        ad9 ad9Var = (ad9) this.b;
        return ad9Var.n - ad9Var.B();
    }

    @Override
    public final void L() {
        hm9 hm9Var = (hm9) this.b;
        hm9Var.E0();
        bk3 bk3Var = hm9Var.z0;
        if (bk3Var == null) {
            return;
        }
        bk3Var.setLocked(hm9Var.j0());
    }

    @Override
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null && charSequence != null && charSequence.length() > 0) {
                    sn9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null && charSequence != null && charSequence.length() > 0) {
                    rn9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(CharSequence charSequence) {
        gn9 gn9Var = ((hr9) this.b).F;
        if (gn9Var != null && charSequence != null && charSequence.length() > 0) {
            gn9Var.a.B4(charSequence.toString());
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
        hr9 hr9Var = (hr9) this.b;
        jl0 jl0Var = hr9Var.a;
        if (jl0Var != null) {
            jl0Var.s = true;
            jl0Var.r = hr9Var.r.r2;
        }
        hr9Var.w();
        gn9 gn9Var = hr9Var.F;
        if (gn9Var != null && hr9Var.a != null) {
            gn9Var.a();
        }
    }

    @Override
    public final void Q() {
        ((ProfileActivity) this.b).presentFragment(new t70());
        dismiss();
    }

    @Override
    public final View R(int i) {
        return ((ad9) this.b).q(i);
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final yrb S0() {
        switch (this.a) {
            case 6:
                return (ik9) this.b;
            default:
                return (vo9) this.b;
        }
    }

    @Override
    public final int T(View view) {
        return ad9.v(view) + ((ViewGroup.MarginLayoutParams) ((bd9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final void U(vn9 vn9Var, View view) {
        hm9 hm9Var = (hm9) this.b;
        cy5 K = cy5.K(hm9Var, view);
        K.b0 = true;
        hm9Var.y0 = lo9.c(K, hm9Var, hm9Var.getParentActivity(), hm9Var.getResourceProvider(), vn9Var, false);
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
                return ((ik9) this.b).a;
            default:
                return ((vo9) this.b).a;
        }
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        hm9 hm9Var = (hm9) this.b;
        FrameLayout frameLayout = hm9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        hm9Var.z0(z, true);
        return z;
    }

    @Override
    public final am6 a1() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        yed yedVar = new yed((TaskCompletionSource) obj2);
        vfd vfdVar = (vfd) ((bfd) obj).k();
        Parcel e = vfdVar.e();
        int i = gfd.a;
        e.writeStrongBinder(yedVar);
        gfd.c(e, (fi0) this.b);
        vfdVar.f(e, 1);
    }

    @Override
    public final void b(ur9 ur9Var, String str) {
        hm9 hm9Var = (hm9) this.b;
        o3c o3cVar = hm9Var.A0;
        if (o3cVar == null) {
            o3cVar = new o3c(new jk9(this, (byte) 2), hm9Var.getResourceProvider());
            hm9Var.A0 = o3cVar;
        }
        o3cVar.e(ur9Var, str);
    }

    @Override
    public final void c(int i) {
        ((hm9) this.b).q0(74, i);
    }

    @Override
    public final void d() {
        int i;
        hm9 hm9Var = (hm9) this.b;
        mn9 mn9Var = hm9Var.Q.v3;
        if (mn9Var != null && mn9Var.w() && hm9Var.Q.L4()) {
            i = 1;
        } else {
            i = 0;
        }
        hm9Var.C0(i, true);
        hm9Var.D0();
        hm9Var.B0();
    }

    @Override
    public final boolean d1() {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var == null || !sn9Var.a.c5()) {
                    return false;
                }
                return true;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var == null || !rn9Var.a.c5()) {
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
    public final void e(nl9 nl9Var) {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null) {
                    yn9 yn9Var = sn9Var.a;
                    yn9Var.p4(nl9Var);
                    yn9Var.p3.g(nl9Var, true);
                    return;
                }
                return;
            case 7:
            default:
                gn9 gn9Var = ((hr9) this.b).F;
                if (gn9Var != null) {
                    yn9 yn9Var2 = gn9Var.a;
                    yn9Var2.p4(nl9Var);
                    yn9Var2.p3.g(nl9Var, true);
                    return;
                }
                return;
            case 8:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null) {
                    yn9 yn9Var3 = rn9Var.a;
                    yn9Var3.p4(nl9Var);
                    yn9Var3.p3.g(nl9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final v7c e0(int i, int i2) {
        v7c e0 = ((ha4) this.b).e0(i, i2);
        if (i2 != 1) {
            return e0;
        }
        return new rr4(e0);
    }

    @Override
    public final void f() {
        hm9 hm9Var = (hm9) this.b;
        hm9Var.J0 = hm9Var.L0;
        hm9Var.z0(false, false);
        hm9Var.C0(2, true);
    }

    @Override
    public final void f2() {
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null) {
                    sn9Var.a.d4();
                    return;
                }
                return;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null) {
                    rn9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        kic kicVar;
        usa usaVar = (usa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(usaVar.s)) {
                sb.append(usaVar.s);
            }
            tsa tsaVar = usaVar.r;
            if (tsaVar != null && (kicVar = tsaVar.e) != null) {
                CharSequence charSequence = (CharSequence) kicVar.g(0, Integer.valueOf(usaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) usaVar.r.e.g(-1, Integer.valueOf(usaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) usaVar.r.e.g(1, Integer.valueOf(usaVar.r.a()));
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
            ve4.g(th, true);
            return usaVar.s;
        }
    }

    @Override
    public final boolean h() {
        hr9 hr9Var = (hr9) this.b;
        gn9 gn9Var = hr9Var.F;
        if (gn9Var != null && hr9Var.a != null) {
            return gn9Var.a.c5();
        }
        return false;
    }

    @Override
    public final boolean i() {
        if (((v3a) this.b).W.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int i0() {
        tsa tsaVar = ((usa) this.b).r;
        if (tsaVar == null) {
            return 0;
        }
        int[] iArr = tsaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * tsaVar.d;
        }
        return tsaVar.a() - tsaVar.b();
    }

    public final defpackage.no3 j(defpackage.aj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.j(aj2):no3");
    }

    public final synchronized void k() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final void m(jl0 jl0Var) {
        hm9 hm9Var = (hm9) this.b;
        if (jl0Var != null && (jl0Var.b instanceof TL_iv.pageBlockMap) && ol.I1(hm9Var)) {
            w22 w22Var = new w22(hm9Var.getParentActivity(), hm9Var, false, false, false, hm9Var.getResourceProvider());
            w22Var.d3 = new kqf((byte) 24);
            w22Var.Q0 = true;
            w22Var.B2.setVisibility(8);
            w22Var.v4 = new o98(hm9Var, jl0Var, w22Var, (byte) 6);
            w22Var.v0();
            w22Var.show();
        }
    }

    @Override
    public final void m0(k4a k4aVar) {
        ((ha4) this.b).m0(k4aVar);
    }

    @Override
    public final void n(boolean z, float f) {
        int[] iArr;
        int round;
        usa usaVar = (usa) this.b;
        tsa tsaVar = usaVar.r;
        if (tsaVar != null && usaVar.n != null) {
            if (tsaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), usaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), usaVar.r.c.length - 1, 0);
                int[] iArr2 = usaVar.r.c;
                round = Math.round(ol.V1(Math.round(((float) (length - Math.floor(length))) * usaVar.r.d) / usaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((usaVar.r.a() - usaVar.r.b()) * f) + tsaVar.b());
            }
            int i = usaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = usaVar.f;
            if (i2 != round) {
                if (usaVar.c(i2) != usaVar.c(round)) {
                    ol.X3(usaVar.e);
                }
                usaVar.f = round;
                usaVar.e(round, true);
                qic qicVar = usaVar.n;
                if (qicVar != null) {
                    qicVar.a(Integer.valueOf(usaVar.f));
                }
            }
        }
    }

    @Override
    public final void o(int i) {
        wja wjaVar = (wja) this.b;
        zja zjaVar = wjaVar.L;
        wjaVar.s = i;
        if (wjaVar.w != i) {
            wjaVar.d.clear();
        }
        int i2 = wjaVar.K;
        if (wjaVar.b() == 0 && !wjaVar.e.e() && !wjaVar.J) {
            zjaVar.H1.e(false, true);
        } else {
            zjaVar.o2.b(i2);
        }
        wjaVar.f();
        int i3 = zja.P2;
        zjaVar.y0(true);
    }

    @Override
    public final void o1(int i, int i2) {
        lm9 lm9Var;
        lm9 lm9Var2;
        switch (this.a) {
            case 6:
                sn9 sn9Var = ((ik9) this.b).P;
                if (sn9Var != null && (lm9Var = sn9Var.a.R3) != null) {
                    lm9Var.f(i, i2);
                    return;
                }
                return;
            default:
                rn9 rn9Var = ((vo9) this.b).O;
                if (rn9Var != null && (lm9Var2 = rn9Var.a.R3) != null) {
                    lm9Var2.f(i, i2);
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
        vb1Var.resumeWith(new rj9(exception));
    }

    @Override
    public final void onContentChanged() {
        hm9 hm9Var = (hm9) this.b;
        if (hm9Var.z0 != null) {
            boolean p3 = hm9Var.Q.p3();
            hm9Var.M0 = p3;
            hm9Var.z0.h(p3);
            hm9Var.z0.invalidate();
        }
        bk3 bk3Var = hm9Var.z0;
        if (bk3Var != null) {
            bk3Var.setLocked(hm9Var.j0());
        }
        Runnable runnable = hm9Var.N0;
        ol.r(runnable);
        ol.e3(runnable, 1000L);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((nwb) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nwb nwbVar = (nwb) this.b;
        Scroller scroller = nwbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            nwbVar.c.fling((int) nwbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) nwbVar.Y1, 0, Integer.MAX_VALUE);
            nwbVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nwb nwbVar = (nwb) this.b;
        Scroller scroller = nwbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        nwbVar.Z1 = Utilities.i(nwbVar.Z1 + f, nwbVar.Y1, 0.0f);
        nwbVar.X0();
        nwbVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        jpd jpdVar = (jpd) this.b;
        jpdVar.h = (ufa) obj;
        ta1 ta1Var = jpdVar.g;
        if (ta1Var != null) {
            ta1Var.a();
        }
    }

    @Override
    public final void p(int i, int i2) {
        lm9 lm9Var;
        hr9 hr9Var = (hr9) this.b;
        gn9 gn9Var = hr9Var.F;
        if (gn9Var != null && hr9Var.a != null && (lm9Var = gn9Var.a.R3) != null) {
            lm9Var.f(i, i2);
        }
    }

    @Override
    public final void q() {
        switch (this.a) {
            case 6:
                ik9 ik9Var = (ik9) this.b;
                sn9 sn9Var = ik9Var.P;
                if (sn9Var != null) {
                    sn9Var.a.a4(ik9Var.a);
                    return;
                }
                return;
            default:
                vo9 vo9Var = (vo9) this.b;
                rn9 rn9Var = vo9Var.O;
                if (rn9Var != null) {
                    rn9Var.a.a4(vo9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final int r(View view) {
        return ad9.y(view) - ((ViewGroup.MarginLayoutParams) ((bd9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void s(nl9 nl9Var, int i, int i2) {
        gn9 gn9Var;
        zrb textSelectionHelper;
        hr9 hr9Var = (hr9) this.b;
        if (!hr9Var.H && i != i2 && (gn9Var = hr9Var.F) != null && (textSelectionHelper = gn9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != hr9Var) {
                hr9Var.post(new f01(this, nl9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void t(boolean z, float[] fArr) {
        ((v3a) this.b).W.d(z, fArr);
    }

    @Override
    public final void v(xn9 xn9Var, View view) {
        hm9 hm9Var = (hm9) this.b;
        cy5 K = cy5.K(hm9Var, view);
        K.b0 = true;
        hm9Var.getParentActivity();
        hm9Var.getResourceProvider();
        hm9Var.y0 = lo9.b(K, hm9Var, xn9Var, false);
    }

    public final void y(ys9 ys9Var) {
        o3c o3cVar = (o3c) this.b;
        o3cVar.b = ys9Var;
        Iterator it = ((LinkedList) o3cVar.c).iterator();
        while (it.hasNext()) {
            ((mdd) it.next()).b();
        }
        ((LinkedList) o3cVar.c).clear();
    }

    @Override
    public final boolean z(nl9 nl9Var) {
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
    public final void P(nl9 nl9Var) {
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
    public final void g(nl9 nl9Var, boolean z) {
    }

    public gw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public gw8(afd afdVar, fi0 fi0Var) {
        this.a = (byte) 27;
        this.b = fi0Var;
    }

    public gw8() {
        this.a = (byte) 1;
        this.b = new uu2((byte) 21);
    }

    public gw8(byte b) {
        this.a = b;
    }
}
