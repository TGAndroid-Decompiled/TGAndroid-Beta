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
public class fj1 extends e implements tw7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public cd9 L;
    public t7 M;
    public bi9 N;
    public si1 O;
    public FrameLayout P;
    public l61 Q;
    public oi1 R;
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
    public pi1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public k0c r0;
    public int s;
    public final SparseIntArray s0;
    public final eb7 t0;
    public final eb7 u0;
    public final eb7 v0;
    public long w;
    public final eb7 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public fj1(long j) {
        super(null);
        boolean o = p0c.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(p0c.u0(p0c.X6, this.resourceProvider));
        this.x0 = a.b.getDrawable(2131232105).mutate();
        this.y0 = a.b.getDrawable(2131232191).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        pk7.u1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 15));
        this.resourceProvider = new ej1(this);
        this.t0 = new eb7(0, false, false, this.resourceProvider);
        this.u0 = new eb7(0, false, true, this.resourceProvider);
        this.v0 = new eb7(0, true, false, this.resourceProvider);
        this.w0 = new eb7(0, true, true, this.resourceProvider);
    }

    public static void g1(View view) {
        if (view instanceof ti1) {
            ((ti1) view).updateColors();
        } else if (view instanceof gxb) {
            ((gxb) view).updateColors();
        } else if (view instanceof wi1) {
            ((wi1) view).updateColors();
        } else if (view instanceof dj1) {
            ((dj1) view).updateColors();
        }
    }

    public void A0() {
        z0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(p0c.m8));
        }
        bi9 bi9Var = this.N;
        if (bi9Var != null && this.d) {
            bi9Var.setBackgroundColor(getThemedColor(p0c.U6));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(p0c.U6));
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj1.B0():void");
    }

    public void C0() {
        bi9 bi9Var = new bi9(getParentActivity(), this.resourceProvider);
        this.N = bi9Var;
        bi9Var.setSections(false);
    }

    public final View D0(int i) {
        for (int i2 = 0; i2 < this.N.getChildCount(); i2++) {
            View childAt = this.N.getChildAt(i2);
            this.N.getClass();
            if (RecyclerView.U(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int E0() {
        return getMessagesController().n4.v2.f();
    }

    public int F0() {
        return 0;
    }

    public int G0() {
        return 0;
    }

    public final TLRPC.Document H0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0);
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
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0).id;
            }
        }
        return j;
    }

    public int J0() {
        return 2131752375;
    }

    public int K0() {
        return getMessagesController().n4.m2.f();
    }

    public int L0() {
        return 2131752376;
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 3;
    }

    public int O0() {
        return getMessagesController().n4.l2.f();
    }

    public int P0() {
        return 2131752281;
    }

    public int Q0() {
        return 0;
    }

    public int R0() {
        return 0;
    }

    public int S0() {
        return 2131752219;
    }

    public int T0() {
        return getMessagesController().n4.u2.f();
    }

    public int U0() {
        return 2131752220;
    }

    public final boolean V0() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && qi3.a(this.y, this.E) && hh2.t(this.F, this.G)) {
            return false;
        }
        return true;
    }

    public boolean W0() {
        return false;
    }

    public final void X0(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj1.X0(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void Y0(defpackage.fi1 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj1.Y0(fi1):void");
    }

    public final void Z0() {
        k0c k0cVar = this.resourceProvider;
        if (k0cVar instanceof ej1) {
            fj1 fj1Var = ((ej1) k0cVar).a;
            fj1Var.K = !fj1Var.K;
            fj1Var.l1();
            fj1Var.h1(false);
        } else {
            this.K = !this.K;
            l1();
        }
        c1(this.K, true);
        h1(false);
        p0c.wm++;
    }

    public final int a1() {
        fk7 d;
        fk7 fk7Var = null;
        int i = 0;
        if (this.e != this.f) {
            gk7 gk7Var = getMessagesController().H3;
            if (gk7Var == null) {
                d = null;
            } else {
                d = gk7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().n4.k2.f());
        }
        if (this.r != this.s) {
            gk7 gk7Var2 = getMessagesController().I3;
            if (gk7Var2 != null) {
                fk7Var = gk7Var2.d(this.s);
            }
            if (fk7Var != null) {
                i = Math.max(i, fk7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, O0());
        }
        if (!qi3.a(this.y, this.E)) {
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
                cd9 cd9Var = this.L;
                if (z) {
                    i2 = cd9Var.e[0];
                }
                cd9Var.L(i2);
                cd9 cd9Var2 = this.L;
                if (cd9Var2 != null) {
                    cd9Var2.start();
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
        pk7 messagesController = getMessagesController();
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
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.setBackButtonImage(2131231248);
            this.simpleActionBar.setTitle(wi6.M0(2131752392, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231248);
            this.actionBar.setTitle(wi6.M0(2131752392, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        cd9 cd9Var = new cd9(2131624239, bm.M(28.0f), bm.M(28.0f), true, null);
        this.L = cd9Var;
        cd9Var.h = true;
        if (!this.K) {
            cd9Var.L(0);
            this.L.I(0);
        } else {
            cd9Var.I(35);
            this.L.L(36);
        }
        this.L.a0 = true;
        int u0 = p0c.u0(p0c.D9, this.resourceProvider);
        this.L.M(u0, "Sunny");
        this.L.M(u0, "Path 6");
        this.L.M(u0, "Path");
        this.L.M(u0, "Path 5");
        dxa dxaVar2 = this.simpleActionBar;
        if (dxaVar2 != null) {
            jxa D = dxaVar2.D();
            cd9 cd9Var2 = this.L;
            D.getClass();
            c = D.b(1, 0, null, cd9Var2, bm.M(48.0f), null);
        } else {
            c = this.actionBar.w().c(1, this.L);
        }
        this.M = c;
        FrameLayout frameLayout = new FrameLayout(context);
        k1();
        C0();
        if (!this.d) {
            setHasOwnBackground(true);
            this.N.setSectionsDrawBackground(true);
        } else {
            this.N.setBackgroundColor(getThemedColor(p0c.U6));
        }
        bi9 bi9Var = this.N;
        si1 si1Var = new si1(this);
        this.O = si1Var;
        bi9Var.setAdapter(si1Var);
        new jc5(3);
        this.N.setLayoutManager(new cc6());
        bi9 bi9Var2 = this.N;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(bi9Var2, n6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.N.setOnItemClickListener(new l0(this, N0, (byte) 5));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.N.setItemAnimator(qe3Var);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        l61Var.setRoundRadius(24);
        this.Q = l61Var;
        l61Var.i(wi6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new u81(this, (byte) 8));
        f1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            r1c.h(p0c.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, n6f.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, n6f.e(-1, 68, 80));
        setBulletinDelegate(new dz(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d1() {
        if (getVisibleDialog() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = wi6.M0(2131752391, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752390, null);
        alertDialog$Builder.g(wi6.M0(2131751325, null), new vd(this) {
            public final fj1 b;

            {
                this.b = this;
            }

            @Override
            public final void u(de deVar2, int i) {
                byte b = r2;
                fj1 fj1Var = this.b;
                switch (b) {
                    case 0:
                        fj1Var.finishFragment();
                        return;
                    default:
                        fj1Var.B0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(wi6.M0(2131754201, null), new vd(this) {
            public final fj1 b;

            {
                this.b = this;
            }

            @Override
            public final void u(de deVar2, int i) {
                byte b = r2;
                fj1 fj1Var = this.b;
                switch (b) {
                    case 0:
                        fj1Var.finishFragment();
                        return;
                    default:
                        fj1Var.B0();
                        return;
                }
            }
        });
        showDialog(deVar);
        r1c.X((TextView) deVar.d(-2), p0c.k7, getResourceProvider());
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.v3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                e1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == xw7.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().G0().a(j, new ji1(this, (byte) 2));
            }
        } else if (i == xw7.A1 && j == ((Long) objArr[0]).longValue()) {
            tr5 tr5Var = this.parentLayout;
            if (tr5Var != null && tr5Var.getLastFragment() == this) {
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
            si1 si1Var = this.O;
            if (si1Var != null) {
                si1Var.f();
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
                gp2 gp2Var = new gp2(2131231989, 0);
                gp2Var.n = 1;
                this.J.setSpan(gp2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) wi6.G(a1, "BoostLevelRequired", new Object[0]));
            this.Q.g(spannableStringBuilder, z);
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.N;
        }
        return null;
    }

    public void h1(boolean z) {
        int themedColor;
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(p0c.u8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(p0c.p8);
            }
            aVar2.K(i, false);
            this.actionBar.J(getThemedColor(p0c.n8), false);
        }
        if (!z) {
            this.O.f();
            bm.e0(this.N, new hn0(this));
            if (this.d) {
                this.P.setBackgroundColor(getThemedColor(p0c.U6));
            }
            this.Q.updateColors();
            setNavigationBarColor(getNavigationBarColor());
        }
    }

    public final void i1(boolean z) {
        fc7 messageObject;
        View D0 = D0(this.T);
        View D02 = D0(this.U ? 1 : 0);
        View D03 = D0(this.V);
        View D04 = D0(this.X);
        if (D0 instanceof p3c) {
            p3c p3cVar = (p3c) D0;
            yd2[] cells = p3cVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = cx8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            p3cVar.setOverrideBackground(e);
        }
        if (D02 instanceof ke8) {
            ((ke8) D02).a(this.f, z);
        } else if (D02 instanceof wi1) {
            ((wi1) D02).a(this.f, z);
        }
        if (D03 instanceof ti1) {
            ti1 ti1Var = (ti1) D03;
            ti1Var.a(this.currentAccount, this.f, true);
            ti1Var.c(this.n, false, z);
        }
        if (D04 instanceof dj1) {
            dj1 dj1Var = (dj1) D04;
            String h = hh2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            dj1Var.a(h, z);
            dj1Var.setGalleryWallpaper(this.H);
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
        if (D0 instanceof yi1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                yi1 yi1Var = (yi1) D0;
                xi1 xi1Var = yi1Var.b;
                fk7 a = fk7.a(emojiStatus);
                xi1Var.c(a, true);
                yi1Var.a.c(a, true);
                xi1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                yi1 yi1Var2 = (yi1) D0;
                xi1 xi1Var2 = yi1Var2.b;
                int i = this.s;
                xi1Var2.b(i, true);
                yi1Var2.a.b(yi1Var2.h.currentAccount, i, true);
                xi1Var2.d(this.x, false, true);
            }
            yi1 yi1Var3 = (yi1) D0;
            xi1 xi1Var3 = yi1Var3.b;
            xi1Var3.e(qi3.f(this.E), false, true);
            xi1Var3.a(this.f);
            yi1Var3.updateColors();
        }
        if (D02 instanceof ke8) {
            ((ke8) D02).a(this.s, true);
        } else if (D02 instanceof wi1) {
            ((wi1) D02).a(this.f, true);
        }
        if (D03 instanceof ti1) {
            ti1 ti1Var = (ti1) D03;
            ti1Var.a(this.currentAccount, this.s, false);
            ti1Var.c(this.x, false, true);
        }
        if (D04 instanceof ti1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((ti1) D04).b(fk7.a(emojiStatus2));
            } else {
                ((ti1) D04).a(this.currentAccount, this.s, false);
            }
            ((ti1) D04).c(qi3.f(this.E), qi3.A(this.E), true);
        }
        boolean z = D05 instanceof ti1;
        long j = this.a;
        if (z) {
            ti1 ti1Var2 = (ti1) D05;
            ti1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                ti1Var2.c(I0(stickerSet2), false, false);
            } else {
                ti1Var2.c(0L, false, false);
            }
        }
        if (D06 instanceof ti1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                ((ti1) D06).d(H0(stickerSet));
            } else {
                ((ti1) D06).c(0L, false, false);
            }
        }
        k1();
    }

    public void k1() {
        si1 si1Var;
        si1 si1Var2;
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
            if (i >= 0 && (si1Var2 = this.O) != null) {
                si1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 >= 0) {
                z = true;
            }
            this.S = 11;
            this.f0 = 10;
            if (!z && (si1Var = this.O) != null) {
                si1Var.i(10);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj1.l1():void");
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
        getMediaDataController().b1();
        getNotificationCenter().b(this, xw7.Y2);
        getNotificationCenter().b(this, xw7.v3);
        getNotificationCenter().b(this, xw7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.Y2);
        getNotificationCenter().n(this, xw7.v3);
        getNotificationCenter().n(this, xw7.A1);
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
            zf4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        hx5 hx5Var = this.mSystemInsets;
        onInsets(hx5Var.a, hx5Var.b, hx5Var.c, hx5Var.d);
    }

    @Override
    public final void setResourceProvider(k0c k0cVar) {
        this.r0 = k0cVar;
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
            themedColor = getThemedColor(p0c.u8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(p0c.p8);
        }
        aVar2.K(i, false);
    }

    public void b1(int i) {
    }
}
