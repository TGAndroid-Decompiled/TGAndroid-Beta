package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.l;
public class tm6 implements lx7, es, u2a, um0, lna, ni7, s57, gb9, jj1, w22, eb5, qk, hmf, rz9, j43, ce6, jj2 {
    public static tm6 d;
    public final byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final z0i e = new z0i((byte) 1);

    public tm6(byte b) {
        m7i m7iVar;
        this.a = b;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.b = new y4(this);
                    return;
                } else {
                    this.b = new y4(this);
                    return;
                }
            case 25:
                this.b = new m59(ox4.l, (byte) 2);
                return;
            case 27:
                this.b = new ConcurrentHashMap(16);
                return;
            default:
                try {
                    m7iVar = (m7i) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    m7iVar = e;
                }
                m7i[] m7iVarArr = {z0i.b, m7iVar};
                ?? obj = new Object();
                obj.a = m7iVarArr;
                Charset charset = p1i.a;
                this.b = obj;
                return;
        }
    }

    public static tm6 A() {
        tm6 tm6Var;
        synchronized (c) {
            tm6Var = d;
            if (tm6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                tm6 tm6Var2 = new tm6(handlerThread.getLooper());
                d = tm6Var2;
                tm6Var = tm6Var2;
            }
        }
        return tm6Var;
    }

    public static Task E(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        emg.a(1, new kv4(callable, taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        b82 b82Var = (b82) this.b;
        b82Var.W(z, i, i2, 0L, false);
        w97 w97Var = b82Var.o0;
        if (w97Var != null) {
            w97Var.g();
            b82Var.o0 = null;
        }
    }

    public final void C() {
        zs0 zs0Var = (zs0) this.b;
        vs0 vs0Var = zs0Var.n;
        zs0.e0(zs0Var).g();
        o2a o2aVar = zs0Var.c;
        if (o2aVar != null) {
            o2aVar.invalidate();
        }
        if (zs0Var.s == null) {
            pm.r(vs0Var);
            pm.i3(vs0Var, 300L);
        }
    }

    @Override
    public final int C0() {
        ld0 ld0Var = (ld0) this.b;
        hn0 hn0Var = ld0Var.e0;
        return en2.f(ld0Var.f0, 352321535, hn0Var.a(hn0Var.d));
    }

    public boolean D(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    public final void F(int i, Object obj, gy9 gy9Var) {
        fl2 fl2Var = (fl2) this.b;
        fl2Var.A(i, 3);
        gy9Var.d((q3) obj, fl2Var.a);
        fl2Var.A(i, 4);
    }

    @Override
    public final boolean F0(float f, float f2) {
        return ((cl3) this.b).i0.isInPreviewMode();
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final float I0() {
        int h;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                h = xh0.h(((h81) obj).T);
                break;
            default:
                h = xh0.h(((gk1) obj).X0);
                break;
        }
        return c50.d(9.66f, h, 0);
    }

    @Override
    public final void J(float f, float f2) {
        ((ActionBarLayout) jl3.q1(((cl3) this.b).i0)).p();
    }

    @Override
    public final void K0(boolean z) {
        ((ywf) this.b).setEditPillHidden(z);
    }

    @Override
    public final boolean N0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final bm6 V() {
        return null;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        boolean z;
        qbg qbgVar2;
        int b;
        int c2;
        boolean z2;
        int color;
        int d2 = qbgVar.d();
        pq pqVar = (pq) this.b;
        Context context = pqVar.e;
        int d3 = qbgVar.d();
        ActionBarContextView actionBarContextView = pqVar.H;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pqVar.H.getLayoutParams();
            boolean z3 = true;
            if (pqVar.H.isShown()) {
                if (pqVar.p0 == null) {
                    pqVar.p0 = new Rect();
                    pqVar.q0 = new Rect();
                }
                Rect rect = pqVar.p0;
                Rect rect2 = pqVar.q0;
                rect.set(qbgVar.b(), qbgVar.d(), qbgVar.c(), qbgVar.a());
                ViewGroup viewGroup = pqVar.N;
                Method method = esf.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = pqVar.N;
                WeakHashMap weakHashMap = fqf.a;
                qbg a = ypf.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 > 0 && pqVar.P == null) {
                    View view2 = new View(context);
                    pqVar.P = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    pqVar.N.addView(pqVar.P, -1, layoutParams);
                } else {
                    View view3 = pqVar.P;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            pqVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = pqVar.P;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = pqVar.P;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!pqVar.U && z3) {
                    d3 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                pqVar.H.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = pqVar.P;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            qbgVar2 = qbgVar.f(qbgVar.b(), d3, qbgVar.c(), qbgVar.a());
        } else {
            qbgVar2 = qbgVar;
        }
        return fqf.i(view, qbgVar2);
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((wu1) ((s12) this.b).n1).Mb(arrayList, str, z, i, j, z2);
    }

    @Override
    public final int a0() {
        ld0 ld0Var = (ld0) this.b;
        hn0 hn0Var = ld0Var.e0;
        return en2.f(ld0Var.f0, 553648127, hn0Var.a(hn0Var.c));
    }

    @Override
    public final int b(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    @Override
    public final int b1() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                return ((h81) obj).U;
            default:
                gk1 gk1Var = (gk1) obj;
                return gk1Var.Y0 + gk1Var.Z0;
        }
    }

    @Override
    public final View b2() {
        return (ywf) this.b;
    }

    @Override
    public final void c() {
        u63 u63Var = (u63) this.b;
        u63Var.F.c();
        IOException iOException = u63Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        z77 messageObject;
        vg1 vg1Var = (vg1) this.b;
        HashSet hashSet = vg1Var.u0;
        if ((view instanceof wl1) && (messageObject = ((wl1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                vg1Var.i1(true);
                vg1Var.W0();
                vg1Var.I.f();
                return;
            }
        }
        vg1Var.U0(view, f, f2);
    }

    @Override
    public final int f1() {
        return 0;
    }

    @Override
    public final void g(p57 p57Var, t57 t57Var) {
        ((he1) this.b).f.removeCallbacksAndMessages(p57Var);
    }

    @Override
    public final CharSequence getContentDescription() {
        gy gyVar = (gy) this.b;
        byte b = gyVar.b;
        return String.valueOf(Math.round((gyVar.a.getProgress() * (gyVar.c - b)) + b));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final int h0() {
        gy gyVar = (gy) this.b;
        return gyVar.c - gyVar.b;
    }

    @Override
    public final void i(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        wu1 wu1Var = (wu1) ((s12) this.b).n1;
        if (wu1Var.y5()) {
            fba c2 = fba.c(tL_userContact_old2, wu1Var.q6, wu1Var.K5, wu1Var.q4, null, null, z, i, 0);
            c2.K = wu1Var.h7();
            c2.Q = 0L;
            c2.L = false;
            c2.S = j;
            c2.T = wu1Var.t7();
            c2.V = wu1Var.D5;
            wu1Var.getSendMessagesHelper().q0(c2);
            wu1Var.K4();
        }
    }

    @Override
    public final void invalidate() {
        ((hc2) ((yb2) this.b).b).invalidate();
    }

    @Override
    public final int j() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ld0 ld0Var = (ld0) obj;
                hn0 hn0Var = ld0Var.e0;
                return ave.q1(ld0Var.f0, hn0Var.a(hn0Var.e));
            default:
                return ((ChatAttachAlertPhotoLayout) obj).d.i4;
        }
    }

    @Override
    public final void k(p57 p57Var, t57 t57Var) {
        he1 he1Var = (he1) this.b;
        Handler handler = he1Var.f;
        ge1 ge1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = he1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (p57Var == ((ge1) arrayList.get(i)).b) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ge1Var = (ge1) arrayList.get(i2);
        }
        handler.postAtTime(new fe1(this, ge1Var, t57Var, p57Var), p57Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final boolean k1(int i) {
        return true;
    }

    public x4 l(int i) {
        return null;
    }

    @Override
    public final void n(boolean z, float f) {
        byte b;
        gy gyVar = (gy) this.b;
        int round = Math.round(((gyVar.c - b) * f) + gyVar.b);
        if (round != oia.V0) {
            oia.V0 = round;
            SharedPreferences.Editor edit = gg7.g1().edit();
            edit.putInt("iv_font_size", oia.V0);
            edit.commit();
            gyVar.f.y0[0].getAdapter().H.clear();
            l lVar = gyVar.f;
            for (int i = 0; i < 2; i++) {
                lVar.y0[i].c.f();
                iy iyVar = lVar.y0[i].c;
                ArrayList arrayList = iyVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wjc wjcVar = (wjc) arrayList.get(i2);
                    if (wjcVar != null) {
                        wjcVar.cachedWidth = 0;
                        wjcVar.cachedHeight = 0;
                    }
                }
                Utilities.e.a(iyVar.P);
                Utilities.e.c(iyVar.P, 100L);
            }
            gyVar.invalidate();
        }
    }

    @Override
    public final bm6 o0() {
        return null;
    }

    @Override
    public final int o1() {
        ld0 ld0Var = (ld0) this.b;
        hn0 hn0Var = ld0Var.e0;
        return ave.q1(ld0Var.f0, hn0Var.a(hn0Var.b));
    }

    @Override
    public final void r(int i) {
        pm.h3(new p92(this, (byte) 7));
    }

    @Override
    public final void s(boolean z) {
        q91 q91Var = (q91) this.b;
        q91Var.finishFragment();
        if (q91.o0(q91Var) != null && q91.p0(q91Var).getFragmentStack().size() >= 2) {
            e eVar = (e) q91.r0(q91Var).getFragmentStack().get(q91.q0(q91Var).getFragmentStack().size() - 2);
            if (eVar instanceof wu1) {
                ((wu1) eVar).q6(q91Var.T, q91Var.U + 86400, z);
                return;
            }
            return;
        }
        wu1 wu1Var = q91Var.R;
        if (wu1Var != null) {
            wu1Var.q6(q91Var.T, q91Var.U + 86400, z);
        }
    }

    @Override
    public final int t() {
        return pm.M(16.0f);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).T.drawChild(canvas, view, j);
    }

    @Override
    public final void v1(RectF rectF) {
        ((ywf) this.b).l(rectF);
    }

    public final defpackage.la3 w(defpackage.gk4 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm6.w(gk4):la3");
    }

    @Override
    public final void x(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                zn0 zn0Var = ((h81) obj).X;
                if (zn0Var != null && zn0Var.f != z) {
                    zn0Var.a(z, true);
                    return;
                }
                return;
            default:
                Runnable runnable = ((gk1) obj).V0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final int y0() {
        return 0;
    }

    public x4 z(int i) {
        return null;
    }

    @Override
    public final void z0() {
        ((u33) this.b).d.invalidate();
    }

    @Override
    public final void Y1() {
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void S1(boolean z) {
    }

    @Override
    public final void T0(boolean z) {
    }

    public void f(int i) {
    }

    public void h(int i) {
    }

    @Override
    public final void p1(ArrayList arrayList) {
    }

    @Override
    public final void p(float f, float f2) {
    }

    @Override
    public final void S0(View view, float f, float f2) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }

    @Override
    public final void o(View view, float f, float f2) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }

    public tm6(jo5 jo5Var) {
        this.a = (byte) 8;
        z6i.h(jo5Var);
        this.b = jo5Var;
    }

    public tm6(Looper looper) {
        this.a = (byte) 0;
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.b = handler;
    }

    public tm6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tm6(fl2 fl2Var) {
        this.a = (byte) 22;
        Charset charset = gv5.a;
        this.b = fl2Var;
        fl2Var.a = this;
    }

    public tm6(EditText editText) {
        this.a = (byte) 29;
        this.b = new nw3(editText);
    }
}
