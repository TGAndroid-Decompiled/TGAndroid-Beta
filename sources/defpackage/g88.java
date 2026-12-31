package defpackage;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.Editable;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.m;
public class g88 implements q88, jj8, uc9, oe8, hmf, g31, lx7, hze, afb, rpf, pj9, xq5, fk9, y94, znf, dba, v19, zka, v63, lna {
    public final byte a;
    public final Object b;

    public g88(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final c8 A(String str) {
        c8 g = ((wx5) this.b).g();
        g.setText(str);
        return g;
    }

    public final void A0(rc9 rc9Var, n59 n59Var, n59 n59Var2) {
        int i;
        int i2;
        boolean z;
        rc9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(rc9Var);
        recyclerView.h(rc9Var);
        rc9Var.q(false);
        ipa ipaVar = (ipa) recyclerView.g0;
        ipaVar.getClass();
        int i4 = n59Var.b;
        int i5 = n59Var.c;
        View view = rc9Var.a;
        if (n59Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = n59Var2.b;
            i = n59Var2.c;
            i2 = i6;
        }
        if (!rc9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = ipaVar.r(rc9Var, n59Var, i4, i5, i2, i);
        } else {
            int i7 = rc9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            rc9Var.i = (rc9Var.h - i8) + (i8 * 1000);
            ipaVar.s(rc9Var, n59Var);
            z = true;
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override
    public final void B() {
        hba hbaVar = (hba) this.b;
        HashMap hashMap = hbaVar.n;
        hbaVar.getNotificationCenter().k(ws7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    public void B0() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (!view2.isInEditMode() && !view2.onCheckIsTextEditor()) {
                view = view2.getRootView().findFocus();
            } else {
                view2.requestFocus();
                view = view2;
            }
            if (view == null) {
                view = view2.getRootView().findViewById(16908290);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new fe(view, (byte) 6));
            }
        }
    }

    @Override
    public final void C(View view, boolean z) {
        if (z == ((pe8) this.b).b0 && (view instanceof id8)) {
            id8 id8Var = (id8) view;
            id8Var.y.C(id8Var);
        }
    }

    public final void C0(rc9 rc9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        cc9 cc9Var = recyclerView.y;
        View view = rc9Var.a;
        xh2 xh2Var = recyclerView.b;
        f17 f17Var = cc9Var.a;
        fx6 fx6Var = (fx6) f17Var.b;
        int indexOfChild = ((RecyclerView) fx6Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((hh2) f17Var.c).H(indexOfChild)) {
                f17Var.y0(view);
            }
            fx6Var.w2(indexOfChild);
        }
        xh2Var.h(view);
    }

    @Override
    public final void D(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.s0 = f;
        bbbVar.j = true;
        ur8Var.y(true);
    }

    @Override
    public final int D0() {
        cc9 cc9Var = (cc9) this.b;
        return cc9Var.m - cc9Var.D();
    }

    @Override
    public final m8f D1(int i, int i2) {
        m8f D1 = ((y94) this.b).D1(i, i2);
        if (i2 != 1) {
            return D1;
        }
        return new er4(D1);
    }

    @Override
    public final void E(gk9 gk9Var, int i, int i2) {
        wl9 wl9Var;
        ate textSelectionHelper;
        tp9 tp9Var = (tp9) this.b;
        if (!tp9Var.K && i != i2 && (wl9Var = tp9Var.I) != null && (textSelectionHelper = wl9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != tp9Var) {
                tp9Var.post(new o01(this, gk9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final boolean F() {
        return true;
    }

    @Override
    public final void G(boolean z) {
        ur8 ur8Var = (ur8) this.b;
        if (ur8Var.i()) {
            ur8Var.I.getClass();
        }
        ur8Var.x(-4, z);
    }

    @Override
    public final void G0(fje fjeVar) {
        m mVar = (m) this.b;
        mVar.M0 = fjeVar;
        mVar.P0(fjeVar.info);
    }

    @Override
    public final int H(View view) {
        return cc9.w(view) - ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
        vn9 vn9Var = (vn9) this.b;
        vn9Var.n(vn9Var.W, true);
    }

    @Override
    public final float I0() {
        return c50.d(9.66f, xh0.h(((n2b) this.b).f0), 0);
    }

    @Override
    public final void J(float f, int i) {
        ArrayList arrayList;
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar != null && (arrayList = bbbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((bbb) ur8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void J0(CharSequence charSequence) {
        wl9 wl9Var = ((tp9) this.b).I;
        if (wl9Var != null && charSequence != null && charSequence.length() > 0) {
            wl9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void K(String str) {
        ((xe8) this.b).t0(str);
    }

    @Override
    public final ate L() {
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var == null) {
            return null;
        }
        return jm9Var.a.getTextSelectionHelper();
    }

    @Override
    public final boolean M(gk9 gk9Var) {
        return false;
    }

    @Override
    public final void N(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.P = f;
        ur8Var.b();
    }

    @Override
    public final void O(CharSequence charSequence) {
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var != null && charSequence != null && charSequence.length() > 0) {
            jm9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void O0() {
        ((y94) this.b).O0();
    }

    @Override
    public final void P(long j) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.r0 = j;
        bbbVar.j = true;
        ur8Var.y(true);
    }

    @Override
    public final boolean R(String str, String str2, boolean z, f4c f4cVar, anc ancVar) {
        return false;
    }

    @Override
    public final void R0(Editable editable) {
        tp9 tp9Var = (tp9) this.b;
        hm0 hm0Var = tp9Var.a;
        if (hm0Var != null) {
            hm0Var.s = true;
            hm0Var.r = tp9Var.r.u2;
        }
        tp9Var.w();
        wl9 wl9Var = tp9Var.I;
        if (wl9Var != null && tp9Var.a != null) {
            wl9Var.a();
        }
    }

    @Override
    public final zse S() {
        return (bk9) this.b;
    }

    @Override
    public final void S1(a3a a3aVar) {
        ((y94) this.b).S1(a3aVar);
    }

    @Override
    public final void U(boolean z) {
        wt9 wt9Var;
        neb nebVar = ((deb) ((ur8) this.b)).G0;
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null) {
            wt9 wt9Var2 = null;
            if (!z) {
                if (sdbVar.getSelectedEntity() instanceof wt9) {
                    nebVar.z1.x0(null, true);
                }
            } else if (!(sdbVar.getSelectedEntity() instanceof wt9)) {
                c38 c38Var = nebVar.z1.v0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < c38Var.getChildCount()) {
                        View childAt = c38Var.getChildAt(i2);
                        if (childAt instanceof wt9) {
                            wt9Var = (wt9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        wt9Var = null;
                        break;
                    }
                }
                if (wt9Var != null) {
                    sdb sdbVar2 = nebVar.z1;
                    c38 c38Var2 = sdbVar2.v0;
                    while (true) {
                        if (i >= c38Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = c38Var2.getChildAt(i);
                        if (childAt2 instanceof wt9) {
                            wt9Var2 = (wt9) childAt2;
                            break;
                        }
                        i++;
                    }
                    sdbVar2.x0(wt9Var2, true);
                }
            }
        }
    }

    @Override
    public final View U0(int i) {
        return ((cc9) this.b).q(i);
    }

    @Override
    public final TextureView V() {
        return null;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        sn8 sn8Var = (sn8) this.b;
        ut5 g = qbgVar.a.g(519);
        sn8Var.r = g;
        sn8Var.d.setPadding(g.a, g.b, g.c, g.d);
        sn8Var.c.requestLayout();
        return qbg.b;
    }

    @Override
    public final hm0 W() {
        return ((bk9) this.b).a;
    }

    @Override
    public final boolean W0(boolean z) {
        return false;
    }

    @Override
    public final boolean X() {
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var != null && jm9Var.a.e5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void Z(Location location) {
        hba hbaVar = (hba) this.b;
        mfc mfcVar = new mfc();
        ?? tLObject = new TLObject();
        mfcVar.geo = tLObject;
        tLObject.lat = pm.c0(location.getLatitude());
        mfcVar.geo._long = pm.c0(location.getLongitude());
        HashMap hashMap = hbaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            z77 z77Var = (z77) entry.getValue();
            hbaVar.q0(fba.b(mfcVar, z77.E0(z77Var.k), z77Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final int Z0(View view) {
        return cc9.x(view) + ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final long a(long j) {
        return 0L;
    }

    @Override
    public final int a0() {
        return ((cc9) this.b).C();
    }

    @Override
    public final void b(int i) {
        rl2 rl2Var = ((ur8) this.b).I;
        if (rl2Var != null) {
            ArrayList arrayList = rl2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ql2 ql2Var = (ql2) obj;
                if (ql2Var.a == i) {
                    ql2Var.b.f(true, 1.0f);
                    rl2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void b0(int i, int i2) {
        dl9 dl9Var;
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var != null && (dl9Var = jm9Var.a.U3) != null) {
            dl9Var.f(i, i2);
        }
    }

    @Override
    public final int b1() {
        return ((n2b) this.b).g0;
    }

    @Override
    public final void c0(float f, int i) {
        ArrayList arrayList;
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar != null && (arrayList = bbbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((bbb) ur8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void d(gk9 gk9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                jm9 jm9Var = ((bk9) obj).W;
                if (jm9Var != null) {
                    om9 om9Var = jm9Var.a;
                    om9Var.r4(gk9Var);
                    om9Var.s3.D(gk9Var, true);
                    return;
                }
                return;
            default:
                wl9 wl9Var = ((tp9) obj).I;
                if (wl9Var != null) {
                    om9 om9Var2 = wl9Var.a;
                    om9Var2.r4(gk9Var);
                    om9Var2.s3.D(gk9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d0(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.F = f;
        bbbVar.j = true;
        ur8Var.w(true);
    }

    @Override
    public final void e(boolean z) {
        pe8 pe8Var = (pe8) this.b;
        pe8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            pe8.f0(pe8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        pe8Var.O.j1(true);
    }

    @Override
    public final void e0() {
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var != null) {
            om9 om9Var = jm9Var.a;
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
    public final void f0(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.E = f;
        bbbVar.j = true;
        ur8Var.w(true);
    }

    @Override
    public final boolean g(long j, int i, int i2, int i3, bfb bfbVar) {
        ImageReceiver imageReceiver;
        l09 l09Var;
        l09 l09Var2;
        l09 l09Var3;
        l09 l09Var4;
        bfbVar.b = null;
        bfbVar.c = null;
        qv8 qv8Var = (qv8) this.b;
        ov8 ov8Var = qv8Var.h;
        ArrayList arrayList = qv8Var.x;
        if (qv8Var.R < 0.2f) {
            bfbVar.b = ov8Var.getImageReceiver();
            bfbVar.c = null;
            bfbVar.a = ov8Var;
            bfbVar.h = 0.0f;
            bfbVar.i = pm.q.y;
            bfbVar.g = (View) qv8Var.getParent();
            bfbVar.d = qv8Var.H;
            bfbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                l09 l09Var5 = (l09) arrayList.get(i4);
                if (l09Var5.e >= 1.0f && l09Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        l09Var3 = (l09) arrayList.get(i5);
                    } else {
                        l09Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        l09Var4 = (l09) arrayList.get(i6);
                    } else {
                        l09Var4 = null;
                    }
                    l09 d = ProfileStoriesView.d(l09Var3, l09Var4, l09Var5);
                    imageReceiver = l09Var5.b;
                    l09Var2 = d;
                    l09Var = l09Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                l09Var = null;
                l09Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        bfbVar.c = imageReceiver;
        bfbVar.b = null;
        bfbVar.a = qv8Var;
        bfbVar.h = 0.0f;
        bfbVar.i = pm.q.y;
        bfbVar.g = (View) qv8Var.getParent();
        if (l09Var != null && l09Var2 != null) {
            bfbVar.f = new si(this, new RectF(l09Var.m), l09Var, new RectF(l09Var2.m), l09Var2);
            return true;
        }
        bfbVar.f = null;
        return true;
    }

    @Override
    public final long g0() {
        return 0L;
    }

    @Override
    public final Object mo4get() {
        return new pea((lma) ((v19) this.b).mo4get());
    }

    @Override
    public final void h(h31 h31Var, r21 r21Var, ct0 ct0Var, e52 e52Var) {
        ((fj8) this.b).g(true, r21Var, ct0Var, e52Var);
    }

    @Override
    public final void h0(z77 z77Var) {
        ((web) ((xb8) this.b).u1).f(false);
    }

    @Override
    public final void i(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.u0 = f;
        bbbVar.j = true;
        ur8Var.b();
    }

    @Override
    public final void i0(float f, int i) {
        ArrayList arrayList;
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar != null && (arrayList = bbbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((bbb) ur8Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).i0.invalidate();
    }

    @Override
    public final boolean j(int i) {
        if (((pe8) this.b).P.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j0(gk9 gk9Var) {
        return false;
    }

    @Override
    public final void k() {
        bk9 bk9Var = (bk9) this.b;
        jm9 jm9Var = bk9Var.W;
        if (jm9Var != null) {
            jm9Var.a.c4(bk9Var.a);
        }
    }

    @Override
    public final boolean l() {
        tp9 tp9Var = (tp9) this.b;
        wl9 wl9Var = tp9Var.I;
        if (wl9Var != null && tp9Var.a != null) {
            return wl9Var.a.e5();
        }
        return false;
    }

    @Override
    public final void l0(h31 h31Var, r21 r21Var, s21 s21Var, lx lxVar) {
        ((fj8) this.b).g(false, r21Var, s21Var, lxVar);
    }

    @Override
    public final void m0(float f) {
        bbb bbbVar = ((ur8) this.b).d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.a0 = f;
        bbbVar.j = true;
    }

    @Override
    public final long n(long j, long j2) {
        return 0L;
    }

    @Override
    public final void n0() {
        ((ur8) this.b).p(null);
    }

    @Override
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final boolean o0(int i) {
        Object obj;
        pe8 pe8Var = (pe8) this.b;
        ur6 ur6Var = pe8Var.N;
        if (ur6Var != null) {
            obj = Integer.valueOf(((ds6) ur6Var.e.get(i)).C);
        } else {
            obj = ((hs6) pe8Var.f.get(i)).B;
        }
        return pe8Var.b.containsKey(obj);
    }

    @Override
    public final void onRenderedFirstFrame() {
        pm.h3(new jj9(this, (byte) 26));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        i2a i2aVar = (i2a) this.b;
        if (i == 4) {
            i2aVar.dismiss();
            return;
        }
        pm.r(i2aVar.e0);
        pm.i3(i2aVar.e0, 16L);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void p(z77 z77Var) {
        ((web) ((xb8) this.b).u1).f(true);
    }

    @Override
    public final c8 p0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        wx5 wx5Var = (wx5) this.b;
        int A = wx5Var.A();
        wx5Var.b(i, str, new pv6(runnable, z2, wx5Var, (byte) 24), z);
        View z3 = wx5Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override
    public final void q(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.G = f;
        bbbVar.j = true;
        ur8Var.b();
    }

    @Override
    public final long q0(long j) {
        return 1L;
    }

    @Override
    public final n79 r(long j) {
        return (n79) this.b;
    }

    @Override
    public final long r0(long j, long j2) {
        return 1L;
    }

    @Override
    public final void s(int i, int i2) {
        dl9 dl9Var;
        tp9 tp9Var = (tp9) this.b;
        wl9 wl9Var = tp9Var.I;
        if (wl9Var != null && tp9Var.a != null && (dl9Var = wl9Var.a.U3) != null) {
            dl9Var.f(i, i2);
        }
    }

    @Override
    public final void s0(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.t0 = f;
        bbbVar.j = true;
        ur8Var.y(true);
    }

    @Override
    public final void t() {
        ((wx5) this.b).k();
    }

    @Override
    public final void u(long j, boolean z) {
        ur8 ur8Var = (ur8) this.b;
        if (!z) {
            ur8Var.m(j);
            return;
        }
        bof bofVar = ur8Var.e;
        if (bofVar != null) {
            bofVar.p0(j, true);
        } else if (ur8Var.i()) {
            ur8Var.I.m(j, true);
        } else {
            bof bofVar2 = ur8Var.H;
            if (bofVar2 != null) {
                bofVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void u0(int i, long j) {
        ArrayList arrayList;
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar != null && (arrayList = bbbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((bbb) ur8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void v() {
        ur8 ur8Var = (ur8) this.b;
        ur8Var.s(null, null, true);
        neb nebVar = ((deb) ur8Var).G0;
        deb debVar = nebVar.b1;
        if (debVar != null) {
            debVar.s(null, null, true);
        }
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null) {
            sdbVar.h0();
        }
        eeb eebVar = nebVar.g1;
        if (eebVar != null) {
            eebVar.setHasRoundVideo(false);
        }
        bbb bbbVar = nebVar.O1;
        if (bbbVar != null) {
            File file = bbbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                bbbVar = nebVar.O1;
                bbbVar.o0 = null;
            }
            if (bbbVar.p0 != null) {
                try {
                    new File(nebVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                nebVar.O1.p0 = null;
            }
        }
    }

    @Override
    public final void v0() {
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var != null) {
            jm9Var.a.f4();
        }
    }

    @Override
    public final void w(boolean z, float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar != null) {
            bbbVar.Z = f;
            bbbVar.j = true;
            bof bofVar = ur8Var.e;
            if (bofVar != null && bofVar.U() != -9223372036854775807L) {
                ur8Var.m(f * ((float) ur8Var.e.U()));
            }
        }
    }

    @Override
    public final void w0(long j) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.D = j;
        bbbVar.j = true;
        ur8Var.w(true);
    }

    @Override
    public final void x(boolean z) {
        n2b n2bVar = (n2b) this.b;
        zn0 zn0Var = n2bVar.c0;
        if (zn0Var != null) {
            zn0Var.a(z, true);
        }
        d65 d65Var = n2bVar.s;
        if (d65Var != null) {
            d65Var.invalidate();
        }
    }

    public final void x0() {
        af9 af9Var = ((cf9) this.b).d;
        if (af9Var != null) {
            ze9 ze9Var = af9Var.s;
            if (ze9Var != null) {
                af9Var.cancelRunnable(ze9Var);
                af9Var.s = null;
            }
            ze9 ze9Var2 = new ze9(af9Var, (byte) 2);
            af9Var.s = ze9Var2;
            af9Var.postRunnable(ze9Var2, 1L);
        }
    }

    @Override
    public final long y(long j, long j2) {
        return 0L;
    }

    public final android.view.ViewGroup y0(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g88.y0(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void z(long j, int i, hb8 hb8Var) {
        int i2 = ProfileStoriesView.w0;
        ((qv8) this.b).f(true, false);
        hb8Var.run();
    }

    public void z0() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final void onRenderedFirstFrame(cl clVar) {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void T0(gk9 gk9Var) {
    }

    @Override
    public final void Y(led ledVar) {
    }

    @Override
    public final void c(boolean z) {
    }

    @Override
    public final void onSeekFinished(cl clVar) {
    }

    @Override
    public final void onSeekStarted(cl clVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final long m(long j, long j2) {
        return j2;
    }

    @Override
    public final void onError(bof bofVar, Exception exc) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
