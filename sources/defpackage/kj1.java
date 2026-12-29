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
public class kj1 extends e implements ax7 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public TLRPC.EmojiStatus H;
    public m4d I;
    public m4d J;
    public m4d K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public ic9 O;
    public r7 P;
    public ch9 Q;
    public xi1 R;
    public FrameLayout S;
    public w61 T;
    public ti1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public ujd c;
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
    public ui1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public ule u0;
    public final SparseIntArray v0;
    public long w;
    public final db7 w0;
    public long x;
    public final db7 x0;
    public TLRPC.EmojiStatus y;
    public final db7 y0;
    public final db7 z0;

    public kj1(long j) {
        super(null);
        boolean o = yle.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(yle.u0(yle.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(2131232106).mutate();
        this.B0 = a.b.getDrawable(2131232192).mutate();
        this.a = j;
        bxb O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            this.b = O0.level;
        }
        mk7.w1(this.currentAccount).I0().a(j, new x0(this, O0, (byte) 16));
        this.resourceProvider = new jj1(this);
        this.w0 = new db7(0, false, false, this.resourceProvider);
        this.x0 = new db7(0, false, true, this.resourceProvider);
        this.y0 = new db7(0, true, false, this.resourceProvider);
        this.z0 = new db7(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof yi1) {
            ((yi1) view).updateColors();
        } else if (view instanceof pie) {
            ((pie) view).updateColors();
        } else if (view instanceof bj1) {
            ((bj1) view).updateColors();
        } else if (view instanceof ij1) {
            ((ij1) view).updateColors();
        }
    }

    public final void G0() {
        int themedColor;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        int i = -1;
        if (this.d && this.s != -1) {
            themedColor = -1;
        } else {
            themedColor = getThemedColor(yle.u8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(yle.p8);
        }
        aVar2.M(i, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(yle.m8));
        }
        ch9 ch9Var = this.Q;
        if (ch9Var != null && this.d) {
            ch9Var.setBackgroundColor(getThemedColor(yle.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(yle.U6));
        }
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj1.I0():void");
    }

    public void J0() {
        ch9 ch9Var = new ch9(getParentActivity(), this.resourceProvider);
        this.Q = ch9Var;
        ch9Var.setSections(false);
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

    public final TLRPC.Document O0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0);
            }
        }
        return null;
    }

    public final long P0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return 0L;
        }
        long j = stickerSet.thumb_document_id;
        if (j == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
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
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && gj3.a(this.y, this.H) && tg2.t(this.I, this.J)) {
            return false;
        }
        return true;
    }

    @Override
    public View createView(Context context) {
        r7 c;
        float f;
        mk7 messagesController = getMessagesController();
        long j = -this.a;
        bxb O0 = messagesController.O0(Long.valueOf(j));
        if (O0 != null) {
            int F = qe2.F(O0);
            this.f = F;
            this.e = F;
            long G = qe2.G(O0);
            this.n = G;
            this.h = G;
            int I = qe2.I(O0);
            this.s = I;
            this.r = I;
            long J = qe2.J(O0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = O0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        dxb P0 = getMessagesController().P0(j);
        if (P0 != null) {
            m4d m4dVar = P0.wallpaper;
            this.J = m4dVar;
            this.I = m4dVar;
            String h = tg2.h(m4dVar);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        s8 s8Var = new s8(this, (byte) 22);
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.setBackButtonImage(2131231249);
            this.simpleActionBar.setTitle(fj6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(s8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setTitle(fj6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(s8Var);
        }
        ic9 ic9Var = new ic9(2131624252, nm.M(28.0f), nm.M(28.0f), true, null);
        this.O = ic9Var;
        ic9Var.h = true;
        if (!this.N) {
            ic9Var.L(0);
            this.O.I(0);
        } else {
            ic9Var.I(35);
            this.O.L(36);
        }
        this.O.d0 = true;
        int u0 = yle.u0(yle.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        gva gvaVar2 = this.simpleActionBar;
        if (gvaVar2 != null) {
            mva E = gvaVar2.E();
            ic9 ic9Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, ic9Var2, nm.M(48.0f), null);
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
            this.Q.setBackgroundColor(getThemedColor(yle.U6));
        }
        ch9 ch9Var = this.Q;
        xi1 xi1Var = new xi1(this);
        this.R = xi1Var;
        ch9Var.setAdapter(xi1Var);
        new pd5(3);
        this.Q.setLayoutManager(new xb6());
        ch9 ch9Var2 = this.Q;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(ch9Var2, euh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.Q.setOnItemClickListener(new k0(this, P0, (byte) 5));
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.Q.setItemAnimator(re3Var);
        w61 w61Var = new w61(this.resourceProvider, context, true);
        w61Var.setRoundRadius(24);
        this.T = w61Var;
        w61Var.i(fj6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new p81(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            ane.h(yle.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, euh.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, euh.e(-1, 68, 80));
        setBulletinDelegate(new tz(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.v3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((ujd) objArr[0]);
            }
        } else if (i == ex7.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().I0().a(j, new ni1(this, (byte) 1));
            }
        } else if (i == ex7.A1 && j == ((Long) objArr[0]).longValue()) {
            lr5 lr5Var = this.parentLayout;
            if (lr5Var != null && lr5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e1(defpackage.dxb r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj1.e1(dxb, android.view.View, int):void");
    }

    public final void f1(defpackage.ki1 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj1.f1(ki1):void");
    }

    public final void g1() {
        ule uleVar = this.resourceProvider;
        if (uleVar instanceof jj1) {
            kj1 kj1Var = ((jj1) uleVar).a;
            kj1Var.N = !kj1Var.N;
            kj1Var.s1();
            kj1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        yle.wm++;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.Q;
        }
        return null;
    }

    public final int h1() {
        ck7 g;
        ck7 ck7Var = null;
        int i = 0;
        if (this.e != this.f) {
            l01 l01Var = getMessagesController().K3;
            if (l01Var == null) {
                g = null;
            } else {
                g = l01Var.g(this.f);
            }
            if (g != null) {
                i = Math.max(0, g.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.n2.f());
        }
        if (this.r != this.s) {
            l01 l01Var2 = getMessagesController().L3;
            if (l01Var2 != null) {
                ck7Var = l01Var2.g(this.s);
            }
            if (ck7Var != null) {
                i = Math.max(i, ck7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!gj3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        if (!tg2.t(this.I, this.J)) {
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
                ic9 ic9Var = this.O;
                if (z) {
                    i2 = ic9Var.e[0];
                }
                ic9Var.L(i2);
                ic9 ic9Var2 = this.O;
                if (ic9Var2 != null) {
                    ic9Var2.start();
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
            r7 r7Var = this.P;
            if (r7Var != null) {
                r7Var.invalidate();
            }
        }
    }

    public final void k1() {
        if (getVisibleDialog() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = fj6.M0(2131752359, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131752358, null);
        alertDialog$Builder.g(fj6.M0(2131751292, null), new re(this) {
            public final kj1 b;

            {
                this.b = this;
            }

            @Override
            public final void u(ze zeVar2, int i) {
                byte b = r2;
                kj1 kj1Var = this.b;
                switch (b) {
                    case 0:
                        kj1Var.finishFragment();
                        return;
                    default:
                        kj1Var.I0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(fj6.M0(2131754169, null), new re(this) {
            public final kj1 b;

            {
                this.b = this;
            }

            @Override
            public final void u(ze zeVar2, int i) {
                byte b = r2;
                kj1 kj1Var = this.b;
                switch (b) {
                    case 0:
                        kj1Var.finishFragment();
                        return;
                    default:
                        kj1Var.I0();
                        return;
                }
            }
        });
        showDialog(zeVar);
        ane.X((TextView) zeVar.d(-2), yle.k7, getResourceProvider());
    }

    public final void l1(ujd ujdVar) {
        if (ujdVar != null) {
            bxb O0 = getMessagesController().O0(Long.valueOf(-this.a));
            this.c = ujdVar;
            int i = ujdVar.level;
            this.b = i;
            if (O0 != null) {
                O0.level = i;
            }
            xi1 xi1Var = this.R;
            if (xi1Var != null) {
                xi1Var.f();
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
                to2 to2Var = new to2(2131231990, 0);
                to2Var.n = 1;
                this.M.setSpan(to2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) fj6.G(h1, "BoostLevelRequired", new Object[0]));
            this.T.g(spannableStringBuilder, z);
        }
    }

    public void o1(boolean z) {
        int themedColor;
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(yle.u8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(yle.p8);
            }
            aVar2.M(i, false);
            this.actionBar.L(getThemedColor(yle.n8), false);
        }
        if (!z) {
            this.R.f();
            nm.e0(this.Q, new ao0(this));
            if (this.d) {
                this.S.setBackgroundColor(getThemedColor(yle.U6));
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
        getNotificationCenter().b(this, ex7.Y2);
        getNotificationCenter().b(this, ex7.v3);
        getNotificationCenter().b(this, ex7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.Y2);
        getNotificationCenter().n(this, ex7.v3);
        getNotificationCenter().n(this, ex7.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.S != null) {
            int M = nm.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.S.setLayoutParams(layoutParams);
            }
            if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
                this.S.setPadding(i, 0, i3, i4);
            }
            di0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), nm.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ex5 ex5Var = this.mSystemInsets;
        onInsets(ex5Var.a, ex5Var.b, ex5Var.c, ex5Var.d);
    }

    public final void p1(boolean z) {
        dc7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof toe) {
            toe toeVar = (toe) K0;
            pd2[] cells = toeVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                pd2 pd2Var = cells[i];
                if (pd2Var != null && (messageObject = pd2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = tw8.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            toeVar.setOverrideBackground(e);
        }
        if (K02 instanceof ie8) {
            ((ie8) K02).a(this.f, z);
        } else if (K02 instanceof bj1) {
            ((bj1) K02).a(this.f, z);
        }
        if (K03 instanceof yi1) {
            yi1 yi1Var = (yi1) K03;
            yi1Var.a(this.currentAccount, this.f, true);
            yi1Var.c(this.n, false, z);
        }
        if (K04 instanceof ij1) {
            ij1 ij1Var = (ij1) K04;
            String h = tg2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            ij1Var.a(h, z);
            ij1Var.setGalleryWallpaper(this.K);
        }
    }

    public final void q1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View K0 = K0(this.d0);
        View K02 = K0(this.f0);
        View K03 = K0(this.g0);
        View K04 = K0(this.j0);
        View K05 = K0(this.l0);
        View K06 = K0(this.n0);
        if (K0 instanceof dj1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                dj1 dj1Var = (dj1) K0;
                cj1 cj1Var = dj1Var.b;
                ck7 a = ck7.a(emojiStatus);
                cj1Var.c(a, true);
                dj1Var.a.c(a, true);
                cj1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                dj1 dj1Var2 = (dj1) K0;
                cj1 cj1Var2 = dj1Var2.b;
                int i = this.s;
                cj1Var2.b(i, true);
                dj1Var2.a.b(dj1Var2.h.currentAccount, i, true);
                cj1Var2.d(this.x, false, true);
            }
            dj1 dj1Var3 = (dj1) K0;
            cj1 cj1Var3 = dj1Var3.b;
            cj1Var3.e(gj3.f(this.H), false, true);
            cj1Var3.a(this.f);
            dj1Var3.updateColors();
        }
        if (K02 instanceof ie8) {
            ((ie8) K02).a(this.s, true);
        } else if (K02 instanceof bj1) {
            ((bj1) K02).a(this.f, true);
        }
        if (K03 instanceof yi1) {
            yi1 yi1Var = (yi1) K03;
            yi1Var.a(this.currentAccount, this.s, false);
            yi1Var.c(this.x, false, true);
        }
        if (K04 instanceof yi1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((yi1) K04).b(ck7.a(emojiStatus2));
            } else {
                ((yi1) K04).a(this.currentAccount, this.s, false);
            }
            ((yi1) K04).c(gj3.f(this.H), gj3.A(this.H), true);
        }
        boolean z = K05 instanceof yi1;
        long j = this.a;
        if (z) {
            yi1 yi1Var2 = (yi1) K05;
            yi1Var2.a(this.currentAccount, this.s, false);
            dxb P0 = getMessagesController().P0(-j);
            if (P0 != null && (stickerSet2 = P0.emojiset) != null) {
                yi1Var2.c(P0(stickerSet2), false, false);
            } else {
                yi1Var2.c(0L, false, false);
            }
        }
        if (K06 instanceof yi1) {
            dxb P02 = getMessagesController().P0(-j);
            if (P02 != null && (stickerSet = P02.stickerset) != null) {
                ((yi1) K06).d(O0(stickerSet));
            } else {
                ((yi1) K06).c(0L, false, false);
            }
        }
        r1();
    }

    public void r1() {
        xi1 xi1Var;
        xi1 xi1Var2;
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
        if (this.x == 0 && this.s < 0 && !(this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (xi1Var2 = this.R) != null) {
                xi1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 >= 0) {
                z = true;
            }
            this.V = 11;
            this.i0 = 10;
            if (!z && (xi1Var = this.R) != null) {
                xi1Var.i(10);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj1.s1():void");
    }

    @Override
    public final void setResourceProvider(ule uleVar) {
        this.u0 = uleVar;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}
