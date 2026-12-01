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
public class ki1 extends e implements jr7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public r69 L;
    public r7 M;
    public tb9 N;
    public xh1 O;
    public FrameLayout P;
    public o51 Q;
    public th1 R;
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
    public uh1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public ysb r0;
    public int s;
    public final SparseIntArray s0;
    public final z67 t0;
    public final z67 u0;
    public final z67 v0;
    public long w;
    public final z67 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public ki1(long j) {
        super(null);
        boolean o = ctb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(ctb.v0(ctb.d7, this.resourceProvider));
        this.x0 = a.b.getDrawable(2131232099).mutate();
        this.y0 = a.b.getDrawable(2131232185).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        fg7.s1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 14));
        this.resourceProvider = new ji1(this);
        this.t0 = new z67(0, false, false, this.resourceProvider);
        this.u0 = new z67(0, false, true, this.resourceProvider);
        this.v0 = new z67(0, true, false, this.resourceProvider);
        this.w0 = new z67(0, true, true, this.resourceProvider);
    }

    public static void e1(View view) {
        if (view instanceof yh1) {
            ((yh1) view).updateColors();
        } else if (view instanceof vpb) {
            ((vpb) view).updateColors();
        } else if (view instanceof bi1) {
            ((bi1) view).updateColors();
        } else if (view instanceof ii1) {
            ((ii1) view).updateColors();
        }
    }

    public void A0() {
        tb9 tb9Var = new tb9(getParentActivity(), this.resourceProvider);
        this.N = tb9Var;
        tb9Var.setSections(false);
    }

    public final View B0(int i) {
        for (int i2 = 0; i2 < this.N.getChildCount(); i2++) {
            View childAt = this.N.getChildAt(i2);
            this.N.getClass();
            if (RecyclerView.S(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int C0() {
        return getMessagesController().l4.p2.f();
    }

    public int D0() {
        return 0;
    }

    public int E0() {
        return 0;
    }

    public final TLRPC.Document F0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0);
            }
        }
        return null;
    }

    public final long G0(TLRPC.StickerSet stickerSet) {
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

    public int H0() {
        return 2131752376;
    }

    public int I0() {
        return getMessagesController().l4.g2.f();
    }

    public int J0() {
        return 2131752377;
    }

    public int K0() {
        return 0;
    }

    public int L0() {
        return 3;
    }

    public int M0() {
        return getMessagesController().l4.f2.f();
    }

    public int N0() {
        return 2131752282;
    }

    public int O0() {
        return 0;
    }

    public int P0() {
        return 0;
    }

    public int Q0() {
        return 2131752220;
    }

    public int R0() {
        return getMessagesController().l4.o2.f();
    }

    public int S0() {
        return 2131752221;
    }

    public final boolean T0() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && bh3.a(this.y, this.E) && dg2.t(this.F, this.G)) {
            return false;
        }
        return true;
    }

    public boolean U0() {
        return false;
    }

    public final void V0(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki1.V0(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void W0(defpackage.kh1 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki1.W0(kh1):void");
    }

    public final void X0() {
        ysb ysbVar = this.resourceProvider;
        if (ysbVar instanceof ji1) {
            ki1 ki1Var = ((ji1) ysbVar).a;
            ki1Var.K = !ki1Var.K;
            ki1Var.j1();
            ki1Var.f1(false);
        } else {
            this.K = !this.K;
            j1();
        }
        a1(this.K, true);
        f1(false);
        ctb.Em++;
    }

    public final int Y0() {
        vf7 d;
        vf7 vf7Var = null;
        int i = 0;
        if (this.e != this.f) {
            wf7 wf7Var = getMessagesController().F3;
            if (wf7Var == null) {
                d = null;
            } else {
                d = wf7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().l4.e2.f());
        }
        if (this.r != this.s) {
            wf7 wf7Var2 = getMessagesController().G3;
            if (wf7Var2 != null) {
                vf7Var = wf7Var2.d(this.s);
            }
            if (vf7Var != null) {
                i = Math.max(i, vf7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, M0());
        }
        if (!bh3.a(this.y, this.E)) {
            i = Math.max(i, I0());
        }
        if (!dg2.t(this.F, this.G)) {
            return Math.max(i, R0());
        }
        return i;
    }

    public final void a1(boolean z, boolean z2) {
        int i;
        if (this.q0 != z) {
            this.q0 = z;
            int i2 = 0;
            if (z2) {
                r69 r69Var = this.L;
                if (z) {
                    i2 = r69Var.e[0];
                }
                r69Var.K(i2);
                r69 r69Var2 = this.L;
                if (r69Var2 != null) {
                    r69Var2.start();
                    return;
                }
                return;
            }
            if (z) {
                i = this.L.e[0] - 1;
            } else {
                i = 0;
            }
            this.L.I(i, false, true);
            this.L.K(i);
            r7 r7Var = this.M;
            if (r7Var != null) {
                r7Var.invalidate();
            }
        }
    }

    public final void b1() {
        if (getVisibleDialog() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = ve6.M0(2131752392, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131752391, null);
        alertDialog$Builder.g(ve6.M0(2131751326, null), new ed(this) {
            public final ki1 b;

            {
                this.b = this;
            }

            @Override
            public final void r(hd hdVar2, int i) {
                byte b = r2;
                ki1 ki1Var = this.b;
                switch (b) {
                    case 0:
                        ki1Var.finishFragment();
                        return;
                    default:
                        ki1Var.z0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(ve6.M0(2131754201, null), new ed(this) {
            public final ki1 b;

            {
                this.b = this;
            }

            @Override
            public final void r(hd hdVar2, int i) {
                byte b = r2;
                ki1 ki1Var = this.b;
                switch (b) {
                    case 0:
                        ki1Var.finishFragment();
                        return;
                    default:
                        ki1Var.z0();
                        return;
                }
            }
        });
        showDialog(hdVar);
        aub.X((TextView) hdVar.c(-2), ctb.q7, getResourceProvider());
    }

    public final void c1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (M0 != null) {
                M0.level = i;
            }
            xh1 xh1Var = this.O;
            if (xh1Var != null) {
                xh1Var.f();
            }
            d1(true);
        }
    }

    @Override
    public View createView(Context context) {
        r7 d;
        float f;
        fg7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = ae2.F(M0);
            this.f = F;
            this.e = F;
            long G = ae2.G(M0);
            this.n = G;
            this.h = G;
            int I = ae2.I(M0);
            this.s = I;
            this.r = I;
            long J = ae2.J(M0);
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
            String h = dg2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        r8 r8Var = new r8(this, (byte) 21);
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            kqaVar.setBackButtonImage(2131231246);
            this.simpleActionBar.setTitle(ve6.M0(2131752393, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(r8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setTitle(ve6.M0(2131752393, null));
            this.actionBar.setActionBarMenuOnItemClick(r8Var);
        }
        r69 r69Var = new r69(2131624237, gl.M(28.0f), gl.M(28.0f), true, null);
        this.L = r69Var;
        r69Var.h = true;
        if (!this.K) {
            r69Var.K(0);
            this.L.H(0);
        } else {
            r69Var.H(35);
            this.L.K(36);
        }
        this.L.a0 = true;
        int v0 = ctb.v0(ctb.J9, this.resourceProvider);
        this.L.L(v0, "Sunny");
        this.L.L(v0, "Path 6");
        this.L.L(v0, "Path");
        this.L.L(v0, "Path 5");
        kqa kqaVar2 = this.simpleActionBar;
        if (kqaVar2 != null) {
            qqa F2 = kqaVar2.F();
            r69 r69Var2 = this.L;
            F2.getClass();
            d = F2.b(1, 0, null, r69Var2, gl.M(48.0f), null);
        } else {
            d = this.actionBar.x().d(1, this.L);
        }
        this.M = d;
        FrameLayout frameLayout = new FrameLayout(context);
        i1();
        A0();
        if (!this.d) {
            setHasOwnBackground(true);
            this.N.setSectionsDrawBackground(true);
        } else {
            this.N.setBackgroundColor(getThemedColor(ctb.a7));
        }
        tb9 tb9Var = this.N;
        xh1 xh1Var = new xh1(this);
        this.O = xh1Var;
        tb9Var.setAdapter(xh1Var);
        new s85(3);
        this.N.setLayoutManager(new b86());
        tb9 tb9Var2 = this.N;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(tb9Var2, uxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.N.setOnItemClickListener(new l0(this, N0, (byte) 5));
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.N.setItemAnimator(fd3Var);
        o51 o51Var = new o51(this.resourceProvider, context, true);
        o51Var.setRoundRadius(24);
        this.Q = o51Var;
        o51Var.i(ve6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new f91(this, (byte) 7));
        d1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            aub.h(ctb.a7, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, uxe.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, uxe.e(-1, 68, 80));
        setBulletinDelegate(new fy(this, (byte) 5));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public void d1(boolean z) {
        if (this.Q != null && this.c != null) {
            int Y0 = Y0();
            if (this.b >= Y0) {
                this.Q.g(null, z);
                return;
            }
            if (this.J == null) {
                this.J = new SpannableStringBuilder("l");
                zn2 zn2Var = new zn2(2131231983, 0);
                zn2Var.n = 1;
                this.J.setSpan(zn2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) ve6.G(Y0, "BoostLevelRequired", new Object[0]));
            this.Q.g(spannableStringBuilder, z);
        }
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.q3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                c1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == nr7.W2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().G0().a(j, new oh1(this, (byte) 2));
            }
        } else if (i == nr7.y1 && j == ((Long) objArr[0]).longValue()) {
            xn5 xn5Var = this.parentLayout;
            if (xn5Var != null && xn5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public void f1(boolean z) {
        int themedColor;
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            kqaVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(ctb.A8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(ctb.v8);
            }
            aVar2.L(i, false);
            this.actionBar.K(getThemedColor(ctb.t8), false);
        }
        if (!z) {
            this.O.f();
            gl.e0(this.N, new mm0(this));
            if (this.d) {
                this.P.setBackgroundColor(getThemedColor(ctb.a7));
            }
            this.Q.updateColors();
            setNavigationBarColor(getNavigationBarColor());
        }
    }

    public final void g1(boolean z) {
        a87 messageObject;
        View B0 = B0(this.T);
        View B02 = B0(this.U ? 1 : 0);
        View B03 = B0(this.V);
        View B04 = B0(this.X);
        if (B0 instanceof vvb) {
            vvb vvbVar = (vvb) B0;
            yc2[] cells = vvbVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                yc2 yc2Var = cells[i];
                if (yc2Var != null && (messageObject = yc2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = dr8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            vvbVar.setOverrideBackground(e);
        }
        if (B02 instanceof m88) {
            ((m88) B02).a(this.f, z);
        } else if (B02 instanceof bi1) {
            ((bi1) B02).a(this.f, z);
        }
        if (B03 instanceof yh1) {
            yh1 yh1Var = (yh1) B03;
            yh1Var.a(this.currentAccount, this.f, true);
            yh1Var.c(this.n, false, z);
        }
        if (B04 instanceof ii1) {
            ii1 ii1Var = (ii1) B04;
            String h = dg2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            ii1Var.a(h, z);
            ii1Var.setGalleryWallpaper(this.H);
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.N;
        }
        return null;
    }

    public final void h1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View B0 = B0(this.a0);
        View B02 = B0(this.c0);
        View B03 = B0(this.d0);
        View B04 = B0(this.g0);
        View B05 = B0(this.i0);
        View B06 = B0(this.k0);
        if (B0 instanceof di1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                di1 di1Var = (di1) B0;
                ci1 ci1Var = di1Var.b;
                vf7 a = vf7.a(emojiStatus);
                ci1Var.c(a, true);
                di1Var.a.c(a, true);
                ci1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                di1 di1Var2 = (di1) B0;
                ci1 ci1Var2 = di1Var2.b;
                int i = this.s;
                ci1Var2.b(i, true);
                di1Var2.a.b(di1Var2.h.currentAccount, i, true);
                ci1Var2.d(this.x, false, true);
            }
            di1 di1Var3 = (di1) B0;
            ci1 ci1Var3 = di1Var3.b;
            ci1Var3.e(bh3.f(this.E), false, true);
            ci1Var3.a(this.f);
            di1Var3.updateColors();
        }
        if (B02 instanceof m88) {
            ((m88) B02).a(this.s, true);
        } else if (B02 instanceof bi1) {
            ((bi1) B02).a(this.f, true);
        }
        if (B03 instanceof yh1) {
            yh1 yh1Var = (yh1) B03;
            yh1Var.a(this.currentAccount, this.s, false);
            yh1Var.c(this.x, false, true);
        }
        if (B04 instanceof yh1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((yh1) B04).b(vf7.a(emojiStatus2));
            } else {
                ((yh1) B04).a(this.currentAccount, this.s, false);
            }
            ((yh1) B04).c(bh3.f(this.E), bh3.A(this.E), true);
        }
        boolean z = B05 instanceof yh1;
        long j = this.a;
        if (z) {
            yh1 yh1Var2 = (yh1) B05;
            yh1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                yh1Var2.c(G0(stickerSet2), false, false);
            } else {
                yh1Var2.c(0L, false, false);
            }
        }
        if (B06 instanceof yh1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                ((yh1) B06).d(F0(stickerSet));
            } else {
                ((yh1) B06).c(0L, false, false);
            }
        }
        i1();
    }

    public void i1() {
        xh1 xh1Var;
        xh1 xh1Var2;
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
            if (i >= 0 && (xh1Var2 = this.O) != null) {
                xh1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 >= 0) {
                z = true;
            }
            this.S = 11;
            this.f0 = 10;
            if (!z && (xh1Var = this.O) != null) {
                xh1Var.i(10);
                this.O.g(this.d0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.g0 = i2 + 1;
        this.S = i2 + 3;
        this.h0 = i2 + 2;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (T0() && this.b >= Y0()) {
            return false;
        }
        return true;
    }

    public final void j1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki1.j1():void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.b >= Y0() && T0()) {
            if (z) {
                b1();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public boolean onFragmentCreate() {
        getMediaDataController().a1();
        getNotificationCenter().b(this, nr7.W2);
        getNotificationCenter().b(this, nr7.q3);
        getNotificationCenter().b(this, nr7.y1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, nr7.W2);
        getNotificationCenter().n(this, nr7.q3);
        getNotificationCenter().n(this, nr7.y1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.P != null) {
            int M = gl.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.P.setLayoutParams(layoutParams);
            }
            if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
                this.P.setPadding(i, 0, i3, i4);
            }
            pg0.i(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), gl.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            y0();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        lt5 lt5Var = this.mSystemInsets;
        onInsets(lt5Var.a, lt5Var.b, lt5Var.c, lt5Var.d);
    }

    @Override
    public final void setResourceProvider(ysb ysbVar) {
        this.r0 = ysbVar;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public final void x0() {
        int themedColor;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        int i = -1;
        if (this.d && this.s != -1) {
            themedColor = -1;
        } else {
            themedColor = getThemedColor(ctb.A8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(ctb.v8);
        }
        aVar2.L(i, false);
    }

    public void y0() {
        x0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(ctb.s8));
        }
        tb9 tb9Var = this.N;
        if (tb9Var != null && this.d) {
            tb9Var.setBackgroundColor(getThemedColor(ctb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(ctb.a7));
        }
    }

    public final void z0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki1.z0():void");
    }

    public void Z0(int i) {
    }
}
