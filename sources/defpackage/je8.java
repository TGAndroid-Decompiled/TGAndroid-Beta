package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.ThemeActivity;
public final class je8 implements q7, oe8, zof, znf, um0, oz8, j49, fk9, mm9, pj9, sha, lx7, jof, wd6, i38, qq6, u2a, h1a, jj2 {
    public final byte a;
    public final Object b;

    public je8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(zd6 zd6Var, long j, long j2) {
        boolean z;
        r63 r63Var = (r63) this.b;
        synchronized (brg.b) {
            z = brg.c;
        }
        if (!z) {
            r63Var.a.y(new IOException(new ConcurrentModificationException()));
            return;
        }
        r63Var.a();
    }

    @Override
    public final void B() {
        zk9 zk9Var = (zk9) this.b;
        zk9Var.M0 = zk9Var.O0;
        zk9Var.H0(false, false);
        zk9Var.K0(2, true);
    }

    @Override
    public final void C(hh3 hh3Var) {
        l6f l6fVar = ((i6f) this.b).z0;
        HashSet hashSet = l6f.v1;
        l6fVar.Y0(hh3Var);
    }

    @Override
    public final int C0() {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 4:
                um0 m0 = m0();
                if (m0 == null) {
                    return 0;
                }
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (ProfileActivity.v0(profileActivity) == null || !ProfileActivity.F0(profileActivity).D0) {
                    return 0;
                }
                return m0.C0();
            default:
                yoa yoaVar = (yoa) obj;
                um0 l0 = l0();
                if (l0 != null && yoaVar.d.h()) {
                    i = l0.C0();
                }
                um0 n0 = n0();
                if (n0 != null) {
                    return en2.f(yoaVar.a, n0.C0(), i);
                }
                return i;
        }
    }

    @Override
    public final float D0() {
        float f;
        float f2 = -1.0f;
        switch (this.a) {
            case 4:
                um0 m0 = m0();
                if (m0 == null) {
                    return -1.0f;
                }
                return m0.D0();
            default:
                yoa yoaVar = (yoa) this.b;
                um0 l0 = l0();
                um0 n0 = n0();
                if (l0 != null) {
                    f2 = l0.D0();
                }
                if (n0 != null) {
                    f = n0.D0();
                } else {
                    f = f2;
                }
                if (f >= 0.0f && f2 >= 0.0f) {
                    return pm.V1(f, f2, yoaVar.a);
                }
                if (yoaVar.a < 0.5f) {
                    return f;
                }
                return f2;
        }
    }

    @Override
    public final void E(gk9 gk9Var, int i, int i2) {
        xl9 xl9Var;
        ate textSelectionHelper;
        vl9 vl9Var;
        ate textSelectionHelper2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                vj9 vj9Var = (vj9) obj;
                if (!vj9Var.n && i != i2 && (xl9Var = vj9Var.h) != null && (textSelectionHelper = xl9Var.a.getTextSelectionHelper()) != null) {
                    if (!textSelectionHelper.w() || textSelectionHelper.W != vj9Var) {
                        vj9Var.post(new o01(this, gk9Var, i2, textSelectionHelper, i, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
            default:
                np9 np9Var = (np9) obj;
                if (!np9Var.x && i != i2 && (vl9Var = np9Var.s) != null && (textSelectionHelper2 = vl9Var.a.getTextSelectionHelper()) != null) {
                    gk9Var.post(new o01(this, gk9Var, i2, textSelectionHelper2, i, (byte) 4));
                    return;
                }
                return;
        }
    }

    @Override
    public final void F() {
        byte b = this.a;
    }

    @Override
    public final boolean F0(float f, float f2) {
        int M = pm.M(9.0f);
        RectF rectF = ((ghf) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override
    public final float H0() {
        float f;
        float f2 = -1.0f;
        switch (this.a) {
            case 4:
                um0 m0 = m0();
                if (m0 == null) {
                    return -1.0f;
                }
                return m0.H0();
            default:
                yoa yoaVar = (yoa) this.b;
                um0 l0 = l0();
                um0 n0 = n0();
                if (l0 != null) {
                    f2 = l0.H0();
                }
                if (n0 != null) {
                    f = n0.H0();
                } else {
                    f = f2;
                }
                if (f >= 0.0f && f2 >= 0.0f) {
                    return pm.V1(f, f2, yoaVar.a);
                }
                if (yoaVar.a < 0.5f) {
                    return f;
                }
                return f2;
        }
    }

    @Override
    public final boolean I() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                if (pm.H3()) {
                    ((ev9) obj).M.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                c41 k = ((zxa) obj).j().k(false);
                k.u = true;
                k.j();
                return true;
        }
    }

    @Override
    public final void J(float f, float f2) {
        Runnable runnable = ((ghf) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void J0(CharSequence charSequence) {
        switch (this.a) {
            case 11:
                xl9 xl9Var = ((vj9) this.b).h;
                if (xl9Var != null && charSequence != null && charSequence.length() > 0) {
                    xl9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void K(String str) {
        ((xe8) this.b).t0(str);
    }

    @Override
    public final ate L() {
        hm9 hm9Var = ((ln9) this.b).R;
        if (hm9Var != null) {
            return hm9Var.a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final boolean M(gk9 gk9Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void N(hm0 hm0Var) {
        zk9 zk9Var = (zk9) this.b;
        if (hm0Var != null && (hm0Var.b instanceof elc) && pm.L1(zk9Var)) {
            s12 s12Var = new s12(zk9Var.getParentActivity(), zk9Var, false, false, false, zk9Var.getResourceProvider());
            s12Var.g3 = new fk7((byte) 26);
            s12Var.T0 = true;
            s12Var.E2.setVisibility(8);
            s12Var.y4 = new da8(zk9Var, hm0Var, s12Var, (byte) 6);
            s12Var.u0();
            s12Var.show();
        }
    }

    @Override
    public final boolean N0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void O(CharSequence charSequence) {
        hm9 hm9Var = ((ln9) this.b).R;
        if (hm9Var != null && charSequence != null && charSequence.length() > 0) {
            hm9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void O0() {
        Iterator it = ((hl8) this.b).h.iterator();
        while (it.hasNext()) {
            el8 el8Var = (el8) it.next();
            el8Var.i.execute(new dl8(el8Var.h, (byte) 1));
        }
    }

    @Override
    public final void R(nm9 nm9Var, View view) {
        zk9 zk9Var = (zk9) this.b;
        wx5 K = wx5.K(zk9Var, view);
        K.h0 = true;
        zk9Var.getParentActivity();
        zk9Var.getResourceProvider();
        zk9Var.B0 = bn9.b(K, zk9Var, nm9Var, false);
    }

    @Override
    public final void R0(Editable editable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                vj9 vj9Var = (vj9) obj;
                hm0 hm0Var = vj9Var.f;
                if (hm0Var != null) {
                    hm0Var.s = true;
                    hm0Var.r = vj9Var.d.u2;
                }
                if (hm0Var != null) {
                    wjc wjcVar = hm0Var.b;
                    if (wjcVar instanceof mkc) {
                        ((mkc) wjcVar).title = eq9.f(editable);
                    }
                }
                xl9 xl9Var = vj9Var.h;
                if (xl9Var != null && vj9Var.f != null) {
                    om9 om9Var = xl9Var.a;
                    dl9 dl9Var = om9Var.U3;
                    if (dl9Var != null) {
                        dl9Var.g();
                    }
                    om9Var.s3.onContentChanged();
                    return;
                }
                return;
            default:
                ((np9) obj).h();
                return;
        }
    }

    @Override
    public final zse S() {
        return (ln9) this.b;
    }

    @Override
    public final void T(l49 l49Var) {
        t49 t49Var = (t49) this.b;
        FrameLayout frameLayout = t49Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(l49Var);
        }
        if (t49Var.J == l49Var) {
            t49Var.J = null;
        }
        h59 h59Var = t49Var.d;
        if (h59Var != null) {
            h59Var.setScanHidden(false);
        }
    }

    @Override
    public final void T0(gk9 gk9Var) {
        hm0 hm0Var;
        om9 om9Var;
        ArrayList arrayList;
        int indexOf;
        hm0 hm0Var2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                vj9 vj9Var = (vj9) obj;
                xl9 xl9Var = vj9Var.h;
                if (xl9Var != null && (hm0Var = vj9Var.f) != null && (indexOf = (arrayList = (om9Var = xl9Var.a).w3).indexOf(hm0Var)) >= 0) {
                    mkc mkcVar = (mkc) hm0Var.b;
                    if (!mkcVar.open) {
                        mkcVar.open = true;
                        om9Var.j3.O(true);
                    }
                    int i = indexOf + 1;
                    if (i < arrayList.size() && !((hm0) arrayList.get(i)).i && !om9.C3((hm0) arrayList.get(i))) {
                        om9Var.post(new kl9(om9Var, (hm0) arrayList.get(i), (byte) 25));
                        return;
                    }
                    return;
                }
                return;
            default:
                np9 np9Var = (np9) obj;
                vl9 vl9Var = np9Var.s;
                if (vl9Var != null && (hm0Var2 = np9Var.a) != null) {
                    om9 om9Var2 = vl9Var.a;
                    ArrayList arrayList2 = om9Var2.w3;
                    long j = hm0Var2.t;
                    if (j != 0) {
                        int i2 = -1;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((hm0) arrayList2.get(i3)).k.contains(Long.valueOf(j))) {
                                i2 = i3;
                            }
                        }
                        if (i2 >= 0) {
                            dl9 dl9Var = om9Var2.U3;
                            if (dl9Var != null) {
                                dl9Var.d();
                            }
                            hm0 hm0Var3 = new hm0(new TLObject(), 0, 0);
                            ArrayList arrayList3 = hm0Var2.k;
                            ArrayList arrayList4 = hm0Var3.k;
                            arrayList4.addAll(arrayList3);
                            if (!arrayList4.isEmpty()) {
                                of4.w(1, arrayList4);
                            }
                            arrayList2.add(i2 + 1, hm0Var3);
                            om9Var2.C4();
                            om9Var2.j3.O(false);
                            dl9 dl9Var2 = om9Var2.U3;
                            if (dl9Var2 != null) {
                                dl9Var2.h();
                            }
                            om9Var2.post(new kl9(om9Var2, hm0Var3, (byte) 26));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final void V() {
        int i;
        int i2;
        pe8 pe8Var = (pe8) this.b;
        c8 c8Var = pe8Var.U;
        if (pe8Var.c0) {
            i = 2131744869;
        } else {
            i = 2131744868;
        }
        c8Var.setText(rf6.M0(i, null));
        c8 c8Var2 = pe8Var.U;
        if (pe8Var.c0) {
            i2 = 2131232234;
        } else {
            i2 = 2131232223;
        }
        c8Var2.setIcon(i2);
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ut5 J0 = pm.J0(qbgVar, false);
                ny9 ny9Var = (ny9) obj;
                ny9Var.w.setPadding(J0.a, J0.b, J0.c, J0.d);
                ny9Var.s.requestLayout();
                return qbg.b;
            default:
                l0f l0fVar = (l0f) obj;
                ut5 g = qbgVar.a.g(519);
                l0fVar.n = g;
                l0fVar.c.setPadding(g.a, g.b, g.c, g.d);
                l0fVar.b.requestLayout();
                return qbg.b;
        }
    }

    @Override
    public final hm0 W() {
        return ((ln9) this.b).a;
    }

    @Override
    public final boolean W0(boolean z) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean X() {
        hm9 hm9Var = ((ln9) this.b).R;
        if (hm9Var != null && hm9Var.a.e5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void Y() {
        zk9 zk9Var = (zk9) this.b;
        int i = 0;
        zk9Var.H0(false, true);
        int i2 = zk9Var.M0;
        if (i2 != 2) {
            i = i2;
        }
        zk9Var.K0(i, true);
    }

    @Override
    public final wx5 Z(View view) {
        return wx5.K((zk9) this.b, view);
    }

    @Override
    public final void a(int i, p43 p43Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, p43Var.i, j, i2);
    }

    @Override
    public final int a0() {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 4:
                um0 m0 = m0();
                if (m0 == null) {
                    return 0;
                }
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (ProfileActivity.v0(profileActivity) == null || !ProfileActivity.F0(profileActivity).D0) {
                    return 0;
                }
                return m0.a0();
            default:
                yoa yoaVar = (yoa) obj;
                um0 l0 = l0();
                if (l0 != null && yoaVar.d.h()) {
                    i = l0.a0();
                }
                um0 n0 = n0();
                if (n0 != null) {
                    return en2.f(yoaVar.a, n0.a0(), i);
                }
                return i;
        }
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void b0(int i, int i2) {
        dl9 dl9Var;
        hm9 hm9Var = ((ln9) this.b).R;
        if (hm9Var != null && (dl9Var = hm9Var.a.U3) != null) {
            dl9Var.f(i, i2);
        }
    }

    @Override
    public final void b1(bpf bpfVar) {
        Iterator it = ((hl8) this.b).h.iterator();
        while (it.hasNext()) {
            el8 el8Var = (el8) it.next();
            kmf a = kmf.a(bpfVar, -9223372036854775807L);
            el8Var.i.execute(new ky7(el8Var, el8Var.h, a, (byte) 21));
        }
    }

    @Override
    public final void c(String str) {
        t49 t49Var = (t49) this.b;
        if (t49Var.getParentActivity() != null) {
            j4h.u(t49Var.getParentActivity(), str);
        }
    }

    @Override
    public final void c0() {
        ((ghf) this.b).h.c(true);
    }

    @Override
    public final float c1() {
        float f = 0.0f;
        switch (this.a) {
            case 4:
                um0 m0 = m0();
                if (m0 == null) {
                    return 0.0f;
                }
                return m0.c1();
            default:
                um0 l0 = l0();
                um0 n0 = n0();
                if (l0 != null) {
                    f = l0.c1();
                }
                if (n0 != null) {
                    return pm.V1(n0.c1(), f, ((yoa) this.b).a);
                }
                return f;
        }
    }

    @Override
    public final void d(gk9 gk9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                xl9 xl9Var = ((vj9) obj).h;
                if (xl9Var != null) {
                    om9 om9Var = xl9Var.a;
                    om9Var.r4(gk9Var);
                    om9Var.s3.D(gk9Var, true);
                    return;
                }
                return;
            case 12:
            default:
                vl9 vl9Var = ((np9) obj).s;
                if (vl9Var != null) {
                    om9 om9Var2 = vl9Var.a;
                    om9Var2.r4(gk9Var);
                    om9Var2.s3.D(gk9Var, true);
                    return;
                }
                return;
            case 13:
                hm9 hm9Var = ((ln9) obj).R;
                if (hm9Var != null) {
                    om9 om9Var3 = hm9Var.a;
                    om9Var3.r4(gk9Var);
                    om9Var3.s3.D(gk9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d0() {
        zk9 zk9Var = (zk9) this.b;
        zk9Var.M0();
        wj3 wj3Var = zk9Var.C0;
        if (wj3Var == null) {
            return;
        }
        wj3Var.setLocked(zk9Var.q0());
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final void e(dpf dpfVar) {
        Iterator it = ((hl8) this.b).h.iterator();
        while (it.hasNext()) {
            el8 el8Var = (el8) it.next();
            el8Var.i.execute(new y78(el8Var.h, dpfVar, (byte) 21));
        }
    }

    @Override
    public final void e0() {
        hm9 hm9Var = ((ln9) this.b).R;
        if (hm9Var != null) {
            om9 om9Var = hm9Var.a;
            dl9 dl9Var = om9Var.U3;
            if (dl9Var != null) {
                dl9Var.g();
            }
            om9Var.s3.onContentChanged();
        }
    }

    @Override
    public final void f() {
        xe8 xe8Var = (xe8) this.b;
        xe8Var.a.j0();
        xe8Var.b.j0();
    }

    @Override
    public final void f0(lm9 lm9Var, View view) {
        zk9 zk9Var = (zk9) this.b;
        wx5 K = wx5.K(zk9Var, view);
        K.h0 = true;
        zk9Var.B0 = bn9.c(K, zk9Var, zk9Var.getParentActivity(), zk9Var.getResourceProvider(), lm9Var, false);
    }

    @Override
    public final int f1() {
        int i = 0;
        switch (this.a) {
            case 4:
                um0 m0 = m0();
                if (m0 == null) {
                    return 0;
                }
                return m0.f1();
            default:
                um0 l0 = l0();
                um0 n0 = n0();
                if (l0 != null) {
                    i = l0.f1();
                }
                if (n0 != null) {
                    return en2.f(((yoa) this.b).a, n0.f1(), i);
                }
                return i;
        }
    }

    @Override
    public final void finish() {
        Point point = pm.q;
        if (point.x > point.y) {
            ((i6f) this.b).z0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        hh8 hh8Var = secretMediaViewer.H;
        if (hh8Var != null) {
            long U = hh8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.H.p0(f * ((float) U), false);
            }
            secretMediaViewer.H.g0();
        }
    }

    @Override
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        ((r63) this.b).a.y(iOException);
        return f17.y;
    }

    @Override
    public final float get() {
        return ((e6b) this.b).J;
    }

    @Override
    public final CharSequence getContentDescription() {
        uve uveVar = (uve) this.b;
        byte b = uveVar.c;
        return String.valueOf(Math.round((uveVar.b.getProgress() * (uveVar.d - b)) + b));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        hh8 hh8Var = secretMediaViewer.H;
        if (hh8Var != null) {
            hh8Var.f0();
            long U = secretMediaViewer.H.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.H.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final int h0() {
        uve uveVar = (uve) this.b;
        return uveVar.d - uveVar.c;
    }

    @Override
    public final boolean i(float f) {
        int[] iArr;
        zk9 zk9Var = (zk9) this.b;
        FrameLayout frameLayout = zk9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        zk9Var.H0(z, true);
        return z;
    }

    @Override
    public final void i0() {
        ((ghf) this.b).h.c(false);
    }

    @Override
    public final int j() {
        int i;
        y57 y57Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                um0 m0 = m0();
                if (m0 != null) {
                    return m0.j();
                }
                return ave.u0(ave.A8, ((ProfileActivity) obj).D0);
            default:
                yoa yoaVar = (yoa) obj;
                um0 l0 = l0();
                if (l0 != null) {
                    i = l0.j();
                } else {
                    i = 0;
                }
                if (yoaVar.a < 1.0f && (y57Var = yoaVar.d) != null) {
                    return en2.f(yoaVar.a, y57Var.getButtonsGlassBackgroundColor(), i);
                }
                return i;
        }
    }

    @Override
    public final boolean j0(gk9 gk9Var) {
        switch (this.a) {
            case 11:
                vj9 vj9Var = (vj9) this.b;
                if (vj9Var.h == null || vj9Var.f == null || gk9Var.length() != 0) {
                    return false;
                }
                vj9Var.h.a(vj9Var.f);
                return true;
            default:
                return false;
        }
    }

    @Override
    public final void k() {
        ln9 ln9Var = (ln9) this.b;
        hm9 hm9Var = ln9Var.R;
        if (hm9Var != null) {
            hm9Var.a.c4(ln9Var.a);
        }
    }

    @Override
    public final void k0() {
        hm0 hm0Var;
        switch (this.a) {
            case 11:
                vj9 vj9Var = (vj9) this.b;
                xl9 xl9Var = vj9Var.h;
                if (xl9Var != null && (hm0Var = vj9Var.f) != null) {
                    xl9Var.a(hm0Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean l() {
        switch (this.a) {
            case 11:
                vj9 vj9Var = (vj9) this.b;
                xl9 xl9Var = vj9Var.h;
                if (xl9Var == null || vj9Var.f == null) {
                    return false;
                }
                return xl9Var.a.e5();
            default:
                return false;
        }
    }

    public final um0 l0() {
        y57 y57Var = ((yoa) this.b).d;
        if (y57Var != null) {
            return y57Var.getMenuGlassColorProvider();
        }
        return null;
    }

    public final um0 m0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        if (ProfileActivity.j0(profileActivity) != null) {
            return ProfileActivity.k0(profileActivity).getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void n(boolean z, float f) {
        uve uveVar = (uve) this.b;
        ThemeActivity themeActivity = uveVar.L;
        byte b = uveVar.c;
        themeActivity.M0(Math.round(((uveVar.d - b) * f) + b));
    }

    public final um0 n0() {
        y57 y57Var;
        yoa yoaVar = (yoa) this.b;
        if (yoaVar.a < 1.0f && (y57Var = yoaVar.d) != null) {
            return y57Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void o(cq9 cq9Var, String str) {
        zk9 zk9Var = (zk9) this.b;
        o4f o4fVar = zk9Var.D0;
        if (o4fVar == null) {
            o4fVar = new o4f(new s09(this, (byte) 12), zk9Var.getResourceProvider());
            zk9Var.D0 = o4fVar;
        }
        o4fVar.k(cq9Var, str);
    }

    @Override
    public final int o1() {
        int i = 0;
        switch (this.a) {
            case 4:
                um0 m0 = m0();
                if (m0 == null) {
                    return 0;
                }
                return m0.o1();
            default:
                um0 l0 = l0();
                um0 n0 = n0();
                if (l0 != null) {
                    i = l0.o1();
                }
                if (n0 != null) {
                    return en2.f(((yoa) this.b).a, n0.o1(), i);
                }
                return i;
        }
    }

    @Override
    public final void onContentChanged() {
        zk9 zk9Var = (zk9) this.b;
        if (zk9Var.C0 != null) {
            boolean r3 = zk9Var.T.r3();
            zk9Var.P0 = r3;
            zk9Var.C0.h(r3);
            zk9Var.C0.invalidate();
        }
        wj3 wj3Var = zk9Var.C0;
        if (wj3Var != null) {
            wj3Var.setLocked(zk9Var.q0());
        }
        Runnable runnable = zk9Var.Q0;
        pm.r(runnable);
        pm.i3(runnable, 1000L);
    }

    @Override
    public final void onError(bof bofVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onFirstFrameRendered() {
        Iterator it = ((hl8) this.b).h.iterator();
        while (it.hasNext()) {
            el8 el8Var = (el8) it.next();
            el8Var.i.execute(new dl8(el8Var.h, (byte) 2));
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        byte b = this.a;
    }

    @Override
    public final void onSeekFinished(cl clVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(cl clVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ur8 ur8Var = (ur8) obj;
                tr8 tr8Var = ur8Var.P;
                pm.r(tr8Var);
                bof bofVar = ur8Var.H;
                if (bofVar != null && bofVar.c0()) {
                    pm.h3(tr8Var);
                    return;
                }
                return;
            default:
                ma9 ma9Var = (ma9) obj;
                if (z && ma9Var.n.S() >= 0) {
                    ma9Var.x = true;
                }
                vk8 vk8Var = ma9Var.f;
                nv8 nv8Var = ma9Var.y;
                vk8Var.a(z, true);
                pm.r(nv8Var);
                if (z) {
                    pm.i3(nv8Var, 16L);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 3:
                ((ur8) this.b).h();
                return;
            default:
                return;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        byte b = this.a;
    }

    @Override
    public final void r(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i != 6 && i != 7 && i != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override
    public final void s(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final void u(int i) {
        ((zk9) this.b).x0(74, i);
    }

    @Override
    public final void v(float f) {
        Point point = pm.q;
        if (point.x > point.y) {
            ((i6f) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override
    public final void v0() {
        hm9 hm9Var = ((ln9) this.b).R;
        if (hm9Var != null) {
            hm9Var.a.f4();
        }
    }

    @Override
    public final void w() {
        int i;
        zk9 zk9Var = (zk9) this.b;
        cm9 cm9Var = zk9Var.T.y3;
        if (cm9Var != null && cm9Var.w() && zk9Var.T.N4()) {
            i = 1;
        } else {
            i = 0;
        }
        zk9Var.K0(i, true);
        zk9Var.L0();
        zk9Var.J0();
    }

    @Override
    public final void x1(float f) {
        ((e6b) this.b).setOutlineWidth(f);
    }

    @Override
    public final int y0() {
        int i = 0;
        switch (this.a) {
            case 4:
                um0 m0 = m0();
                if (m0 == null) {
                    return 0;
                }
                return m0.y0();
            default:
                um0 l0 = l0();
                um0 n0 = n0();
                if (l0 != null) {
                    i = l0.y0();
                }
                if (n0 != null) {
                    return en2.f(((yoa) this.b).a, n0.y0(), i);
                }
                return i;
        }
    }

    @Override
    public final void z() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void onRenderedFirstFrame(cl clVar) {
        byte b = this.a;
    }

    private final void o0() {
    }

    private final void p0() {
    }

    private final void q0() {
    }

    private final void u0() {
    }

    private final void x0() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void H() {
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void shutdown() {
    }

    @Override
    public final void start() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void y() {
    }

    private final void A0(cl clVar) {
    }

    private final void B0(cl clVar) {
    }

    private final void E0(cl clVar) {
    }

    private final void G0(cl clVar) {
    }

    private final void I0(SurfaceTexture surfaceTexture) {
    }

    private final void t0(CharSequence charSequence) {
    }

    private final void w0(cl clVar) {
    }

    private final void z0(cl clVar) {
    }

    @Override
    public final void P(int i) {
    }

    private final void K0(int i, int i2) {
    }

    private final void L0(int i, int i2) {
    }

    private final void r0(bof bofVar, Exception exc) {
    }

    private final void s0(bof bofVar, Exception exc) {
    }

    @Override
    public final void D(gk9 gk9Var, boolean z) {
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
    public final void q(View view, float f, float f2) {
    }

    private final void M0(int i, int i2, float f, int i3) {
    }

    private final void P0(int i, int i2, float f, int i3) {
    }

    @Override
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
    }

    @Override
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
    }
}
