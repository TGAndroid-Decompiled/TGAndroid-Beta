package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.l;
public class pp6 implements c08, cs, z6a, an0, jsa, ol7, m87, ze9, lu1, dg8, ok, yx3, ng9, ile, SuccessContinuation, t9a, gh6 {
    public static pp6 d;
    public final byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final rph e = new rph((byte) 1);

    public pp6(byte b) {
        fwh fwhVar;
        this.a = b;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.b = new w4(this);
                    return;
                } else {
                    this.b = new w4(this);
                    return;
                }
            case 28:
                this.b = new p8b(p3f.b);
                return;
            default:
                try {
                    fwhVar = (fwh) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    fwhVar = e;
                }
                fwh[] fwhVarArr = {rph.b, fwhVar};
                ?? obj = new Object();
                obj.a = fwhVarArr;
                Charset charset = hqh.a;
                this.b = obj;
                return;
        }
    }

    public static Task F(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        fhg.a(1, new zx4(callable, taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    public static pp6 w() {
        pp6 pp6Var;
        synchronized (c) {
            pp6Var = d;
            if (pp6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                pp6 pp6Var2 = new pp6(handlerThread.getLooper());
                d = pp6Var2;
                pp6Var = pp6Var2;
            }
        }
        return pp6Var;
    }

    public final void A() {
        kt0 kt0Var = (kt0) this.b;
        gt0 gt0Var = kt0Var.n;
        kt0.h0(kt0Var).g();
        u6a u6aVar = kt0Var.c;
        if (u6aVar != null) {
            u6aVar.invalidate();
        }
        if (kt0Var.s == null) {
            nm.r(gt0Var);
            nm.i3(gt0Var, 300L);
        }
    }

    @Override
    public final float A0() {
        int h;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                h = di0.h(((s81) obj).T);
                break;
            default:
                h = di0.h(((yk1) obj).X0);
                break;
        }
        return h50.d(9.66f, h, 0);
    }

    @Override
    public final boolean B(int i) {
        if (((ChatAttachAlertPhotoLayout) this.b).V.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        ((ex1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    public boolean D(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final void E(jh6 jh6Var, long j, long j2) {
        int size;
        long j3;
        e78 e78Var = (e78) jh6Var;
        i83 i83Var = (i83) this.b;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        i83Var.n.getClass();
        i83Var.r.q(eh6Var, e78Var.c);
        z73 z73Var = (z73) e78Var.f;
        z73 z73Var2 = i83Var.J;
        if (z73Var2 == null) {
            size = 0;
        } else {
            size = z73Var2.l.size();
        }
        long j4 = z73Var.b(0).b;
        int i = 0;
        while (i < size && i83Var.J.b(i).b < j4) {
            i++;
        }
        if (z73Var.d) {
            if (size - i > z73Var.l.size()) {
                cdg.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = i83Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && z73Var.h * 1000 <= j5) {
                    cdg.g("DashMediaSource", "Loaded stale dynamic manifest: " + z73Var.h + ", " + i83Var.P);
                } else {
                    i83Var.O = 0;
                }
            }
            int i2 = i83Var.O;
            i83Var.O = i2 + 1;
            if (i2 < i83Var.n.f(e78Var.c)) {
                i83Var.I.postDelayed(i83Var.w, Math.min((i83Var.O - 1) * 1000, 5000));
                return;
            }
            i83Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        i83Var.J = z73Var;
        i83Var.K &= z73Var.d;
        i83Var.L = j - j2;
        i83Var.M = j;
        i83Var.Q += i;
        Uri uri = e78Var.b.a;
        synchronized (i83Var.u) {
            xr4 listIterator = i83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((si6) listIterator.next()).a)) {
                    if (!z73Var.m.isEmpty()) {
                        i83Var.B = z73Var.m;
                    } else {
                        i83Var.B = dv5.u(new si6(yah.a(e78Var.d.c)));
                    }
                }
            }
        }
        z73 z73Var3 = i83Var.J;
        if (z73Var3.d && i83Var.N == j3) {
            i5 i5Var = z73Var3.i;
            if (i5Var != null) {
                String str = i5Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                i83Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                i83Var.w();
                                return;
                            }
                        }
                        i83Var.A(i5Var, new k1i((byte) 17));
                        return;
                    }
                    i83Var.A(i5Var, new Object());
                    return;
                }
                try {
                    i83Var.N = t7f.a0(i5Var.c) - i83Var.M;
                    i83Var.z(true);
                    return;
                } catch (c78 e2) {
                    i83Var.y(e2);
                    return;
                }
            }
            i83Var.w();
            return;
        }
        i83Var.z(true);
    }

    @Override
    public final int F0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                return ((s81) obj).U;
            default:
                yk1 yk1Var = (yk1) obj;
                return yk1Var.Y0 + yk1Var.Z0;
        }
    }

    public final void G(defpackage.n8b r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp6.G(n8b):void");
    }

    @Override
    public final boolean J0(int i) {
        uu6 N = ((ChatAttachAlertPhotoLayout) this.b).V.N(i);
        if (N != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(N.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final int M1() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return aje.q1(qd0Var.f0, nn0Var.a(nn0Var.b));
    }

    @Override
    public final int O0() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return ro2.f(qd0Var.f0, 352321535, nn0Var.a(nn0Var.d));
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final void R(jh6 jh6Var, long j, long j2, int i) {
        e78 e78Var = (e78) jh6Var;
        i83 i83Var = (i83) this.b;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        if (i != 0) {
            cab cabVar = e78Var.d;
            dh6Var.d = cabVar.c;
            dh6Var.e = cabVar.d;
            dh6Var.f = j2;
            dh6Var.g = cabVar.b;
        }
        i83Var.r.v(new eh6(dh6Var), e78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final float R0() {
        return -1.0f;
    }

    @Override
    public final boolean a() {
        return ((hg2) this.b).F1;
    }

    @Override
    public final void c(j87 j87Var, n87 n87Var) {
        ((ve1) this.b).f.removeCallbacksAndMessages(j87Var);
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        xa7 messageObject;
        jh1 jh1Var = (jh1) this.b;
        HashSet hashSet = jh1Var.u0;
        if ((view instanceof om1) && (messageObject = ((om1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                jh1Var.i1(true);
                jh1Var.W0();
                jh1Var.I.f();
                return;
            }
        }
        jh1Var.U0(view, f, f2);
    }

    public v4 g(int i) {
        return null;
    }

    @Override
    public final int g0() {
        ky kyVar = (ky) this.b;
        return kyVar.c - kyVar.b;
    }

    @Override
    public final CharSequence getContentDescription() {
        ky kyVar = (ky) this.b;
        byte b = kyVar.b;
        return String.valueOf(Math.round((kyVar.a.getProgress() * (kyVar.c - b)) + b));
    }

    public v4 h(int i) {
        return null;
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        ((i83) this.b).x((e78) jh6Var, j, j2);
    }

    public final n8b j() {
        Object objectVolatile = ny.a.getObjectVolatile((p8b) this.b, p8b.e);
        if (objectVolatile == feg.a) {
            objectVolatile = null;
        }
        return (n8b) objectVolatile;
    }

    @Override
    public final void k(j87 j87Var, n87 n87Var) {
        ve1 ve1Var = (ve1) this.b;
        Handler handler = ve1Var.f;
        ue1 ue1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = ve1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (j87Var == ((ue1) arrayList.get(i)).b) {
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
            ue1Var = (ue1) arrayList.get(i2);
        }
        handler.postAtTime(new te1(this, ue1Var, n87Var, j87Var), j87Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final int l() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return aje.q1(qd0Var.f0, nn0Var.a(nn0Var.e));
    }

    @Override
    public final int l0() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return ro2.f(qd0Var.f0, 553648127, nn0Var.a(nn0Var.c));
    }

    @Override
    public final void n(boolean z) {
        da1 da1Var = (da1) this.b;
        da1Var.finishFragment();
        if (da1.p0(da1Var) != null && da1.q0(da1Var).getFragmentStack().size() >= 2) {
            e eVar = (e) da1.s0(da1Var).getFragmentStack().get(da1.r0(da1Var).getFragmentStack().size() - 2);
            if (eVar instanceof yv1) {
                ((yv1) eVar).q6(da1Var.T, da1Var.U + 86400, z);
                return;
            }
            return;
        }
        yv1 yv1Var = da1Var.R;
        if (yv1Var != null) {
            yv1Var.q6(da1Var.T, da1Var.U + 86400, z);
        }
    }

    @Override
    public final void o(boolean z, float f) {
        byte b;
        ky kyVar = (ky) this.b;
        int round = Math.round(((kyVar.c - b) * f) + kyVar.b);
        if (round != fna.V0) {
            fna.V0 = round;
            SharedPreferences.Editor edit = gj7.g1().edit();
            edit.putInt("iv_font_size", fna.V0);
            edit.commit();
            kyVar.f.y0[0].getAdapter().H.clear();
            l lVar = kyVar.f;
            for (int i = 0; i < 2; i++) {
                lVar.y0[i].c.f();
                my myVar = lVar.y0[i].c;
                ArrayList arrayList = myVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(myVar.P);
                Utilities.e.c(myVar.P, 100L);
            }
            kyVar.invalidate();
        }
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final hh6 p0(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        hh6 hh6Var;
        si6 si6Var;
        e78 e78Var = (e78) jh6Var;
        i83 i83Var = (i83) this.b;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        ne neVar = new ne(iOException, i, (byte) 7);
        synchronized (i83Var.u) {
            size = i83Var.B.size();
            xr4 listIterator = i83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) i83Var.A.get(((si6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        bh6 bh6Var = new bh6(false, size, i2, 1, 0);
        i83Var.n.getClass();
        ch6 e2 = k4i.e(bh6Var, neVar);
        if (e2 != null && e2.a == 1) {
            Uri uri = e78Var.b.a;
            synchronized (i83Var.u) {
                xr4 listIterator2 = i83Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        si6Var = (si6) listIterator2.next();
                        if (uri.equals(si6Var.a)) {
                            break;
                        }
                    } else {
                        si6Var = null;
                        break;
                    }
                }
                if (si6Var != null) {
                    i83Var.A.put(si6Var.b, Long.valueOf(e2.b + j));
                }
            }
            if (si6Var != null) {
                i83Var.I.postDelayed(i83Var.w, 0L);
                i83Var.r.t(eh6Var, e78Var.c, iOException, true);
                i83Var.n.getClass();
                return w37.y;
            }
        }
        i83Var.n.getClass();
        long g = k4i.g(neVar);
        if (g == -9223372036854775807L) {
            hh6Var = w37.H;
        } else {
            hh6Var = new hh6(0, g);
        }
        boolean a = hh6Var.a();
        i83Var.r.t(eh6Var, e78Var.c, iOException, !a);
        if (!a) {
            i83Var.n.getClass();
        }
        return hh6Var;
    }

    public final int q(boolean z) {
        int i;
        int i2;
        String str;
        v22 v22Var = (v22) this.b;
        if (v22Var.o()) {
            i = v22Var.F3;
        } else {
            i = v22Var.E3;
        }
        if (i <= 0) {
            SharedPreferences f1 = gj7.f1();
            if (v22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = f1.getInt(str, nm.M(200.0f));
        }
        int i3 = i + v22Var.W.e;
        if (z) {
            i3 += nm.M(200.0f);
        }
        int i4 = v22Var.k0;
        if (i4 > 0) {
            zx3 j0 = v22Var.j0();
            if (j0 != null) {
                i2 = j0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(nm.M(100.0f), Math.min(i3, ((i4 - v22Var.W.c) - v22Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final void q0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).c0 && (view instanceof lg8)) {
            lg8 lg8Var = (lg8) view;
            lg8Var.y.h(lg8Var);
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        boolean z;
        g0g g0gVar2;
        int b;
        int c2;
        boolean z2;
        int color;
        int d2 = g0gVar.d();
        nq nqVar = (nq) this.b;
        Context context = nqVar.e;
        int d3 = g0gVar.d();
        ActionBarContextView actionBarContextView = nqVar.H;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nqVar.H.getLayoutParams();
            boolean z3 = true;
            if (nqVar.H.isShown()) {
                if (nqVar.p0 == null) {
                    nqVar.p0 = new Rect();
                    nqVar.q0 = new Rect();
                }
                Rect rect = nqVar.p0;
                Rect rect2 = nqVar.q0;
                rect.set(g0gVar.b(), g0gVar.d(), g0gVar.c(), g0gVar.a());
                ViewGroup viewGroup = nqVar.N;
                Method method = dgf.a;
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
                ViewGroup viewGroup2 = nqVar.N;
                WeakHashMap weakHashMap = fef.a;
                g0g a = ydf.a(viewGroup2);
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
                if (i2 > 0 && nqVar.P == null) {
                    View view2 = new View(context);
                    nqVar.P = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    nqVar.N.addView(nqVar.P, -1, layoutParams);
                } else {
                    View view3 = nqVar.P;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            nqVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = nqVar.P;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = nqVar.P;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!nqVar.U && z3) {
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
                nqVar.H.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = nqVar.P;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            g0gVar2 = g0gVar.f(g0gVar.b(), d3, g0gVar.c(), g0gVar.a());
        } else {
            g0gVar2 = g0gVar;
        }
        return fef.i(view, g0gVar2);
    }

    @Override
    public final void r0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((yv1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void s(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.d0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.T.j1(true);
    }

    @Override
    public final void t(boolean z) {
        s1d s1dVar;
        hg2 hg2Var = (hg2) this.b;
        yv1 yv1Var = hg2Var.t1;
        hg2Var.F1 = !hg2Var.F1;
        if (hg2Var.E1 != null) {
            hg2Var.H1 = true;
            yv1Var.B7 = true;
            if (hg2Var.F0()) {
                s1dVar = null;
            } else {
                s1dVar = hg2Var.q1.g;
            }
            s1d s1dVar2 = s1dVar;
            x24 x24Var = hg2Var.E1.a;
            boolean z2 = x24Var.a;
            wv1 wv1Var = hg2Var.q1;
            if (z2) {
                wv1Var.s(null, s1dVar2, z, Boolean.valueOf(hg2Var.F1), false);
            } else {
                wv1Var.s(x24Var, s1dVar2, z, Boolean.valueOf(hg2Var.F1), false);
            }
            yv1Var.B7 = false;
        }
    }

    @Override
    public final Task then(Object obj) {
        nja njaVar = (nja) obj;
        v37 v37Var = (v37) this.b;
        if (njaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        s03 s03Var = (s03) v37Var.c;
        n03 n03Var = s03.r;
        s03Var.h();
        s03Var.m.h((d23) s03Var.e.b, null);
        s03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final void u(String str) {
        ((yv1) ((ap0) this.b).c).Da(str, false);
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final int v1() {
        return 0;
    }

    @Override
    public final void x(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                fo0 fo0Var = ((s81) obj).X;
                if (fo0Var != null && fo0Var.f != z) {
                    fo0Var.a(z, true);
                    return;
                }
                return;
            default:
                Runnable runnable = ((yk1) obj).V0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void y() {
    }

    public void b(int i) {
    }

    public void d(int i) {
    }

    @Override
    public final void m(ArrayList arrayList) {
    }

    @Override
    public final void v(int i) {
    }

    @Override
    public final void f(boolean z, boolean z2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    public pp6(nr5 nr5Var) {
        this.a = (byte) 8;
        dvh.h(nr5Var);
        this.b = nr5Var;
    }

    public pp6(Looper looper) {
        this.a = (byte) 0;
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.b = handler;
    }

    public pp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
