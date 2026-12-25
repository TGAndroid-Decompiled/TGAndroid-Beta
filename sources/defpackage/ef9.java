package defpackage;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.StickersActivity;
public final class ef9 implements n2d, uv9, yy9, ow9, tf4, u0d, vca, db5, p2b, zva, nxb, cga, oea, qn2, zld, atd, jtd {
    public final byte a;
    public Object b;

    public ef9(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                return;
            case 12:
                this.b = new HashSet();
                return;
            case 19:
                this.b = new ntf((byte) 18);
                return;
            case 22:
                this.b = new SparseArray();
                return;
            default:
                this.b = new wvd((byte) 25);
                return;
        }
    }

    @Override
    public final void A() {
        kx9 kx9Var = (kx9) this.b;
        kx9Var.M0 = kx9Var.O0;
        kx9Var.H0(false, false);
        kx9Var.K0(2, true);
    }

    @Override
    public final int C(View view) {
        return go9.y(view) - ((ViewGroup.MarginLayoutParams) ((ho9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final f5c D0() {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var == null) {
                    return null;
                }
                return uy9Var.a.getTextSelectionHelper();
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var == null) {
                    return null;
                }
                return ty9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final void G(mn0 mn0Var) {
        kx9 kx9Var = (kx9) this.b;
        if (mn0Var != null && (mn0Var.b instanceof TL_iv.pageBlockMap) && cn.L1(kx9Var)) {
            y42 y42Var = new y42(kx9Var.getParentActivity(), kx9Var, false, false, false, kx9Var.getResourceProvider());
            y42Var.g3 = new h5g((byte) 25);
            y42Var.T0 = true;
            y42Var.E2.setVisibility(8);
            y42Var.y4 = new jk8(kx9Var, mn0Var, y42Var, (byte) 6);
            y42Var.v0();
            y42Var.show();
        }
    }

    @Override
    public final jv6 G0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final String[] I() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final void J() {
        ((StickersActivity) this.b).l0();
    }

    @Override
    public final void K(am3 am3Var) {
        gjc gjcVar = ((cjc) this.b).z0;
        HashSet hashSet = gjc.v1;
        gjcVar.Y0(am3Var);
    }

    @Override
    public final boolean L(pw9 pw9Var) {
        return false;
    }

    @Override
    public final View L1(int i) {
        return ((go9) this.b).q(i);
    }

    @Override
    public final void M(boolean z, float[] fArr) {
        ((qfa) this.b).a0.d(z, fArr);
    }

    @Override
    public final void M0(CharSequence charSequence) {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null && charSequence != null && charSequence.length() > 0) {
                    uy9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null && charSequence != null && charSequence.length() > 0) {
                    ty9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final float N() {
        int h;
        switch (this.a) {
            case 17:
                h = zi0.h(((eib) this.b).f0);
                break;
            default:
                h = zi0.h(((x0c) this.b).f0);
                break;
        }
        return y50.d(9.66f, h, 0);
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final void O(Bundle bundle) {
        xud xudVar = (xud) this.b;
        ReentrantLock reentrantLock = xudVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = xudVar.k;
            if (bundle2 == null) {
                xudVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            xudVar.l = tx2.f;
            xudVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void P() {
        ((guc) this.b).h.c(true);
    }

    @Override
    public final boolean Q() {
        return true;
    }

    @Override
    public final int R() {
        switch (this.a) {
            case 17:
                return ((eib) this.b).g0;
            default:
                return ((x0c) this.b).g0;
        }
    }

    @Override
    public final void S(zy9 zy9Var, View view) {
        kx9 kx9Var = (kx9) this.b;
        d76 K = d76.K(kx9Var, view);
        K.h0 = true;
        kx9Var.getParentActivity();
        kx9Var.getResourceProvider();
        kx9Var.B0 = nz9.b(K, kx9Var, zy9Var, false);
    }

    @Override
    public final void T() {
        kx9 kx9Var = (kx9) this.b;
        int i = 0;
        kx9Var.H0(false, true);
        int i2 = kx9Var.M0;
        if (i2 != 2) {
            i = i2;
        }
        kx9Var.K0(i, true);
    }

    @Override
    public final int T0() {
        go9 go9Var = (go9) this.b;
        return go9Var.n - go9Var.B();
    }

    @Override
    public final void U() {
        ((guc) this.b).h.c(false);
    }

    @Override
    public final int U1(View view) {
        return go9.v(view) + ((ViewGroup.MarginLayoutParams) ((ho9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final e5c V0() {
        switch (this.a) {
            case 5:
                return (kv9) this.b;
            default:
                return (xz9) this.b;
        }
    }

    @Override
    public final d76 W(View view) {
        return d76.K((kx9) this.b, view);
    }

    @Override
    public final void X() {
        ctd ctdVar = (ctd) this.b;
        Iterator it = ((ku) ctdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((vb5) it.next()).c();
        }
        ctdVar.o.J = Collections.EMPTY_SET;
    }

    @Override
    public final void X0(CharSequence charSequence) {
        hy9 hy9Var = ((i2a) this.b).I;
        if (hy9Var != null && charSequence != null && charSequence.length() > 0) {
            hy9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void Y() {
        kx9 kx9Var = (kx9) this.b;
        kx9Var.M0();
        oo3 oo3Var = kx9Var.C0;
        if (oo3Var == null) {
            return;
        }
        oo3Var.setLocked(kx9Var.q0());
    }

    @Override
    public final void Z() {
        ((tf4) this.b).Z();
    }

    @Override
    public final mn0 Z0() {
        switch (this.a) {
            case 5:
                return ((kv9) this.b).a;
            default:
                return ((xz9) this.b).a;
        }
    }

    @Override
    public final void a(pw9 pw9Var) {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null) {
                    az9 az9Var = uy9Var.a;
                    az9Var.r4(pw9Var);
                    az9Var.s3.B(pw9Var, true);
                    return;
                }
                return;
            case 6:
            default:
                hy9 hy9Var = ((i2a) this.b).I;
                if (hy9Var != null) {
                    az9 az9Var2 = hy9Var.a;
                    az9Var2.r4(pw9Var);
                    az9Var2.s3.B(pw9Var, true);
                    return;
                }
                return;
            case 7:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null) {
                    az9 az9Var3 = ty9Var.a;
                    az9Var3.r4(pw9Var);
                    az9Var3.s3.B(pw9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void a0(xy9 xy9Var, View view) {
        kx9 kx9Var = (kx9) this.b;
        d76 K = d76.K(kx9Var, view);
        K.h0 = true;
        kx9Var.B0 = nz9.c(K, kx9Var, kx9Var.getParentActivity(), kx9Var.getResourceProvider(), xy9Var, false);
    }

    @Override
    public final boolean a1() {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var == null || !uy9Var.a.e5()) {
                    return false;
                }
                return true;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var == null || !ty9Var.a.e5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void b() {
        ctd ctdVar = (ctd) this.b;
        ReentrantLock reentrantLock = ctdVar.a;
        reentrantLock.lock();
        try {
            ctdVar.m = new usd(ctdVar, ctdVar.j, ctdVar.k, ctdVar.d, ctdVar.l, reentrantLock, ctdVar.c);
            ctdVar.m.X();
            ctdVar.b.signalAll();
        } finally {
            ctdVar.a.unlock();
        }
    }

    public final void b0(zp9 zp9Var) {
        for (int i = 0; i < zp9Var.d; i++) {
            ((HashSet) this.b).add(new dra(((Integer) zp9Var.get(i)).intValue()));
        }
    }

    @Override
    public final fj0 c(fj0 fj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final defpackage.xg8 c0(defpackage.la7 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef9.c0(la7):xg8");
    }

    @Override
    public final void c2() {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null) {
                    uy9Var.a.f4();
                    return;
                }
                return;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null) {
                    ty9Var.a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) l11.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final boolean d(float f) {
        int[] iArr;
        kx9 kx9Var = (kx9) this.b;
        FrameLayout frameLayout = kx9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        kx9Var.H0(z, true);
        return z;
    }

    @Override
    public final int e0() {
        return 0;
    }

    @Override
    public final void f(tx2 tx2Var) {
        xud xudVar = (xud) this.b;
        ReentrantLock reentrantLock = xudVar.o;
        reentrantLock.lock();
        try {
            xudVar.l = tx2Var;
            xudVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean f0(float f, float f2) {
        int M = cn.M(9.0f);
        RectF rectF = ((guc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override
    public final void finish() {
        Point point = cn.q;
        if (point.x > point.y) {
            ((cjc) this.b).z0.finishPreviewFragment();
        }
    }

    @Override
    public final boolean g() {
        i2a i2aVar = (i2a) this.b;
        hy9 hy9Var = i2aVar.I;
        if (hy9Var != null && i2aVar.a != null) {
            return hy9Var.a.e5();
        }
        return false;
    }

    @Override
    public final int g0() {
        return ((go9) this.b).F();
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) l11.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final boolean h1(int i) {
        switch (this.a) {
            case 13:
                if (i == ((gwa) this.b).r) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    @Override
    public final void i(v2a v2aVar, String str) {
        kx9 kx9Var = (kx9) this.b;
        ehc ehcVar = kx9Var.D0;
        if (ehcVar == null) {
            ehcVar = new ehc(new zj9(this, (byte) 6), kx9Var.getResourceProvider());
            kx9Var.D0 = ehcVar;
        }
        ehcVar.k(v2aVar, str);
    }

    @Override
    public final boolean i0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void j(int i) {
        tx2 tx2Var;
        xud xudVar = (xud) this.b;
        ReentrantLock reentrantLock = xudVar.o;
        reentrantLock.lock();
        try {
            if (!xudVar.n && (tx2Var = xudVar.m) != null && tx2Var.d()) {
                xudVar.n = true;
                xudVar.e.onConnectionSuspended(i);
            } else {
                xudVar.n = false;
                xudVar.b.j(i);
                xudVar.m = null;
                xudVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void j0(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final void j1(int i, int i2) {
        ox9 ox9Var;
        ox9 ox9Var2;
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null && (ox9Var = uy9Var.a.U3) != null) {
                    ox9Var.f(i, i2);
                    return;
                }
                return;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null && (ox9Var2 = ty9Var.a.U3) != null) {
                    ox9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(int i) {
        ((kx9) this.b).y0(74, i);
    }

    @Override
    public final void k1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void l(int i) {
        switch (this.a) {
            case 13:
                gwa gwaVar = (gwa) this.b;
                jwa jwaVar = gwaVar.O;
                gwaVar.s = i;
                if (gwaVar.w != i) {
                    gwaVar.d.clear();
                }
                int i2 = gwaVar.N;
                if (gwaVar.b() == 0 && !gwaVar.e.e() && !gwaVar.M) {
                    jwaVar.K1.e(false, true);
                } else {
                    jwaVar.r2.b(i2);
                }
                gwaVar.f();
                int i3 = jwa.S2;
                jwaVar.z0(true);
                return;
            default:
                tgd tgdVar = (tgd) this.b;
                if (!tgdVar.r && i == tgdVar.N) {
                    tgdVar.q0(tgdVar.R.getText().toString().trim());
                    return;
                }
                return;
        }
    }

    @Override
    public final llc m1(int i, int i2) {
        llc m1 = ((tf4) this.b).m1(i, i2);
        if (i2 != 1) {
            return m1;
        }
        return new ux4(m1);
    }

    @Override
    public final void n(boolean z, float f) {
        y9c y9cVar = (y9c) this.b;
        y9cVar.q1 = f;
        y9cVar.x1();
    }

    @Override
    public final long o() {
        return ((pu7) this.b).i0;
    }

    @Override
    public final void onContentChanged() {
        kx9 kx9Var = (kx9) this.b;
        if (kx9Var.C0 != null) {
            boolean r3 = kx9Var.T.r3();
            kx9Var.P0 = r3;
            kx9Var.C0.h(r3);
            kx9Var.C0.invalidate();
        }
        oo3 oo3Var = kx9Var.C0;
        if (oo3Var != null) {
            oo3Var.setLocked(kx9Var.q0());
        }
        Runnable runnable = kx9Var.Q0;
        cn.r(runnable);
        cn.h3(runnable, 1000L);
    }

    @Override
    public final void p() {
        switch (this.a) {
            case 5:
                kv9 kv9Var = (kv9) this.b;
                uy9 uy9Var = kv9Var.S;
                if (uy9Var != null) {
                    uy9Var.a.c4(kv9Var.a);
                    return;
                }
                return;
            default:
                xz9 xz9Var = (xz9) this.b;
                ty9 ty9Var = xz9Var.R;
                if (ty9Var != null) {
                    ty9Var.a.c4(xz9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean p0() {
        ((StickersActivity) this.b).l0();
        return true;
    }

    @Override
    public final void r(float f) {
        Point point = cn.q;
        if (point.x > point.y) {
            ((cjc) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override
    public final void s(boolean z) {
        switch (this.a) {
            case 17:
                eib eibVar = (eib) this.b;
                ep0 ep0Var = eibVar.c0;
                if (ep0Var != null) {
                    ep0Var.a(z, true);
                }
                dd5 dd5Var = eibVar.s;
                if (dd5Var != null) {
                    dd5Var.invalidate();
                    return;
                }
                return;
            default:
                x0c x0cVar = (x0c) this.b;
                ep0 ep0Var2 = x0cVar.c0;
                if (ep0Var2 != null) {
                    ep0Var2.a(z, true);
                }
                dd5 dd5Var2 = x0cVar.s;
                if (dd5Var2 != null) {
                    dd5Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void t(int i, int i2) {
        ox9 ox9Var;
        i2a i2aVar = (i2a) this.b;
        hy9 hy9Var = i2aVar.I;
        if (hy9Var != null && i2aVar.a != null && (ox9Var = hy9Var.a.U3) != null) {
            ox9Var.f(i, i2);
        }
    }

    @Override
    public final jv6 t0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean u() {
        if (((qfa) this.b).a0.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean u0(pw9 pw9Var) {
        return false;
    }

    @Override
    public final void u1(Editable editable) {
        i2a i2aVar = (i2a) this.b;
        mn0 mn0Var = i2aVar.a;
        if (mn0Var != null) {
            mn0Var.s = true;
            mn0Var.r = i2aVar.r.u2;
        }
        i2aVar.w();
        hy9 hy9Var = i2aVar.I;
        if (hy9Var != null && i2aVar.a != null) {
            hy9Var.a();
        }
    }

    @Override
    public final void v(float f, float f2) {
        Runnable runnable = ((guc) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void x(pw9 pw9Var, int i, int i2) {
        hy9 hy9Var;
        f5c textSelectionHelper;
        i2a i2aVar = (i2a) this.b;
        if (!i2aVar.K && i != i2 && (hy9Var = i2aVar.I) != null && (textSelectionHelper = hy9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != i2aVar) {
                i2aVar.post(new e21(this, pw9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final void y() {
        int i;
        kx9 kx9Var = (kx9) this.b;
        ny9 ny9Var = kx9Var.T.y3;
        if (ny9Var != null && ny9Var.w() && kx9Var.T.N4()) {
            i = 1;
        } else {
            i = 0;
        }
        kx9Var.K0(i, true);
        kx9Var.L0();
        kx9Var.J0();
    }

    @Override
    public final void y1() {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null) {
                    az9 az9Var = uy9Var.a;
                    ox9 ox9Var = az9Var.U3;
                    if (ox9Var != null) {
                        ox9Var.g();
                    }
                    az9Var.s3.onContentChanged();
                    return;
                }
                return;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null) {
                    az9 az9Var2 = ty9Var.a;
                    ox9 ox9Var2 = az9Var2.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.g();
                    }
                    az9Var2.s3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        boolean z;
        pu7 pu7Var = (pu7) this.b;
        if (pu7Var.t != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float intrinsicWidth = pu7Var.getIntrinsicWidth();
            float intrinsicHeight = pu7Var.getIntrinsicHeight();
            float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
            float f3 = intrinsicHeight * max;
            float f4 = (f2 - f3) / 2.0f;
            ((pu7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
            return;
        }
        pu7Var.e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final void z1(iga igaVar) {
        ((tf4) this.b).z1(igaVar);
    }

    @Override
    public final void F() {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void w() {
    }

    private final void d0(ArrayList arrayList) {
    }

    private final void h0(ArrayList arrayList) {
    }

    @Override
    public final void E(int i) {
    }

    @Override
    public final void E1(pw9 pw9Var) {
    }

    @Override
    public final void H(int i) {
    }

    @Override
    public final void e(Bundle bundle) {
    }

    @Override
    public final void B(pw9 pw9Var, boolean z) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    public ef9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ef9(View view) {
        this.a = (byte) 16;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? dv8Var = new dv8(view, (byte) 20);
            dv8Var.c = view;
            this.b = dv8Var;
            return;
        }
        this.b = new dv8(view, (byte) 20);
    }

    @Override
    public final void V(tx2 tx2Var, bq bqVar, boolean z) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }

    @Override
    public final void r0(View view, float f, float f2) {
    }
}
