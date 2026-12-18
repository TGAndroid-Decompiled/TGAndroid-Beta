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
public class ck1 extends e implements r18 {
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
    public bi9 O;
    public t7 P;
    public bn9 Q;
    public pj1 R;
    public FrameLayout S;
    public f71 T;
    public lj1 U;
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
    public mj1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public f6c u0;
    public final SparseIntArray v0;
    public long w;
    public final sf7 w0;
    public long x;
    public final sf7 x0;
    public TLRPC.EmojiStatus y;
    public final sf7 y0;
    public final sf7 z0;

    public ck1(long j) {
        super(null);
        boolean o = j6c.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(j6c.u0(j6c.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(2131232105).mutate();
        this.B0 = a.b.getDrawable(2131232191).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        ep7.s1(this.currentAccount).G0().a(j, new x0(this, M0, (byte) 15));
        this.resourceProvider = new bk1(this);
        this.w0 = new sf7(0, false, false, this.resourceProvider);
        this.x0 = new sf7(0, false, true, this.resourceProvider);
        this.y0 = new sf7(0, true, false, this.resourceProvider);
        this.z0 = new sf7(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof qj1) {
            ((qj1) view).updateColors();
        } else if (view instanceof b3c) {
            ((b3c) view).updateColors();
        } else if (view instanceof tj1) {
            ((tj1) view).updateColors();
        } else if (view instanceof ak1) {
            ((ak1) view).updateColors();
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
            themedColor = getThemedColor(j6c.u8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(j6c.p8);
        }
        aVar2.J(i, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(j6c.m8));
        }
        bn9 bn9Var = this.Q;
        if (bn9Var != null && this.d) {
            bn9Var.setBackgroundColor(getThemedColor(j6c.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(j6c.U6));
        }
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck1.I0():void");
    }

    public void J0() {
        bn9 bn9Var = new bn9(getParentActivity(), this.resourceProvider);
        this.Q = bn9Var;
        bn9Var.setSections(false);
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
        return getMessagesController().q4.q2.f();
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 0;
    }

    public final TLRPC.Document O0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0);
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
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0).id;
            }
        }
        return j;
    }

    public int Q0() {
        return 2131752378;
    }

    public int R0() {
        return getMessagesController().q4.h2.f();
    }

    public int S0() {
        return 2131752379;
    }

    public int T0() {
        return 0;
    }

    public int U0() {
        return 3;
    }

    public int V0() {
        return getMessagesController().q4.g2.f();
    }

    public int W0() {
        return 2131752284;
    }

    public int X0() {
        return 0;
    }

    public int Y0() {
        return 0;
    }

    public int Z0() {
        return 2131752222;
    }

    public int a1() {
        return getMessagesController().q4.p2.f();
    }

    public int b1() {
        return 2131752223;
    }

    public final boolean c1() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && gl3.a(this.y, this.H) && ki2.t(this.I, this.J)) {
            return false;
        }
        return true;
    }

    @Override
    public View createView(Context context) {
        t7 c;
        float f;
        ep7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = dg2.F(M0);
            this.f = F;
            this.e = F;
            long G = dg2.G(M0);
            this.n = G;
            this.h = G;
            int I = dg2.I(M0);
            this.s = I;
            this.r = I;
            long J = dg2.J(M0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = M0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            TLRPC.WallPaper wallPaper = N0.wallpaper;
            this.J = wallPaper;
            this.I = wallPaper;
            String h = ki2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.setBackButtonImage(2131231248);
            this.simpleActionBar.setTitle(on6.M0(2131752395, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231248);
            this.actionBar.setTitle(on6.M0(2131752395, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        bi9 bi9Var = new bi9(2131624251, cm.M(28.0f), cm.M(28.0f), true, null);
        this.O = bi9Var;
        bi9Var.h = true;
        if (!this.N) {
            bi9Var.L(0);
            this.O.I(0);
        } else {
            bi9Var.I(35);
            this.O.L(36);
        }
        this.O.d0 = true;
        int u0 = j6c.u0(j6c.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        z2b z2bVar2 = this.simpleActionBar;
        if (z2bVar2 != null) {
            f3b C = z2bVar2.C();
            bi9 bi9Var2 = this.O;
            C.getClass();
            c = C.b(1, 0, null, bi9Var2, cm.M(48.0f), null);
        } else {
            c = this.actionBar.w().c(1, this.O);
        }
        this.P = c;
        FrameLayout frameLayout = new FrameLayout(context);
        r1();
        J0();
        if (!this.d) {
            setHasOwnBackground(true);
            this.Q.setSectionsDrawBackground(true);
        } else {
            this.Q.setBackgroundColor(getThemedColor(j6c.U6));
        }
        bn9 bn9Var = this.Q;
        pj1 pj1Var = new pj1(this);
        this.R = pj1Var;
        bn9Var.setAdapter(pj1Var);
        new tg5(3);
        this.Q.setLayoutManager(new ug6());
        bn9 bn9Var2 = this.Q;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(bn9Var2, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.Q.setOnItemClickListener(new k0(this, N0, (byte) 5));
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.Q.setItemAnimator(pg3Var);
        f71 f71Var = new f71(this.resourceProvider, context, true);
        f71Var.setRoundRadius(24);
        this.T = f71Var;
        f71Var.i(on6.M0(2131754203, null), false, true);
        this.T.setOnClickListener(new o91(this, (byte) 8));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            m7c.h(j6c.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, zdf.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, zdf.e(-1, 68, 80));
        setBulletinDelegate(new iz(this, (byte) 5));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.s3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == v18.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().G0().a(j, new gj1(this, (byte) 2));
            }
        } else if (i == v18.A1 && j == ((Long) objArr[0]).longValue()) {
            aw5 aw5Var = this.parentLayout;
            if (aw5Var != null && aw5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e1(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck1.e1(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void f1(defpackage.cj1 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck1.f1(cj1):void");
    }

    public final void g1() {
        f6c f6cVar = this.resourceProvider;
        if (f6cVar instanceof bk1) {
            ck1 ck1Var = ((bk1) f6cVar).a;
            ck1Var.N = !ck1Var.N;
            ck1Var.s1();
            ck1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        j6c.wm++;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.Q;
        }
        return null;
    }

    public final int h1() {
        uo7 d;
        uo7 uo7Var = null;
        int i = 0;
        if (this.e != this.f) {
            vo7 vo7Var = getMessagesController().K3;
            if (vo7Var == null) {
                d = null;
            } else {
                d = vo7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().q4.f2.f());
        }
        if (this.r != this.s) {
            vo7 vo7Var2 = getMessagesController().L3;
            if (vo7Var2 != null) {
                uo7Var = vo7Var2.d(this.s);
            }
            if (uo7Var != null) {
                i = Math.max(i, uo7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!gl3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        if (!ki2.t(this.I, this.J)) {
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
                bi9 bi9Var = this.O;
                if (z) {
                    i2 = bi9Var.e[0];
                }
                bi9Var.L(i2);
                bi9 bi9Var2 = this.O;
                if (bi9Var2 != null) {
                    bi9Var2.start();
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
        String M0 = on6.M0(2131752394, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131752393, null);
        alertDialog$Builder.g(on6.M0(2131751328, null), new wd(this) {
            public final ck1 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ee eeVar2, int i) {
                byte b = r2;
                ck1 ck1Var = this.b;
                switch (b) {
                    case 0:
                        ck1Var.finishFragment();
                        return;
                    default:
                        ck1Var.I0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(on6.M0(2131754201, null), new wd(this) {
            public final ck1 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ee eeVar2, int i) {
                byte b = r2;
                ck1 ck1Var = this.b;
                switch (b) {
                    case 0:
                        ck1Var.finishFragment();
                        return;
                    default:
                        ck1Var.I0();
                        return;
                }
            }
        });
        showDialog(eeVar);
        m7c.X((TextView) eeVar.d(-2), j6c.k7, getResourceProvider());
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (M0 != null) {
                M0.level = i;
            }
            pj1 pj1Var = this.R;
            if (pj1Var != null) {
                pj1Var.f();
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
                mq2 mq2Var = new mq2(2131231989, 0);
                mq2Var.n = 1;
                this.M.setSpan(mq2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) on6.G(h1, "BoostLevelRequired", new Object[0]));
            this.T.g(spannableStringBuilder, z);
        }
    }

    public void o1(boolean z) {
        int themedColor;
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(j6c.u8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(j6c.p8);
            }
            aVar2.J(i, false);
            this.actionBar.I(getThemedColor(j6c.n8), false);
        }
        if (!z) {
            this.R.f();
            cm.e0(this.Q, new ao0(this));
            if (this.d) {
                this.S.setBackgroundColor(getThemedColor(j6c.U6));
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
        getMediaDataController().a1();
        getNotificationCenter().b(this, v18.Y2);
        getNotificationCenter().b(this, v18.s3);
        getNotificationCenter().b(this, v18.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.Y2);
        getNotificationCenter().n(this, v18.s3);
        getNotificationCenter().n(this, v18.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.S != null) {
            int M = cm.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.S.setLayoutParams(layoutParams);
            }
            if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
                this.S.setPadding(i, 0, i3, i4);
            }
            zh0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), cm.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        u16 u16Var = this.mSystemInsets;
        onInsets(u16Var.a, u16Var.b, u16Var.c, u16Var.d);
    }

    public final void p1(boolean z) {
        ug7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof k9c) {
            k9c k9cVar = (k9c) K0;
            bf2[] cells = k9cVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                bf2 bf2Var = cells[i];
                if (bf2Var != null && (messageObject = bf2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = f29.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            k9cVar.setOverrideBackground(e);
        }
        if (K02 instanceof mj8) {
            ((mj8) K02).a(this.f, z);
        } else if (K02 instanceof tj1) {
            ((tj1) K02).a(this.f, z);
        }
        if (K03 instanceof qj1) {
            qj1 qj1Var = (qj1) K03;
            qj1Var.a(this.currentAccount, this.f, true);
            qj1Var.c(this.n, false, z);
        }
        if (K04 instanceof ak1) {
            ak1 ak1Var = (ak1) K04;
            String h = ki2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            ak1Var.a(h, z);
            ak1Var.setGalleryWallpaper(this.K);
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
        if (K0 instanceof vj1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                vj1 vj1Var = (vj1) K0;
                uj1 uj1Var = vj1Var.b;
                uo7 a = uo7.a(emojiStatus);
                uj1Var.c(a, true);
                vj1Var.a.c(a, true);
                uj1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                vj1 vj1Var2 = (vj1) K0;
                uj1 uj1Var2 = vj1Var2.b;
                int i = this.s;
                uj1Var2.b(i, true);
                vj1Var2.a.b(vj1Var2.h.currentAccount, i, true);
                uj1Var2.d(this.x, false, true);
            }
            vj1 vj1Var3 = (vj1) K0;
            uj1 uj1Var3 = vj1Var3.b;
            uj1Var3.e(gl3.f(this.H), false, true);
            uj1Var3.a(this.f);
            vj1Var3.updateColors();
        }
        if (K02 instanceof mj8) {
            ((mj8) K02).a(this.s, true);
        } else if (K02 instanceof tj1) {
            ((tj1) K02).a(this.f, true);
        }
        if (K03 instanceof qj1) {
            qj1 qj1Var = (qj1) K03;
            qj1Var.a(this.currentAccount, this.s, false);
            qj1Var.c(this.x, false, true);
        }
        if (K04 instanceof qj1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((qj1) K04).b(uo7.a(emojiStatus2));
            } else {
                ((qj1) K04).a(this.currentAccount, this.s, false);
            }
            ((qj1) K04).c(gl3.f(this.H), gl3.A(this.H), true);
        }
        boolean z = K05 instanceof qj1;
        long j = this.a;
        if (z) {
            qj1 qj1Var2 = (qj1) K05;
            qj1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                qj1Var2.c(P0(stickerSet2), false, false);
            } else {
                qj1Var2.c(0L, false, false);
            }
        }
        if (K06 instanceof qj1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                ((qj1) K06).d(O0(stickerSet));
            } else {
                ((qj1) K06).c(0L, false, false);
            }
        }
        r1();
    }

    public void r1() {
        pj1 pj1Var;
        pj1 pj1Var2;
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
            if (i >= 0 && (pj1Var2 = this.R) != null) {
                pj1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 >= 0) {
                z = true;
            }
            this.V = 11;
            this.i0 = 10;
            if (!z && (pj1Var = this.R) != null) {
                pj1Var.i(10);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck1.s1():void");
    }

    @Override
    public final void setResourceProvider(f6c f6cVar) {
        this.u0 = f6cVar;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}
