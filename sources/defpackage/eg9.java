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
public final class eg9 implements y3d, uw9, zz9, ox9, vf4, g2d, vda, fb5, p3b, zwa, syb, cha, ofa, sn2, hnd, jud, sud {
    public final byte a;
    public Object b;

    public eg9(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                return;
            case 12:
                this.b = new HashSet();
                return;
            case 19:
                this.b = new wuf((byte) 18);
                return;
            case 22:
                this.b = new SparseArray();
                return;
            default:
                this.b = new fxd((byte) 25);
                return;
        }
    }

    @Override
    public final void A() {
        ly9 ly9Var = (ly9) this.b;
        ly9Var.M0 = ly9Var.O0;
        ly9Var.H0(false, false);
        ly9Var.K0(2, true);
    }

    @Override
    public final void A1(iha ihaVar) {
        ((vf4) this.b).A1(ihaVar);
    }

    @Override
    public final int C(View view) {
        return gp9.y(view) - ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final m6c E0() {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var == null) {
                    return null;
                }
                return vz9Var.a.getTextSelectionHelper();
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var == null) {
                    return null;
                }
                return uz9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final void G(nn0 nn0Var) {
        ly9 ly9Var = (ly9) this.b;
        if (nn0Var != null && (nn0Var.b instanceof TL_iv.pageBlockMap) && cn.L1(ly9Var)) {
            a52 a52Var = new a52(ly9Var.getParentActivity(), ly9Var, false, false, false, ly9Var.getResourceProvider());
            a52Var.g3 = new q6g((byte) 25);
            a52Var.T0 = true;
            a52Var.E2.setVisibility(8);
            a52Var.y4 = new kl8(ly9Var, nn0Var, a52Var, (byte) 6);
            a52Var.u0();
            a52Var.show();
        }
    }

    @Override
    public final mv6 H0() {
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
    public final void K(cm3 cm3Var) {
        qkc qkcVar = ((mkc) this.b).z0;
        HashSet hashSet = qkc.v1;
        qkcVar.Y0(cm3Var);
    }

    @Override
    public final boolean L(px9 px9Var) {
        return false;
    }

    @Override
    public final View L1(int i) {
        return ((gp9) this.b).q(i);
    }

    @Override
    public final void M(boolean z, float[] fArr) {
        ((pga) this.b).a0.d(z, fArr);
    }

    @Override
    public final float N() {
        int h;
        switch (this.a) {
            case 17:
                h = zi0.h(((djb) this.b).f0);
                break;
            default:
                h = zi0.h(((d2c) this.b).f0);
                break;
        }
        return y50.d(9.66f, h, 0);
    }

    @Override
    public final void N0(CharSequence charSequence) {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null && charSequence != null && charSequence.length() > 0) {
                    vz9Var.a.C4(charSequence.toString());
                    return;
                }
                return;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null && charSequence != null && charSequence.length() > 0) {
                    uz9Var.a.C4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final void O(Bundle bundle) {
        gwd gwdVar = (gwd) this.b;
        ReentrantLock reentrantLock = gwdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = gwdVar.k;
            if (bundle2 == null) {
                gwdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            gwdVar.l = vx2.f;
            gwdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void P() {
        ((pvc) this.b).h.c(true);
    }

    @Override
    public final boolean Q() {
        return true;
    }

    @Override
    public final int R() {
        switch (this.a) {
            case 17:
                return ((djb) this.b).g0;
            default:
                return ((d2c) this.b).g0;
        }
    }

    @Override
    public final void S(a0a a0aVar, View view) {
        ly9 ly9Var = (ly9) this.b;
        g76 K = g76.K(ly9Var, view);
        K.h0 = true;
        ly9Var.getParentActivity();
        ly9Var.getResourceProvider();
        ly9Var.B0 = o0a.b(K, ly9Var, a0aVar, false);
    }

    @Override
    public final void T() {
        ly9 ly9Var = (ly9) this.b;
        int i = 0;
        ly9Var.H0(false, true);
        int i2 = ly9Var.M0;
        if (i2 != 2) {
            i = i2;
        }
        ly9Var.K0(i, true);
    }

    @Override
    public final void U() {
        ((pvc) this.b).h.c(false);
    }

    @Override
    public final int U0() {
        gp9 gp9Var = (gp9) this.b;
        return gp9Var.n - gp9Var.B();
    }

    @Override
    public final int U1(View view) {
        return gp9.v(view) + ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final g76 W(View view) {
        return g76.K((ly9) this.b, view);
    }

    @Override
    public final l6c W0() {
        switch (this.a) {
            case 5:
                return (lw9) this.b;
            default:
                return (y0a) this.b;
        }
    }

    @Override
    public final void X() {
        lud ludVar = (lud) this.b;
        Iterator it = ((ku) ludVar.f.values()).iterator();
        while (it.hasNext()) {
            ((yb5) it.next()).c();
        }
        ludVar.o.J = Collections.EMPTY_SET;
    }

    @Override
    public final void Y() {
        ly9 ly9Var = (ly9) this.b;
        ly9Var.M0();
        qo3 qo3Var = ly9Var.C0;
        if (qo3Var == null) {
            return;
        }
        qo3Var.setLocked(ly9Var.q0());
    }

    @Override
    public final void Y0(CharSequence charSequence) {
        jz9 jz9Var = ((j3a) this.b).I;
        if (jz9Var != null && charSequence != null && charSequence.length() > 0) {
            jz9Var.a.C4(charSequence.toString());
        }
    }

    @Override
    public final void Z(yz9 yz9Var, View view) {
        ly9 ly9Var = (ly9) this.b;
        g76 K = g76.K(ly9Var, view);
        K.h0 = true;
        ly9Var.B0 = o0a.c(K, ly9Var, ly9Var.getParentActivity(), ly9Var.getResourceProvider(), yz9Var, false);
    }

    @Override
    public final void a(px9 px9Var) {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null) {
                    b0a b0aVar = vz9Var.a;
                    b0aVar.q4(px9Var);
                    b0aVar.s3.B(px9Var, true);
                    return;
                }
                return;
            case 6:
            default:
                jz9 jz9Var = ((j3a) this.b).I;
                if (jz9Var != null) {
                    b0a b0aVar2 = jz9Var.a;
                    b0aVar2.q4(px9Var);
                    b0aVar2.s3.B(px9Var, true);
                    return;
                }
                return;
            case 7:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null) {
                    b0a b0aVar3 = uz9Var.a;
                    b0aVar3.q4(px9Var);
                    b0aVar3.s3.B(px9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void a0() {
        ((vf4) this.b).a0();
    }

    @Override
    public final nn0 a1() {
        switch (this.a) {
            case 5:
                return ((lw9) this.b).a;
            default:
                return ((y0a) this.b).a;
        }
    }

    @Override
    public final void b() {
        lud ludVar = (lud) this.b;
        ReentrantLock reentrantLock = ludVar.a;
        reentrantLock.lock();
        try {
            ludVar.m = new dud(ludVar, ludVar.j, ludVar.k, ludVar.d, ludVar.l, reentrantLock, ludVar.c);
            ludVar.m.X();
            ludVar.b.signalAll();
        } finally {
            ludVar.a.unlock();
        }
    }

    public final void b0(zq9 zq9Var) {
        for (int i = 0; i < zq9Var.d; i++) {
            ((HashSet) this.b).add(new dsa(((Integer) zq9Var.get(i)).intValue()));
        }
    }

    @Override
    public final boolean b1() {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var == null || !vz9Var.a.d5()) {
                    return false;
                }
                return true;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var == null || !uz9Var.a.d5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final fj0 c(fj0 fj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final defpackage.xh8 c0(defpackage.ab7 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg9.c0(ab7):xh8");
    }

    @Override
    public final void c2() {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null) {
                    vz9Var.a.e4();
                    return;
                }
                return;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null) {
                    uz9Var.a.e4();
                    return;
                }
                return;
        }
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) m11.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final boolean d(float f) {
        int[] iArr;
        ly9 ly9Var = (ly9) this.b;
        FrameLayout frameLayout = ly9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        ly9Var.H0(z, true);
        return z;
    }

    @Override
    public final boolean e0(float f, float f2) {
        int M = cn.M(9.0f);
        RectF rectF = ((pvc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override
    public final void f(vx2 vx2Var) {
        gwd gwdVar = (gwd) this.b;
        ReentrantLock reentrantLock = gwdVar.o;
        reentrantLock.lock();
        try {
            gwdVar.l = vx2Var;
            gwdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final void finish() {
        Point point = cn.q;
        if (point.x > point.y) {
            ((mkc) this.b).z0.finishPreviewFragment();
        }
    }

    @Override
    public final boolean g() {
        j3a j3aVar = (j3a) this.b;
        jz9 jz9Var = j3aVar.I;
        if (jz9Var != null && j3aVar.a != null) {
            return jz9Var.a.d5();
        }
        return false;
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
        return (StaticsBoundaryInterface) m11.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final int h0() {
        return ((gp9) this.b).F();
    }

    @Override
    public final void i(w3a w3aVar, String str) {
        ly9 ly9Var = (ly9) this.b;
        oic oicVar = ly9Var.D0;
        if (oicVar == null) {
            oicVar = new oic(new jk9(this, (byte) 7), ly9Var.getResourceProvider());
            ly9Var.D0 = oicVar;
        }
        oicVar.k(w3aVar, str);
    }

    @Override
    public final boolean i0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean i1(int i) {
        switch (this.a) {
            case 13:
                if (i == ((gxa) this.b).r) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    @Override
    public final void j(int i) {
        vx2 vx2Var;
        gwd gwdVar = (gwd) this.b;
        ReentrantLock reentrantLock = gwdVar.o;
        reentrantLock.lock();
        try {
            if (!gwdVar.n && (vx2Var = gwdVar.m) != null && vx2Var.d()) {
                gwdVar.n = true;
                gwdVar.e.onConnectionSuspended(i);
            } else {
                gwdVar.n = false;
                gwdVar.b.j(i);
                gwdVar.m = null;
                gwdVar.l = null;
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
    public final void k(int i) {
        ((ly9) this.b).y0(74, i);
    }

    @Override
    public final void k1(int i, int i2) {
        py9 py9Var;
        py9 py9Var2;
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null && (py9Var = vz9Var.a.U3) != null) {
                    py9Var.f(i, i2);
                    return;
                }
                return;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null && (py9Var2 = uz9Var.a.U3) != null) {
                    py9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(int i) {
        switch (this.a) {
            case 13:
                gxa gxaVar = (gxa) this.b;
                jxa jxaVar = gxaVar.O;
                gxaVar.s = i;
                if (gxaVar.w != i) {
                    gxaVar.d.clear();
                }
                int i2 = gxaVar.N;
                if (gxaVar.b() == 0 && !gxaVar.e.e() && !gxaVar.M) {
                    jxaVar.K1.e(false, true);
                } else {
                    jxaVar.r2.b(i2);
                }
                gxaVar.f();
                int i3 = jxa.S2;
                jxaVar.z0(true);
                return;
            default:
                cid cidVar = (cid) this.b;
                if (!cidVar.r && i == cidVar.N) {
                    cidVar.q0(cidVar.R.getText().toString().trim());
                    return;
                }
                return;
        }
    }

    @Override
    public final void l1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void n(boolean z, float f) {
        hbc hbcVar = (hbc) this.b;
        hbcVar.q1 = f;
        hbcVar.x1();
    }

    @Override
    public final vmc n1(int i, int i2) {
        vmc n1 = ((vf4) this.b).n1(i, i2);
        if (i2 != 1) {
            return n1;
        }
        return new wx4(n1);
    }

    @Override
    public final long o() {
        return ((dv7) this.b).i0;
    }

    @Override
    public final void onContentChanged() {
        ly9 ly9Var = (ly9) this.b;
        if (ly9Var.C0 != null) {
            boolean q3 = ly9Var.T.q3();
            ly9Var.P0 = q3;
            ly9Var.C0.h(q3);
            ly9Var.C0.invalidate();
        }
        qo3 qo3Var = ly9Var.C0;
        if (qo3Var != null) {
            qo3Var.setLocked(ly9Var.q0());
        }
        Runnable runnable = ly9Var.Q0;
        cn.r(runnable);
        cn.h3(runnable, 1000L);
    }

    @Override
    public final void p() {
        switch (this.a) {
            case 5:
                lw9 lw9Var = (lw9) this.b;
                vz9 vz9Var = lw9Var.S;
                if (vz9Var != null) {
                    vz9Var.a.b4(lw9Var.a);
                    return;
                }
                return;
            default:
                y0a y0aVar = (y0a) this.b;
                uz9 uz9Var = y0aVar.R;
                if (uz9Var != null) {
                    uz9Var.a.b4(y0aVar.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean q0() {
        ((StickersActivity) this.b).l0();
        return true;
    }

    @Override
    public final void r(float f) {
        Point point = cn.q;
        if (point.x > point.y) {
            ((mkc) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override
    public final void s(boolean z) {
        switch (this.a) {
            case 17:
                djb djbVar = (djb) this.b;
                fp0 fp0Var = djbVar.c0;
                if (fp0Var != null) {
                    fp0Var.a(z, true);
                }
                gd5 gd5Var = djbVar.s;
                if (gd5Var != null) {
                    gd5Var.invalidate();
                    return;
                }
                return;
            default:
                d2c d2cVar = (d2c) this.b;
                fp0 fp0Var2 = d2cVar.c0;
                if (fp0Var2 != null) {
                    fp0Var2.a(z, true);
                }
                gd5 gd5Var2 = d2cVar.s;
                if (gd5Var2 != null) {
                    gd5Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void t(int i, int i2) {
        py9 py9Var;
        j3a j3aVar = (j3a) this.b;
        jz9 jz9Var = j3aVar.I;
        if (jz9Var != null && j3aVar.a != null && (py9Var = jz9Var.a.U3) != null) {
            py9Var.f(i, i2);
        }
    }

    @Override
    public final boolean u() {
        if (((pga) this.b).a0.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final mv6 u0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void v(float f, float f2) {
        Runnable runnable = ((pvc) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final boolean v0(px9 px9Var) {
        return false;
    }

    @Override
    public final void v1(Editable editable) {
        j3a j3aVar = (j3a) this.b;
        nn0 nn0Var = j3aVar.a;
        if (nn0Var != null) {
            nn0Var.s = true;
            nn0Var.r = j3aVar.r.u2;
        }
        j3aVar.w();
        jz9 jz9Var = j3aVar.I;
        if (jz9Var != null && j3aVar.a != null) {
            jz9Var.a();
        }
    }

    @Override
    public final void x(px9 px9Var, int i, int i2) {
        jz9 jz9Var;
        m6c textSelectionHelper;
        j3a j3aVar = (j3a) this.b;
        if (!j3aVar.K && i != i2 && (jz9Var = j3aVar.I) != null && (textSelectionHelper = jz9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != j3aVar) {
                j3aVar.post(new g21(this, px9Var, i2, textSelectionHelper, i, (byte) 5));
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
        ly9 ly9Var = (ly9) this.b;
        pz9 pz9Var = ly9Var.T.y3;
        if (pz9Var != null && pz9Var.w() && ly9Var.T.M4()) {
            i = 1;
        } else {
            i = 0;
        }
        ly9Var.K0(i, true);
        ly9Var.L0();
        ly9Var.J0();
    }

    @Override
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        boolean z;
        dv7 dv7Var = (dv7) this.b;
        if (dv7Var.t != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float intrinsicWidth = dv7Var.getIntrinsicWidth();
            float intrinsicHeight = dv7Var.getIntrinsicHeight();
            float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
            float f3 = intrinsicHeight * max;
            float f4 = (f2 - f3) / 2.0f;
            ((dv7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
            return;
        }
        dv7Var.e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final void z1() {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null) {
                    b0a b0aVar = vz9Var.a;
                    py9 py9Var = b0aVar.U3;
                    if (py9Var != null) {
                        py9Var.g();
                    }
                    b0aVar.s3.onContentChanged();
                    return;
                }
                return;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null) {
                    b0a b0aVar2 = uz9Var.a;
                    py9 py9Var2 = b0aVar2.U3;
                    if (py9Var2 != null) {
                        py9Var2.g();
                    }
                    b0aVar2.s3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void F() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void w0() {
    }

    private final void d0(ArrayList arrayList) {
    }

    private final void g0(ArrayList arrayList) {
    }

    @Override
    public final void E(int i) {
    }

    @Override
    public final void F1(px9 px9Var) {
    }

    @Override
    public final void H(int i) {
    }

    @Override
    public final void e(Bundle bundle) {
    }

    @Override
    public final void B(px9 px9Var, boolean z) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    public eg9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public eg9(View view) {
        this.a = (byte) 16;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? dw8Var = new dw8(view, (byte) 20);
            dw8Var.c = view;
            this.b = dw8Var;
            return;
        }
        this.b = new dw8(view, (byte) 20);
    }

    @Override
    public final void V(vx2 vx2Var, bq bqVar, boolean z) {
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
