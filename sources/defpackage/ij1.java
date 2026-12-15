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
public class ij1 extends e implements nv7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public db9 L;
    public t7 M;
    public dg9 N;
    public vi1 O;
    public FrameLayout P;
    public o61 Q;
    public ri1 R;
    public int S;
    public int T;
    public boolean U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public boolean b0;
    public TL_stories.TL_premium_boostsStatus c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public int e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public e m0;
    public long n;
    public si1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public yxb r0;
    public int s;
    public final SparseIntArray s0;
    public final z97 t0;
    public final z97 u0;
    public final z97 v0;
    public long w;
    public final z97 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public ij1(long j) {
        super(null);
        boolean o = cyb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(cyb.u0(cyb.X6, this.resourceProvider));
        this.x0 = a.b.getDrawable(2131232101).mutate();
        this.y0 = a.b.getDrawable(2131232187).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        lj7.s1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 15));
        this.resourceProvider = new hj1(this);
        this.t0 = new z97(0, false, false, this.resourceProvider);
        this.u0 = new z97(0, false, true, this.resourceProvider);
        this.v0 = new z97(0, true, false, this.resourceProvider);
        this.w0 = new z97(0, true, true, this.resourceProvider);
    }

    public static void g1(View view) {
        if (view instanceof wi1) {
            ((wi1) view).updateColors();
        } else if (view instanceof wub) {
            ((wub) view).updateColors();
        } else if (view instanceof zi1) {
            ((zi1) view).updateColors();
        } else if (view instanceof gj1) {
            ((gj1) view).updateColors();
        }
    }

    public void A0() {
        z0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(cyb.m8));
        }
        dg9 dg9Var = this.N;
        if (dg9Var != null && this.d) {
            dg9Var.setBackgroundColor(getThemedColor(cyb.U6));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(cyb.U6));
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij1.B0():void");
    }

    public void C0() {
        dg9 dg9Var = new dg9(getParentActivity(), this.resourceProvider);
        this.N = dg9Var;
        dg9Var.setSections(false);
    }

    public final View D0(int i) {
        for (int i2 = 0; i2 < this.N.getChildCount(); i2++) {
            View childAt = this.N.getChildAt(i2);
            this.N.getClass();
            if (RecyclerView.T(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int E0() {
        return getMessagesController().n4.p2.f();
    }

    public int F0() {
        return 0;
    }

    public int G0() {
        return 0;
    }

    public final TLRPC.Document H0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0);
            }
        }
        return null;
    }

    public final long I0(TLRPC.StickerSet stickerSet) {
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

    public int J0() {
        return 2131752378;
    }

    public int K0() {
        return getMessagesController().n4.g2.f();
    }

    public int L0() {
        return 2131752379;
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 3;
    }

    public int O0() {
        return getMessagesController().n4.f2.f();
    }

    public int P0() {
        return 2131752284;
    }

    public int Q0() {
        return 0;
    }

    public int R0() {
        return 0;
    }

    public int S0() {
        return 2131752222;
    }

    public int T0() {
        return getMessagesController().n4.o2.f();
    }

    public int U0() {
        return 2131752223;
    }

    public final boolean V0() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && si3.a(this.y, this.E) && hh2.t(this.F, this.G)) {
            return false;
        }
        return true;
    }

    public boolean W0() {
        return false;
    }

    public final void X0(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij1.X0(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void Y0(defpackage.ii1 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij1.Y0(ii1):void");
    }

    public final void Z0() {
        yxb yxbVar = this.resourceProvider;
        if (yxbVar instanceof hj1) {
            ij1 ij1Var = ((hj1) yxbVar).a;
            ij1Var.K = !ij1Var.K;
            ij1Var.l1();
            ij1Var.h1(false);
        } else {
            this.K = !this.K;
            l1();
        }
        c1(this.K, true);
        h1(false);
        cyb.wm++;
    }

    public final int a1() {
        aj7 d;
        aj7 aj7Var = null;
        int i = 0;
        if (this.e != this.f) {
            bj7 bj7Var = getMessagesController().H3;
            if (bj7Var == null) {
                d = null;
            } else {
                d = bj7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().n4.e2.f());
        }
        if (this.r != this.s) {
            bj7 bj7Var2 = getMessagesController().I3;
            if (bj7Var2 != null) {
                aj7Var = bj7Var2.d(this.s);
            }
            if (aj7Var != null) {
                i = Math.max(i, aj7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, O0());
        }
        if (!si3.a(this.y, this.E)) {
            i = Math.max(i, K0());
        }
        if (!hh2.t(this.F, this.G)) {
            return Math.max(i, T0());
        }
        return i;
    }

    public final void c1(boolean z, boolean z2) {
        int i;
        if (this.q0 != z) {
            this.q0 = z;
            int i2 = 0;
            if (z2) {
                db9 db9Var = this.L;
                if (z) {
                    i2 = db9Var.e[0];
                }
                db9Var.L(i2);
                db9 db9Var2 = this.L;
                if (db9Var2 != null) {
                    db9Var2.start();
                    return;
                }
                return;
            }
            if (z) {
                i = this.L.e[0] - 1;
            } else {
                i = 0;
            }
            this.L.J(i, false, true);
            this.L.L(i);
            t7 t7Var = this.M;
            if (t7Var != null) {
                t7Var.invalidate();
            }
        }
    }

    @Override
    public View createView(Context context) {
        t7 c;
        float f;
        lj7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = bf2.F(M0);
            this.f = F;
            this.e = F;
            long G = bf2.G(M0);
            this.n = G;
            this.h = G;
            int I = bf2.I(M0);
            this.s = I;
            this.r = I;
            long J = bf2.J(M0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = M0.emoji_status;
            this.E = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            TLRPC.WallPaper wallPaper = N0.wallpaper;
            this.G = wallPaper;
            this.F = wallPaper;
            String h = hh2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null) {
            bvaVar.setBackButtonImage(2131231246);
            this.simpleActionBar.setTitle(hi6.M0(2131752395, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setTitle(hi6.M0(2131752395, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        db9 db9Var = new db9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
        this.L = db9Var;
        db9Var.h = true;
        if (!this.K) {
            db9Var.L(0);
            this.L.I(0);
        } else {
            db9Var.I(35);
            this.L.L(36);
        }
        this.L.a0 = true;
        int u0 = cyb.u0(cyb.D9, this.resourceProvider);
        this.L.M(u0, "Sunny");
        this.L.M(u0, "Path 6");
        this.L.M(u0, "Path");
        this.L.M(u0, "Path 5");
        bva bvaVar2 = this.simpleActionBar;
        if (bvaVar2 != null) {
            hva D = bvaVar2.D();
            db9 db9Var2 = this.L;
            D.getClass();
            c = D.b(1, 0, null, db9Var2, bm.M(48.0f), null);
        } else {
            c = this.actionBar.x().c(1, this.L);
        }
        this.M = c;
        FrameLayout frameLayout = new FrameLayout(context);
        k1();
        C0();
        if (!this.d) {
            setHasOwnBackground(true);
            this.N.setSectionsDrawBackground(true);
        } else {
            this.N.setBackgroundColor(getThemedColor(cyb.U6));
        }
        dg9 dg9Var = this.N;
        vi1 vi1Var = new vi1(this);
        this.O = vi1Var;
        dg9Var.setAdapter(vi1Var);
        new ac5(3);
        this.N.setLayoutManager(new nb6());
        dg9 dg9Var2 = this.N;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(dg9Var2, h3f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.N.setOnItemClickListener(new l0(this, N0, (byte) 5));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.N.setItemAnimator(ve3Var);
        o61 o61Var = new o61(this.resourceProvider, context, true);
        o61Var.setRoundRadius(24);
        this.Q = o61Var;
        o61Var.i(hi6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new x81(this, (byte) 8));
        f1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            ezb.h(cyb.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, h3f.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, h3f.e(-1, 68, 80));
        setBulletinDelegate(new dz(this, (byte) 5));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d1() {
        if (getVisibleDialog() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = hi6.M0(2131752394, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131752393, null);
        alertDialog$Builder.g(hi6.M0(2131751328, null), new vd(this) {
            public final ij1 b;

            {
                this.b = this;
            }

            @Override
            public final void o(de deVar2, int i) {
                byte b = r2;
                ij1 ij1Var = this.b;
                switch (b) {
                    case 0:
                        ij1Var.finishFragment();
                        return;
                    default:
                        ij1Var.B0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(hi6.M0(2131754201, null), new vd(this) {
            public final ij1 b;

            {
                this.b = this;
            }

            @Override
            public final void o(de deVar2, int i) {
                byte b = r2;
                ij1 ij1Var = this.b;
                switch (b) {
                    case 0:
                        ij1Var.finishFragment();
                        return;
                    default:
                        ij1Var.B0();
                        return;
                }
            }
        });
        showDialog(deVar);
        ezb.X((TextView) deVar.d(-2), cyb.k7, getResourceProvider());
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.s3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                e1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == rv7.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().G0().a(j, new mi1(this, (byte) 2));
            }
        } else if (i == rv7.A1 && j == ((Long) objArr[0]).longValue()) {
            fr5 fr5Var = this.parentLayout;
            if (fr5Var != null && fr5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (M0 != null) {
                M0.level = i;
            }
            vi1 vi1Var = this.O;
            if (vi1Var != null) {
                vi1Var.f();
            }
            f1(true);
        }
    }

    public void f1(boolean z) {
        if (this.Q != null && this.c != null) {
            int a1 = a1();
            if (this.b >= a1) {
                this.Q.g(null, z);
                return;
            }
            if (this.J == null) {
                this.J = new SpannableStringBuilder("l");
                ip2 ip2Var = new ip2(2131231985, 0);
                ip2Var.n = 1;
                this.J.setSpan(ip2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) hi6.G(a1, "BoostLevelRequired", new Object[0]));
            this.Q.g(spannableStringBuilder, z);
        }
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.N;
        }
        return null;
    }

    public void h1(boolean z) {
        int themedColor;
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null) {
            bvaVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(cyb.u8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(cyb.p8);
            }
            aVar2.L(i, false);
            this.actionBar.K(getThemedColor(cyb.n8), false);
        }
        if (!z) {
            this.O.f();
            bm.e0(this.N, new jn0(this));
            if (this.d) {
                this.P.setBackgroundColor(getThemedColor(cyb.U6));
            }
            this.Q.updateColors();
            setNavigationBarColor(getNavigationBarColor());
        }
    }

    public final void i1(boolean z) {
        ab7 messageObject;
        View D0 = D0(this.T);
        View D02 = D0(this.U ? 1 : 0);
        View D03 = D0(this.V);
        View D04 = D0(this.X);
        if (D0 instanceof b1c) {
            b1c b1cVar = (b1c) D0;
            yd2[] cells = b1cVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = jv8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            b1cVar.setOverrideBackground(e);
        }
        if (D02 instanceof tc8) {
            ((tc8) D02).a(this.f, z);
        } else if (D02 instanceof zi1) {
            ((zi1) D02).a(this.f, z);
        }
        if (D03 instanceof wi1) {
            wi1 wi1Var = (wi1) D03;
            wi1Var.a(this.currentAccount, this.f, true);
            wi1Var.c(this.n, false, z);
        }
        if (D04 instanceof gj1) {
            gj1 gj1Var = (gj1) D04;
            String h = hh2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            gj1Var.a(h, z);
            gj1Var.setGalleryWallpaper(this.H);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (V0() && this.b >= a1()) {
            return false;
        }
        return true;
    }

    public final void j1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View D0 = D0(this.a0);
        View D02 = D0(this.c0);
        View D03 = D0(this.d0);
        View D04 = D0(this.g0);
        View D05 = D0(this.i0);
        View D06 = D0(this.k0);
        if (D0 instanceof bj1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                bj1 bj1Var = (bj1) D0;
                aj1 aj1Var = bj1Var.b;
                aj7 a = aj7.a(emojiStatus);
                aj1Var.c(a, true);
                bj1Var.a.c(a, true);
                aj1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                bj1 bj1Var2 = (bj1) D0;
                aj1 aj1Var2 = bj1Var2.b;
                int i = this.s;
                aj1Var2.b(i, true);
                bj1Var2.a.b(bj1Var2.h.currentAccount, i, true);
                aj1Var2.d(this.x, false, true);
            }
            bj1 bj1Var3 = (bj1) D0;
            aj1 aj1Var3 = bj1Var3.b;
            aj1Var3.e(si3.f(this.E), false, true);
            aj1Var3.a(this.f);
            bj1Var3.updateColors();
        }
        if (D02 instanceof tc8) {
            ((tc8) D02).a(this.s, true);
        } else if (D02 instanceof zi1) {
            ((zi1) D02).a(this.f, true);
        }
        if (D03 instanceof wi1) {
            wi1 wi1Var = (wi1) D03;
            wi1Var.a(this.currentAccount, this.s, false);
            wi1Var.c(this.x, false, true);
        }
        if (D04 instanceof wi1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((wi1) D04).b(aj7.a(emojiStatus2));
            } else {
                ((wi1) D04).a(this.currentAccount, this.s, false);
            }
            ((wi1) D04).c(si3.f(this.E), si3.A(this.E), true);
        }
        boolean z = D05 instanceof wi1;
        long j = this.a;
        if (z) {
            wi1 wi1Var2 = (wi1) D05;
            wi1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                wi1Var2.c(I0(stickerSet2), false, false);
            } else {
                wi1Var2.c(0L, false, false);
            }
        }
        if (D06 instanceof wi1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                ((wi1) D06).d(H0(stickerSet));
            } else {
                ((wi1) D06).c(0L, false, false);
            }
        }
        k1();
    }

    public void k1() {
        vi1 vi1Var;
        vi1 vi1Var2;
        boolean z = false;
        this.T = 0;
        this.U = true;
        this.V = 2;
        this.W = 3;
        this.X = 4;
        this.Y = 5;
        this.Z = 6;
        this.a0 = 7;
        this.c0 = 8;
        this.S = 10;
        this.d0 = 9;
        if (this.x == 0 && this.s < 0 && !(this.E instanceof TLRPC.TL_emojiStatusCollectible)) {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (vi1Var2 = this.O) != null) {
                vi1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 >= 0) {
                z = true;
            }
            this.S = 11;
            this.f0 = 10;
            if (!z && (vi1Var = this.O) != null) {
                vi1Var.i(10);
                this.O.g(this.d0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.g0 = i2 + 1;
        this.S = i2 + 3;
        this.h0 = i2 + 2;
    }

    public final void l1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij1.l1():void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.b >= a1() && V0()) {
            if (z) {
                d1();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public boolean onFragmentCreate() {
        getMediaDataController().a1();
        getNotificationCenter().b(this, rv7.Y2);
        getNotificationCenter().b(this, rv7.s3);
        getNotificationCenter().b(this, rv7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rv7.Y2);
        getNotificationCenter().n(this, rv7.s3);
        getNotificationCenter().n(this, rv7.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.P != null) {
            int M = bm.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.P.setLayoutParams(layoutParams);
            }
            if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
                this.P.setPadding(i, 0, i3, i4);
            }
            oh0.i(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), bm.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            A0();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        uw5 uw5Var = this.mSystemInsets;
        onInsets(uw5Var.a, uw5Var.b, uw5Var.c, uw5Var.d);
    }

    @Override
    public final void setResourceProvider(yxb yxbVar) {
        this.r0 = yxbVar;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public final void z0() {
        int themedColor;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        int i = -1;
        if (this.d && this.s != -1) {
            themedColor = -1;
        } else {
            themedColor = getThemedColor(cyb.u8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(cyb.p8);
        }
        aVar2.L(i, false);
    }

    public void b1(int i) {
    }
}
