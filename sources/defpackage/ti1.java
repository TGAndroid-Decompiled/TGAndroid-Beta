package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public class ti1 extends e implements ss7 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public rwb H;
    public ibd I;
    public ibd J;
    public ibd K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public a79 O;
    public t7 P;
    public rb9 Q;
    public hi1 R;
    public FrameLayout S;
    public k61 T;
    public di1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public osd c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public boolean e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public e p0;
    public ei1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public wue u0;
    public final SparseIntArray v0;
    public long w;
    public final c77 w0;
    public long x;
    public final c77 x0;
    public rwb y;
    public final c77 y0;
    public final c77 z0;

    public ti1(long j) {
        super(null);
        boolean o = ave.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(ave.u0(ave.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(2131232106).mutate();
        this.B0 = a.b.getDrawable(2131232192).mutate();
        this.a = j;
        iqb O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            this.b = O0.level;
        }
        gg7.w1(this.currentAccount).I0().j(j, new x0(this, O0, (byte) 16));
        this.resourceProvider = new si1(this);
        this.w0 = new c77(0, false, false, this.resourceProvider);
        this.x0 = new c77(0, false, true, this.resourceProvider);
        this.y0 = new c77(0, true, false, this.resourceProvider);
        this.z0 = new c77(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof ii1) {
            ((ii1) view).updateColors();
        } else if (view instanceof rre) {
            ((rre) view).updateColors();
        } else if (view instanceof li1) {
            ((li1) view).updateColors();
        } else if (view instanceof ri1) {
            ((ri1) view).updateColors();
        }
    }

    public final void F0() {
        int themedColor;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        int i = -1;
        if (this.d && this.s != -1) {
            themedColor = -1;
        } else {
            themedColor = getThemedColor(ave.u8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(ave.p8);
        }
        aVar2.L(i, false);
    }

    public void H0() {
        F0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(ave.m8));
        }
        rb9 rb9Var = this.Q;
        if (rb9Var != null && this.d) {
            rb9Var.setBackgroundColor(getThemedColor(ave.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(ave.U6));
        }
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti1.I0():void");
    }

    public void J0() {
        rb9 rb9Var = new rb9(getParentActivity(), this.resourceProvider);
        this.Q = rb9Var;
        rb9Var.setSections(false);
    }

    public final View K0(int i) {
        for (int i2 = 0; i2 < this.Q.getChildCount(); i2++) {
            View childAt = this.Q.getChildAt(i2);
            this.Q.getClass();
            if (RecyclerView.U(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int L0() {
        return getMessagesController().r4.y2.f();
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 0;
    }

    public final TLRPC.Document O0(rzc rzcVar) {
        if (rzcVar != null && rzcVar.thumb_document_id == 0) {
            dpd b0 = getMediaDataController().b0(rzcVar);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0);
            }
        }
        return null;
    }

    public final long P0(rzc rzcVar) {
        if (rzcVar == null) {
            return 0L;
        }
        long j = rzcVar.thumb_document_id;
        if (j == 0) {
            dpd b0 = getMediaDataController().b0(rzcVar);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0).id;
            }
        }
        return j;
    }

    public int Q0() {
        return 2131752343;
    }

    public int R0() {
        return getMessagesController().r4.p2.f();
    }

    public int S0() {
        return 2131752344;
    }

    public int T0() {
        return 0;
    }

    public int U0() {
        return 3;
    }

    public int V0() {
        return getMessagesController().r4.o2.f();
    }

    public int W0() {
        return 2131752249;
    }

    public int X0() {
        return 0;
    }

    public int Y0() {
        return 0;
    }

    public int Z0() {
        return 2131752187;
    }

    public int a1() {
        return getMessagesController().r4.x2.f();
    }

    public int b1() {
        return 2131752188;
    }

    public final boolean c1() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && nth.a(this.y, this.H) && gf2.t(this.I, this.J)) {
            return false;
        }
        return true;
    }

    @Override
    public View createView(Context context) {
        t7 c;
        float f;
        gg7 messagesController = getMessagesController();
        long j = -this.a;
        iqb O0 = messagesController.O0(Long.valueOf(j));
        if (O0 != null) {
            int F = gd2.F(O0);
            this.f = F;
            this.e = F;
            long G = gd2.G(O0);
            this.n = G;
            this.h = G;
            int I = gd2.I(O0);
            this.s = I;
            this.r = I;
            long J = gd2.J(O0);
            this.x = J;
            this.w = J;
            rwb rwbVar = O0.emoji_status;
            this.H = rwbVar;
            this.y = rwbVar;
        }
        lqb P0 = getMessagesController().P0(j);
        if (P0 != null) {
            ibd ibdVar = P0.wallpaper;
            this.J = ibdVar;
            this.I = ibdVar;
            String h = gf2.h(ibdVar);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.setBackButtonImage(2131231249);
            this.simpleActionBar.setTitle(rf6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setTitle(rf6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        a79 a79Var = new a79(2131624252, pm.M(28.0f), pm.M(28.0f), true, null);
        this.O = a79Var;
        a79Var.h = true;
        if (!this.N) {
            a79Var.L(0);
            this.O.I(0);
        } else {
            a79Var.I(35);
            this.O.L(36);
        }
        this.O.d0 = true;
        int u0 = ave.u0(ave.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        poa poaVar2 = this.simpleActionBar;
        if (poaVar2 != null) {
            voa E = poaVar2.E();
            a79 a79Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, a79Var2, pm.M(48.0f), null);
        } else {
            c = this.actionBar.y().c(1, this.O);
        }
        this.P = c;
        FrameLayout frameLayout = new FrameLayout(context);
        r1();
        J0();
        if (!this.d) {
            setHasOwnBackground(true);
            this.Q.setSectionsDrawBackground(true);
        } else {
            this.Q.setBackgroundColor(getThemedColor(ave.U6));
        }
        rb9 rb9Var = this.Q;
        hi1 hi1Var = new hi1(this);
        this.R = hi1Var;
        rb9Var.setAdapter(hi1Var);
        new va5(3);
        this.Q.setLayoutManager(new l86());
        rb9 rb9Var2 = this.Q;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(rb9Var2, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.Q.setOnItemClickListener(new k0(this, P0, (byte) 5));
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.Q.setItemAnimator(ad3Var);
        k61 k61Var = new k61(this.resourceProvider, context, true);
        k61Var.setRoundRadius(24);
        this.T = k61Var;
        k61Var.i(rf6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new d81(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            bwe.h(ave.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, g2i.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, g2i.e(-1, 68, 80));
        setBulletinDelegate(new pz(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.v3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((osd) objArr[0]);
            }
        } else if (i == ws7.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().I0().j(j, new xh1(this, (byte) 1));
            }
        } else if (i == ws7.A1 && j == ((Long) objArr[0]).longValue()) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var != null && fo5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e1(defpackage.lqb r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti1.e1(lqb, android.view.View, int):void");
    }

    public final void f1(defpackage.vh1 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti1.f1(vh1):void");
    }

    public final void g1() {
        wue wueVar = this.resourceProvider;
        if (wueVar instanceof si1) {
            ti1 ti1Var = ((si1) wueVar).a;
            ti1Var.N = !ti1Var.N;
            ti1Var.s1();
            ti1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        ave.wm++;
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.Q;
        }
        return null;
    }

    public final int h1() {
        wf7 g;
        wf7 wf7Var = null;
        int i = 0;
        if (this.e != this.f) {
            a01 a01Var = getMessagesController().K3;
            if (a01Var == null) {
                g = null;
            } else {
                g = a01Var.g(this.f);
            }
            if (g != null) {
                i = Math.max(0, g.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.n2.f());
        }
        if (this.r != this.s) {
            a01 a01Var2 = getMessagesController().L3;
            if (a01Var2 != null) {
                wf7Var = a01Var2.g(this.s);
            }
            if (wf7Var != null) {
                i = Math.max(i, wf7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!nth.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        if (!gf2.t(this.I, this.J)) {
            return Math.max(i, a1());
        }
        return i;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (c1() && this.b >= h1()) {
            return false;
        }
        return true;
    }

    public final void j1(boolean z, boolean z2) {
        int i;
        if (this.t0 != z) {
            this.t0 = z;
            int i2 = 0;
            if (z2) {
                a79 a79Var = this.O;
                if (z) {
                    i2 = a79Var.e[0];
                }
                a79Var.L(i2);
                a79 a79Var2 = this.O;
                if (a79Var2 != null) {
                    a79Var2.start();
                    return;
                }
                return;
            }
            if (z) {
                i = this.O.e[0] - 1;
            } else {
                i = 0;
            }
            this.O.J(i, false, true);
            this.O.L(i);
            t7 t7Var = this.P;
            if (t7Var != null) {
                t7Var.invalidate();
            }
        }
    }

    public final void k1() {
        if (getVisibleDialog() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = rf6.M0(2131752359, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131752358, null);
        alertDialog$Builder.g(rf6.M0(2131751292, null), new te(this) {
            public final ti1 b;

            {
                this.b = this;
            }

            @Override
            public final void q(bf bfVar2, int i) {
                byte b = r2;
                ti1 ti1Var = this.b;
                switch (b) {
                    case 0:
                        ti1Var.finishFragment();
                        return;
                    default:
                        ti1Var.I0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(rf6.M0(2131754169, null), new te(this) {
            public final ti1 b;

            {
                this.b = this;
            }

            @Override
            public final void q(bf bfVar2, int i) {
                byte b = r2;
                ti1 ti1Var = this.b;
                switch (b) {
                    case 0:
                        ti1Var.finishFragment();
                        return;
                    default:
                        ti1Var.I0();
                        return;
                }
            }
        });
        showDialog(bfVar);
        bwe.X((TextView) bfVar.d(-2), ave.k7, getResourceProvider());
    }

    public final void l1(osd osdVar) {
        if (osdVar != null) {
            iqb O0 = getMessagesController().O0(Long.valueOf(-this.a));
            this.c = osdVar;
            int i = osdVar.level;
            this.b = i;
            if (O0 != null) {
                O0.level = i;
            }
            hi1 hi1Var = this.R;
            if (hi1Var != null) {
                hi1Var.f();
            }
            m1(true);
        }
    }

    public void m1(boolean z) {
        if (this.T != null && this.c != null) {
            int h1 = h1();
            if (this.b >= h1) {
                this.T.g(null, z);
                return;
            }
            if (this.M == null) {
                this.M = new SpannableStringBuilder("l");
                fn2 fn2Var = new fn2(2131231990, 0);
                fn2Var.n = 1;
                this.M.setSpan(fn2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) rf6.G(h1, "BoostLevelRequired", new Object[0]));
            this.T.g(spannableStringBuilder, z);
        }
    }

    public void o1(boolean z) {
        int themedColor;
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(ave.u8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(ave.p8);
            }
            aVar2.L(i, false);
            this.actionBar.K(getThemedColor(ave.n8), false);
        }
        if (!z) {
            this.R.f();
            pm.e0(this.Q, new un0(this));
            if (this.d) {
                this.S.setBackgroundColor(getThemedColor(ave.U6));
            }
            this.T.updateColors();
            setNavigationBarColor(getNavigationBarColor());
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.b >= h1() && c1()) {
            if (z) {
                k1();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public boolean onFragmentCreate() {
        getMediaDataController().b1();
        getNotificationCenter().b(this, ws7.Y2);
        getNotificationCenter().b(this, ws7.v3);
        getNotificationCenter().b(this, ws7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.Y2);
        getNotificationCenter().n(this, ws7.v3);
        getNotificationCenter().n(this, ws7.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.S != null) {
            int M = pm.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.S.setLayoutParams(layoutParams);
            }
            if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
                this.S.setPadding(i, 0, i3, i4);
            }
            xh0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), pm.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ut5 ut5Var = this.mSystemInsets;
        onInsets(ut5Var.a, ut5Var.b, ut5Var.c, ut5Var.d);
    }

    public final void p1(boolean z) {
        z77 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof pxe) {
            pxe pxeVar = (pxe) K0;
            hc2[] cells = pxeVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                hc2 hc2Var = cells[i];
                if (hc2Var != null && (messageObject = hc2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = ur8.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            pxeVar.setOverrideBackground(e);
        }
        if (K02 instanceof r98) {
            ((r98) K02).a(this.f, z);
        } else if (K02 instanceof li1) {
            ((li1) K02).a(this.f, z);
        }
        if (K03 instanceof ii1) {
            ii1 ii1Var = (ii1) K03;
            ii1Var.a(this.currentAccount, this.f, true);
            ii1Var.c(this.n, false, z);
        }
        if (K04 instanceof ri1) {
            ri1 ri1Var = (ri1) K04;
            String h = gf2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            ri1Var.a(h, z);
            ri1Var.setGalleryWallpaper(this.K);
        }
    }

    public final void q1() {
        rzc rzcVar;
        rzc rzcVar2;
        View K0 = K0(this.d0);
        View K02 = K0(this.f0);
        View K03 = K0(this.g0);
        View K04 = K0(this.j0);
        View K05 = K0(this.l0);
        View K06 = K0(this.n0);
        if (K0 instanceof ni1) {
            rwb rwbVar = this.H;
            if (rwbVar instanceof twb) {
                ni1 ni1Var = (ni1) K0;
                mi1 mi1Var = ni1Var.b;
                wf7 a = wf7.a(rwbVar);
                mi1Var.c(a, true);
                ni1Var.a.c(a, true);
                mi1Var.d(((twb) this.H).pattern_document_id, true, true);
            } else {
                ni1 ni1Var2 = (ni1) K0;
                mi1 mi1Var2 = ni1Var2.b;
                int i = this.s;
                mi1Var2.b(i, true);
                ni1Var2.a.b(ni1Var2.h.currentAccount, i, true);
                mi1Var2.d(this.x, false, true);
            }
            ni1 ni1Var3 = (ni1) K0;
            mi1 mi1Var3 = ni1Var3.b;
            mi1Var3.e(nth.f(this.H), false, true);
            mi1Var3.a(this.f);
            ni1Var3.updateColors();
        }
        if (K02 instanceof r98) {
            ((r98) K02).a(this.s, true);
        } else if (K02 instanceof li1) {
            ((li1) K02).a(this.f, true);
        }
        if (K03 instanceof ii1) {
            ii1 ii1Var = (ii1) K03;
            ii1Var.a(this.currentAccount, this.s, false);
            ii1Var.c(this.x, false, true);
        }
        if (K04 instanceof ii1) {
            rwb rwbVar2 = this.H;
            if (rwbVar2 instanceof twb) {
                ((ii1) K04).b(wf7.a(rwbVar2));
            } else {
                ((ii1) K04).a(this.currentAccount, this.s, false);
            }
            ((ii1) K04).c(nth.f(this.H), nth.A(this.H), true);
        }
        boolean z = K05 instanceof ii1;
        long j = this.a;
        if (z) {
            ii1 ii1Var2 = (ii1) K05;
            ii1Var2.a(this.currentAccount, this.s, false);
            lqb P0 = getMessagesController().P0(-j);
            if (P0 != null && (rzcVar2 = P0.emojiset) != null) {
                ii1Var2.c(P0(rzcVar2), false, false);
            } else {
                ii1Var2.c(0L, false, false);
            }
        }
        if (K06 instanceof ii1) {
            lqb P02 = getMessagesController().P0(-j);
            if (P02 != null && (rzcVar = P02.stickerset) != null) {
                ((ii1) K06).d(O0(rzcVar));
            } else {
                ((ii1) K06).c(0L, false, false);
            }
        }
        r1();
    }

    public void r1() {
        hi1 hi1Var;
        hi1 hi1Var2;
        boolean z = false;
        this.W = 0;
        this.X = true;
        this.Y = 2;
        this.Z = 3;
        this.a0 = 4;
        this.b0 = 5;
        this.c0 = 6;
        this.d0 = 7;
        this.f0 = 8;
        this.V = 10;
        this.g0 = 9;
        if (this.x == 0 && this.s < 0 && !(this.H instanceof twb)) {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (hi1Var2 = this.R) != null) {
                hi1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 >= 0) {
                z = true;
            }
            this.V = 11;
            this.i0 = 10;
            if (!z && (hi1Var = this.R) != null) {
                hi1Var.i(10);
                this.R.g(this.g0);
            }
        }
        int i2 = this.V;
        this.h0 = i2;
        this.j0 = i2 + 1;
        this.V = i2 + 3;
        this.k0 = i2 + 2;
    }

    public final void s1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti1.s1():void");
    }

    @Override
    public final void setResourceProvider(wue wueVar) {
        this.u0 = wueVar;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}
