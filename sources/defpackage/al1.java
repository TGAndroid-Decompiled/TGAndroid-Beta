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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public class al1 extends e implements f38 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public TLRPC.EmojiStatus H;
    public TLRPC.WallPaper I;
    public TLRPC.WallPaper J;
    public TLRPC.WallPaper K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public vj9 O;
    public t7 P;
    public uo9 Q;
    public nk1 R;
    public FrameLayout S;
    public f81 T;
    public jk1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public TL_stories.TL_premium_boostsStatus c;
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
    public kk1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public h8c u0;
    public final SparseIntArray v0;
    public long w;
    public final fh7 w0;
    public long x;
    public final fh7 x0;
    public TLRPC.EmojiStatus y;
    public final fh7 y0;
    public final fh7 z0;

    public al1(long j) {
        super(null);
        boolean o = l8c.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(l8c.u0(l8c.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(2131232106).mutate();
        this.B0 = a.b.getDrawable(2131232192).mutate();
        this.a = j;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
        if (N0 != null) {
            this.b = N0.level;
        }
        pq7.v1(this.currentAccount).H0().a(j, new x0(this, N0, (byte) 16));
        this.resourceProvider = new zk1(this);
        this.w0 = new fh7(0, false, false, this.resourceProvider);
        this.x0 = new fh7(0, false, true, this.resourceProvider);
        this.y0 = new fh7(0, true, false, this.resourceProvider);
        this.z0 = new fh7(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof ok1) {
            ((ok1) view).updateColors();
        } else if (view instanceof c5c) {
            ((c5c) view).updateColors();
        } else if (view instanceof rk1) {
            ((rk1) view).updateColors();
        } else if (view instanceof yk1) {
            ((yk1) view).updateColors();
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
            themedColor = getThemedColor(l8c.u8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(l8c.p8);
        }
        aVar2.L(i, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(l8c.m8));
        }
        uo9 uo9Var = this.Q;
        if (uo9Var != null && this.d) {
            uo9Var.setBackgroundColor(getThemedColor(l8c.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(l8c.U6));
        }
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al1.I0():void");
    }

    public void J0() {
        uo9 uo9Var = new uo9(getParentActivity(), this.resourceProvider);
        this.Q = uo9Var;
        uo9Var.setSections(false);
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
        return getMessagesController().r4.v2.f();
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
        return getMessagesController().r4.m2.f();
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
        return getMessagesController().r4.l2.f();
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
        return getMessagesController().r4.u2.f();
    }

    public int b1() {
        return 2131752188;
    }

    public final boolean c1() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && km3.a(this.y, this.H) && oj2.t(this.I, this.J)) {
            return false;
        }
        return true;
    }

    @Override
    public View createView(Context context) {
        t7 c;
        float f;
        pq7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        if (N0 != null) {
            int F = hh2.F(N0);
            this.f = F;
            this.e = F;
            long G = hh2.G(N0);
            this.n = G;
            this.h = G;
            int I = hh2.I(N0);
            this.s = I;
            this.r = I;
            long J = hh2.J(N0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = N0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull O0 = getMessagesController().O0(j);
        if (O0 != null) {
            TLRPC.WallPaper wallPaper = O0.wallpaper;
            this.J = wallPaper;
            this.I = wallPaper;
            String h = oj2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.setBackButtonImage(2131231249);
            this.simpleActionBar.setTitle(xo6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setTitle(xo6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        vj9 vj9Var = new vj9(2131624252, cn.M(28.0f), cn.M(28.0f), true, null);
        this.O = vj9Var;
        vj9Var.h = true;
        if (!this.N) {
            vj9Var.L(0);
            this.O.I(0);
        } else {
            vj9Var.I(35);
            this.O.L(36);
        }
        this.O.d0 = true;
        int u0 = l8c.u0(l8c.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        v4b v4bVar2 = this.simpleActionBar;
        if (v4bVar2 != null) {
            b5b E = v4bVar2.E();
            vj9 vj9Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, vj9Var2, cn.M(48.0f), null);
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
            this.Q.setBackgroundColor(getThemedColor(l8c.U6));
        }
        uo9 uo9Var = this.Q;
        nk1 nk1Var = new nk1(this);
        this.R = nk1Var;
        uo9Var.setAdapter(nk1Var);
        new ai5(3);
        this.Q.setLayoutManager(new di6());
        uo9 uo9Var2 = this.Q;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(uo9Var2, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.Q.setOnItemClickListener(new k0(this, O0, (byte) 5));
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.Q.setItemAnimator(th3Var);
        f81 f81Var = new f81(this.resourceProvider, context, true);
        f81Var.setRoundRadius(24);
        this.T = f81Var;
        f81Var.i(xo6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new z91(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            n9c.h(l8c.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, mgf.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, mgf.e(-1, 68, 80));
        setBulletinDelegate(new k00(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.v3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == j38.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().H0().a(j, new ek1(this, (byte) 2));
            }
        } else if (i == j38.A1 && j == ((Long) objArr[0]).longValue()) {
            hx5 hx5Var = this.parentLayout;
            if (hx5Var != null && hx5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e1(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al1.e1(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void f1(defpackage.ak1 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al1.f1(ak1):void");
    }

    public final void g1() {
        h8c h8cVar = this.resourceProvider;
        if (h8cVar instanceof zk1) {
            al1 al1Var = ((zk1) h8cVar).a;
            al1Var.N = !al1Var.N;
            al1Var.s1();
            al1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        l8c.wm++;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.Q;
        }
        return null;
    }

    public final int h1() {
        fq7 d;
        fq7 fq7Var = null;
        int i = 0;
        if (this.e != this.f) {
            gq7 gq7Var = getMessagesController().K3;
            if (gq7Var == null) {
                d = null;
            } else {
                d = gq7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.k2.f());
        }
        if (this.r != this.s) {
            gq7 gq7Var2 = getMessagesController().L3;
            if (gq7Var2 != null) {
                fq7Var = gq7Var2.d(this.s);
            }
            if (fq7Var != null) {
                i = Math.max(i, fq7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!km3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        if (!oj2.t(this.I, this.J)) {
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
                vj9 vj9Var = this.O;
                if (z) {
                    i2 = vj9Var.e[0];
                }
                vj9Var.L(i2);
                vj9 vj9Var2 = this.O;
                if (vj9Var2 != null) {
                    vj9Var2.start();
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
        String M0 = xo6.M0(2131752359, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131752358, null);
        alertDialog$Builder.g(xo6.M0(2131751292, null), new we(this) {
            public final al1 b;

            {
                this.b = this;
            }

            @Override
            public final void y(ef efVar2, int i) {
                byte b = r2;
                al1 al1Var = this.b;
                switch (b) {
                    case 0:
                        al1Var.finishFragment();
                        return;
                    default:
                        al1Var.I0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(xo6.M0(2131754169, null), new we(this) {
            public final al1 b;

            {
                this.b = this;
            }

            @Override
            public final void y(ef efVar2, int i) {
                byte b = r2;
                al1 al1Var = this.b;
                switch (b) {
                    case 0:
                        al1Var.finishFragment();
                        return;
                    default:
                        al1Var.I0();
                        return;
                }
            }
        });
        showDialog(efVar);
        n9c.X((TextView) efVar.d(-2), l8c.k7, getResourceProvider());
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (N0 != null) {
                N0.level = i;
            }
            nk1 nk1Var = this.R;
            if (nk1Var != null) {
                nk1Var.f();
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
                pr2 pr2Var = new pr2(2131231990, 0);
                pr2Var.n = 1;
                this.M.setSpan(pr2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) xo6.G(h1, "BoostLevelRequired", new Object[0]));
            this.T.g(spannableStringBuilder, z);
        }
    }

    public void o1(boolean z) {
        int themedColor;
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(l8c.u8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(l8c.p8);
            }
            aVar2.L(i, false);
            this.actionBar.K(getThemedColor(l8c.n8), false);
        }
        if (!z) {
            this.R.f();
            cn.e0(this.Q, new ap0(this));
            if (this.d) {
                this.S.setBackgroundColor(getThemedColor(l8c.U6));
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
        getNotificationCenter().b(this, j38.Y2);
        getNotificationCenter().b(this, j38.v3);
        getNotificationCenter().b(this, j38.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.Y2);
        getNotificationCenter().n(this, j38.v3);
        getNotificationCenter().n(this, j38.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.S != null) {
            int M = cn.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.S.setLayoutParams(layoutParams);
            }
            if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
                this.S.setPadding(i, 0, i3, i4);
            }
            zi0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), cn.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        b36 b36Var = this.mSystemInsets;
        onInsets(b36Var.a, b36Var.b, b36Var.c, b36Var.d);
    }

    public final void p1(boolean z) {
        fi7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof mbc) {
            mbc mbcVar = (mbc) K0;
            eg2[] cells = mbcVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                eg2 eg2Var = cells[i];
                if (eg2Var != null && (messageObject = eg2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = s39.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            mbcVar.setOverrideBackground(e);
        }
        if (K02 instanceof zk8) {
            ((zk8) K02).a(this.f, z);
        } else if (K02 instanceof rk1) {
            ((rk1) K02).a(this.f, z);
        }
        if (K03 instanceof ok1) {
            ok1 ok1Var = (ok1) K03;
            ok1Var.a(this.currentAccount, this.f, true);
            ok1Var.c(this.n, false, z);
        }
        if (K04 instanceof yk1) {
            yk1 yk1Var = (yk1) K04;
            String h = oj2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            yk1Var.a(h, z);
            yk1Var.setGalleryWallpaper(this.K);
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
        if (K0 instanceof tk1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                tk1 tk1Var = (tk1) K0;
                sk1 sk1Var = tk1Var.b;
                fq7 a = fq7.a(emojiStatus);
                sk1Var.c(a, true);
                tk1Var.a.c(a, true);
                sk1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                tk1 tk1Var2 = (tk1) K0;
                sk1 sk1Var2 = tk1Var2.b;
                int i = this.s;
                sk1Var2.b(i, true);
                tk1Var2.a.b(tk1Var2.h.currentAccount, i, true);
                sk1Var2.d(this.x, false, true);
            }
            tk1 tk1Var3 = (tk1) K0;
            sk1 sk1Var3 = tk1Var3.b;
            sk1Var3.e(km3.f(this.H), false, true);
            sk1Var3.a(this.f);
            tk1Var3.updateColors();
        }
        if (K02 instanceof zk8) {
            ((zk8) K02).a(this.s, true);
        } else if (K02 instanceof rk1) {
            ((rk1) K02).a(this.f, true);
        }
        if (K03 instanceof ok1) {
            ok1 ok1Var = (ok1) K03;
            ok1Var.a(this.currentAccount, this.s, false);
            ok1Var.c(this.x, false, true);
        }
        if (K04 instanceof ok1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((ok1) K04).b(fq7.a(emojiStatus2));
            } else {
                ((ok1) K04).a(this.currentAccount, this.s, false);
            }
            ((ok1) K04).c(km3.f(this.H), km3.A(this.H), true);
        }
        boolean z = K05 instanceof ok1;
        long j = this.a;
        if (z) {
            ok1 ok1Var2 = (ok1) K05;
            ok1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull O0 = getMessagesController().O0(-j);
            if (O0 != null && (stickerSet2 = O0.emojiset) != null) {
                ok1Var2.c(P0(stickerSet2), false, false);
            } else {
                ok1Var2.c(0L, false, false);
            }
        }
        if (K06 instanceof ok1) {
            TLRPC.ChatFull O02 = getMessagesController().O0(-j);
            if (O02 != null && (stickerSet = O02.stickerset) != null) {
                ((ok1) K06).d(O0(stickerSet));
            } else {
                ((ok1) K06).c(0L, false, false);
            }
        }
        r1();
    }

    public void r1() {
        nk1 nk1Var;
        nk1 nk1Var2;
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
            if (i >= 0 && (nk1Var2 = this.R) != null) {
                nk1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 >= 0) {
                z = true;
            }
            this.V = 11;
            this.i0 = 10;
            if (!z && (nk1Var = this.R) != null) {
                nk1Var.i(10);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al1.s1():void");
    }

    @Override
    public final void setResourceProvider(h8c h8cVar) {
        this.u0 = h8cVar;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}
