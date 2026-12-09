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
public class hj1 extends e implements zu7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public ia9 L;
    public t7 M;
    public hf9 N;
    public ui1 O;
    public FrameLayout P;
    public l61 Q;
    public qi1 R;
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
    public ri1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public iwb r0;
    public int s;
    public final SparseIntArray s0;
    public final n97 t0;
    public final n97 u0;
    public final n97 v0;
    public long w;
    public final n97 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public hj1(long j) {
        super(null);
        boolean o = nwb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(nwb.w0(nwb.d7, this.resourceProvider));
        this.x0 = a.b.getDrawable(2131232101).mutate();
        this.y0 = a.b.getDrawable(2131232187).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        xi7.s1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 15));
        this.resourceProvider = new gj1(this);
        this.t0 = new n97(0, false, false, this.resourceProvider);
        this.u0 = new n97(0, false, true, this.resourceProvider);
        this.v0 = new n97(0, true, false, this.resourceProvider);
        this.w0 = new n97(0, true, true, this.resourceProvider);
    }

    public static void f1(View view) {
        if (view instanceof vi1) {
            ((vi1) view).updateColors();
        } else if (view instanceof gtb) {
            ((gtb) view).updateColors();
        } else if (view instanceof yi1) {
            ((yi1) view).updateColors();
        } else if (view instanceof fj1) {
            ((fj1) view).updateColors();
        }
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj1.A0():void");
    }

    public void B0() {
        hf9 hf9Var = new hf9(getParentActivity(), this.resourceProvider);
        this.N = hf9Var;
        hf9Var.setSections(false);
    }

    public final View C0(int i) {
        for (int i2 = 0; i2 < this.N.getChildCount(); i2++) {
            View childAt = this.N.getChildAt(i2);
            this.N.getClass();
            if (RecyclerView.S(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int D0() {
        return getMessagesController().n4.r2.f();
    }

    public int E0() {
        return 0;
    }

    public int F0() {
        return 0;
    }

    public final TLRPC.Document G0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0);
            }
        }
        return null;
    }

    public final long H0(TLRPC.StickerSet stickerSet) {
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

    public int I0() {
        return 2131752377;
    }

    public int J0() {
        return getMessagesController().n4.i2.f();
    }

    public int K0() {
        return 2131752378;
    }

    public int L0() {
        return 0;
    }

    public int M0() {
        return 3;
    }

    public int N0() {
        return getMessagesController().n4.h2.f();
    }

    public int O0() {
        return 2131752283;
    }

    public int P0() {
        return 0;
    }

    public int Q0() {
        return 0;
    }

    public int R0() {
        return 2131752221;
    }

    public int S0() {
        return getMessagesController().n4.q2.f();
    }

    public int T0() {
        return 2131752222;
    }

    public final boolean U0() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && gi3.a(this.y, this.E) && zg2.t(this.F, this.G)) {
            return false;
        }
        return true;
    }

    public boolean V0() {
        return false;
    }

    public final void W0(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj1.W0(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void X0(defpackage.hi1 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj1.X0(hi1):void");
    }

    public final void Y0() {
        iwb iwbVar = this.resourceProvider;
        if (iwbVar instanceof gj1) {
            hj1 hj1Var = ((gj1) iwbVar).a;
            hj1Var.K = !hj1Var.K;
            hj1Var.k1();
            hj1Var.g1(false);
        } else {
            this.K = !this.K;
            k1();
        }
        b1(this.K, true);
        g1(false);
        nwb.Cm++;
    }

    public final int Z0() {
        ni7 d;
        ni7 ni7Var = null;
        int i = 0;
        if (this.e != this.f) {
            oi7 oi7Var = getMessagesController().H3;
            if (oi7Var == null) {
                d = null;
            } else {
                d = oi7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().n4.g2.f());
        }
        if (this.r != this.s) {
            oi7 oi7Var2 = getMessagesController().I3;
            if (oi7Var2 != null) {
                ni7Var = oi7Var2.d(this.s);
            }
            if (ni7Var != null) {
                i = Math.max(i, ni7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, N0());
        }
        if (!gi3.a(this.y, this.E)) {
            i = Math.max(i, J0());
        }
        if (!zg2.t(this.F, this.G)) {
            return Math.max(i, S0());
        }
        return i;
    }

    public final void b1(boolean z, boolean z2) {
        int i;
        if (this.q0 != z) {
            this.q0 = z;
            int i2 = 0;
            if (z2) {
                ia9 ia9Var = this.L;
                if (z) {
                    i2 = ia9Var.e[0];
                }
                ia9Var.L(i2);
                ia9 ia9Var2 = this.L;
                if (ia9Var2 != null) {
                    ia9Var2.start();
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

    public final void c1() {
        if (getVisibleDialog() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = kh6.M0(2131752393, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131752392, null);
        alertDialog$Builder.g(kh6.M0(2131751327, null), new vd(this) {
            public final hj1 b;

            {
                this.b = this;
            }

            @Override
            public final void m(de deVar2, int i) {
                byte b = r2;
                hj1 hj1Var = this.b;
                switch (b) {
                    case 0:
                        hj1Var.finishFragment();
                        return;
                    default:
                        hj1Var.A0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(kh6.M0(2131754201, null), new vd(this) {
            public final hj1 b;

            {
                this.b = this;
            }

            @Override
            public final void m(de deVar2, int i) {
                byte b = r2;
                hj1 hj1Var = this.b;
                switch (b) {
                    case 0:
                        hj1Var.finishFragment();
                        return;
                    default:
                        hj1Var.A0();
                        return;
                }
            }
        });
        showDialog(deVar);
        lxb.X((TextView) deVar.d(-2), nwb.q7, getResourceProvider());
    }

    @Override
    public View createView(Context context) {
        t7 d;
        float f;
        xi7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = we2.F(M0);
            this.f = F;
            this.e = F;
            long G = we2.G(M0);
            this.n = G;
            this.h = G;
            int I = we2.I(M0);
            this.s = I;
            this.r = I;
            long J = we2.J(M0);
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
            String h = zg2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        t8 t8Var = new t8(this, (byte) 21);
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.setBackButtonImage(2131231246);
            this.simpleActionBar.setTitle(kh6.M0(2131752394, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(t8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setTitle(kh6.M0(2131752394, null));
            this.actionBar.setActionBarMenuOnItemClick(t8Var);
        }
        ia9 ia9Var = new ia9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
        this.L = ia9Var;
        ia9Var.h = true;
        if (!this.K) {
            ia9Var.L(0);
            this.L.I(0);
        } else {
            ia9Var.I(35);
            this.L.L(36);
        }
        this.L.a0 = true;
        int w0 = nwb.w0(nwb.J9, this.resourceProvider);
        this.L.M(w0, "Sunny");
        this.L.M(w0, "Path 6");
        this.L.M(w0, "Path");
        this.L.M(w0, "Path 5");
        xta xtaVar2 = this.simpleActionBar;
        if (xtaVar2 != null) {
            dua E = xtaVar2.E();
            ia9 ia9Var2 = this.L;
            E.getClass();
            d = E.b(1, 0, null, ia9Var2, bm.M(48.0f), null);
        } else {
            d = this.actionBar.x().d(1, this.L);
        }
        this.M = d;
        FrameLayout frameLayout = new FrameLayout(context);
        j1();
        B0();
        if (!this.d) {
            setHasOwnBackground(true);
            this.N.setSectionsDrawBackground(true);
        } else {
            this.N.setBackgroundColor(getThemedColor(nwb.a7));
        }
        hf9 hf9Var = this.N;
        ui1 ui1Var = new ui1(this);
        this.O = ui1Var;
        hf9Var.setAdapter(ui1Var);
        new gb5(3);
        this.N.setLayoutManager(new ra6());
        hf9 hf9Var2 = this.N;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(hf9Var2, k1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.N.setOnItemClickListener(new l0(this, N0, (byte) 5));
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.N.setItemAnimator(je3Var);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        l61Var.setRoundRadius(24);
        this.Q = l61Var;
        l61Var.i(kh6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new u81(this, (byte) 8));
        e1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            lxb.h(nwb.a7, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, k1f.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, k1f.e(-1, 68, 80));
        setBulletinDelegate(new ez(this, (byte) 5));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (M0 != null) {
                M0.level = i;
            }
            ui1 ui1Var = this.O;
            if (ui1Var != null) {
                ui1Var.f();
            }
            e1(true);
        }
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.s3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                d1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == dv7.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().G0().a(j, new li1(this, (byte) 2));
            }
        } else if (i == dv7.A1 && j == ((Long) objArr[0]).longValue()) {
            jq5 jq5Var = this.parentLayout;
            if (jq5Var != null && jq5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public void e1(boolean z) {
        if (this.Q != null && this.c != null) {
            int Z0 = Z0();
            if (this.b >= Z0) {
                this.Q.g(null, z);
                return;
            }
            if (this.J == null) {
                this.J = new SpannableStringBuilder("l");
                wo2 wo2Var = new wo2(2131231985, 0);
                wo2Var.n = 1;
                this.J.setSpan(wo2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) kh6.G(Z0, "BoostLevelRequired", new Object[0]));
            this.Q.g(spannableStringBuilder, z);
        }
    }

    public void g1(boolean z) {
        int themedColor;
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(nwb.A8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(nwb.v8);
            }
            aVar2.L(i, false);
            this.actionBar.K(getThemedColor(nwb.t8), false);
        }
        if (!z) {
            this.O.f();
            bm.e0(this.N, new jn0(this));
            if (this.d) {
                this.P.setBackgroundColor(getThemedColor(nwb.a7));
            }
            this.Q.updateColors();
            setNavigationBarColor(getNavigationBarColor());
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.N;
        }
        return null;
    }

    public final void h1(boolean z) {
        pa7 messageObject;
        View C0 = C0(this.T);
        View C02 = C0(this.U ? 1 : 0);
        View C03 = C0(this.V);
        View C04 = C0(this.X);
        if (C0 instanceof gzb) {
            gzb gzbVar = (gzb) C0;
            vd2[] cells = gzbVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                vd2 vd2Var = cells[i];
                if (vd2Var != null && (messageObject = vd2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = pu8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            gzbVar.setOverrideBackground(e);
        }
        if (C02 instanceof xb8) {
            ((xb8) C02).a(this.f, z);
        } else if (C02 instanceof yi1) {
            ((yi1) C02).a(this.f, z);
        }
        if (C03 instanceof vi1) {
            vi1 vi1Var = (vi1) C03;
            vi1Var.a(this.currentAccount, this.f, true);
            vi1Var.c(this.n, false, z);
        }
        if (C04 instanceof fj1) {
            fj1 fj1Var = (fj1) C04;
            String h = zg2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            fj1Var.a(h, z);
            fj1Var.setGalleryWallpaper(this.H);
        }
    }

    public final void i1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View C0 = C0(this.a0);
        View C02 = C0(this.c0);
        View C03 = C0(this.d0);
        View C04 = C0(this.g0);
        View C05 = C0(this.i0);
        View C06 = C0(this.k0);
        if (C0 instanceof aj1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                aj1 aj1Var = (aj1) C0;
                zi1 zi1Var = aj1Var.b;
                ni7 a = ni7.a(emojiStatus);
                zi1Var.c(a, true);
                aj1Var.a.c(a, true);
                zi1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                aj1 aj1Var2 = (aj1) C0;
                zi1 zi1Var2 = aj1Var2.b;
                int i = this.s;
                zi1Var2.b(i, true);
                aj1Var2.a.b(aj1Var2.h.currentAccount, i, true);
                zi1Var2.d(this.x, false, true);
            }
            aj1 aj1Var3 = (aj1) C0;
            zi1 zi1Var3 = aj1Var3.b;
            zi1Var3.e(gi3.f(this.E), false, true);
            zi1Var3.a(this.f);
            aj1Var3.updateColors();
        }
        if (C02 instanceof xb8) {
            ((xb8) C02).a(this.s, true);
        } else if (C02 instanceof yi1) {
            ((yi1) C02).a(this.f, true);
        }
        if (C03 instanceof vi1) {
            vi1 vi1Var = (vi1) C03;
            vi1Var.a(this.currentAccount, this.s, false);
            vi1Var.c(this.x, false, true);
        }
        if (C04 instanceof vi1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((vi1) C04).b(ni7.a(emojiStatus2));
            } else {
                ((vi1) C04).a(this.currentAccount, this.s, false);
            }
            ((vi1) C04).c(gi3.f(this.E), gi3.A(this.E), true);
        }
        boolean z = C05 instanceof vi1;
        long j = this.a;
        if (z) {
            vi1 vi1Var2 = (vi1) C05;
            vi1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                vi1Var2.c(H0(stickerSet2), false, false);
            } else {
                vi1Var2.c(0L, false, false);
            }
        }
        if (C06 instanceof vi1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                ((vi1) C06).d(G0(stickerSet));
            } else {
                ((vi1) C06).c(0L, false, false);
            }
        }
        j1();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (U0() && this.b >= Z0()) {
            return false;
        }
        return true;
    }

    public void j1() {
        ui1 ui1Var;
        ui1 ui1Var2;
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
            if (i >= 0 && (ui1Var2 = this.O) != null) {
                ui1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 >= 0) {
                z = true;
            }
            this.S = 11;
            this.f0 = 10;
            if (!z && (ui1Var = this.O) != null) {
                ui1Var.i(10);
                this.O.g(this.d0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.g0 = i2 + 1;
        this.S = i2 + 3;
        this.h0 = i2 + 2;
    }

    public final void k1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj1.k1():void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.b >= Z0() && U0()) {
            if (z) {
                c1();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public boolean onFragmentCreate() {
        getMediaDataController().a1();
        getNotificationCenter().b(this, dv7.Y2);
        getNotificationCenter().b(this, dv7.s3);
        getNotificationCenter().b(this, dv7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.Y2);
        getNotificationCenter().n(this, dv7.s3);
        getNotificationCenter().n(this, dv7.A1);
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
            nh0.i(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), bm.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            z0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        yv5 yv5Var = this.mSystemInsets;
        onInsets(yv5Var.a, yv5Var.b, yv5Var.c, yv5Var.d);
    }

    @Override
    public final void setResourceProvider(iwb iwbVar) {
        this.r0 = iwbVar;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public final void y0() {
        int themedColor;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        int i = -1;
        if (this.d && this.s != -1) {
            themedColor = -1;
        } else {
            themedColor = getThemedColor(nwb.A8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(nwb.v8);
        }
        aVar2.L(i, false);
    }

    public void z0() {
        y0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(nwb.s8));
        }
        hf9 hf9Var = this.N;
        if (hf9Var != null && this.d) {
            hf9Var.setBackgroundColor(getThemedColor(nwb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(nwb.a7));
        }
    }

    public void a1(int i) {
    }
}
