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
public class dj1 extends e implements ut7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public d99 L;
    public t7 M;
    public ce9 N;
    public qi1 O;
    public FrameLayout P;
    public g61 Q;
    public mi1 R;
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
    public ni1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public nvb r0;
    public int s;
    public final SparseIntArray s0;
    public final j87 t0;
    public final j87 u0;
    public final j87 v0;
    public long w;
    public final j87 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public dj1(long j) {
        super(null);
        boolean o = svb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(svb.w0(svb.d7, this.resourceProvider));
        this.x0 = a.b.getDrawable(2131232099).mutate();
        this.y0 = a.b.getDrawable(2131232185).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        qh7.s1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 14));
        this.resourceProvider = new cj1(this);
        this.t0 = new j87(0, false, false, this.resourceProvider);
        this.u0 = new j87(0, false, true, this.resourceProvider);
        this.v0 = new j87(0, true, false, this.resourceProvider);
        this.w0 = new j87(0, true, true, this.resourceProvider);
    }

    public static void f1(View view) {
        if (view instanceof ri1) {
            ((ri1) view).updateColors();
        } else if (view instanceof ksb) {
            ((ksb) view).updateColors();
        } else if (view instanceof ui1) {
            ((ui1) view).updateColors();
        } else if (view instanceof bj1) {
            ((bj1) view).updateColors();
        }
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj1.A0():void");
    }

    public void B0() {
        ce9 ce9Var = new ce9(getParentActivity(), this.resourceProvider);
        this.N = ce9Var;
        ce9Var.setSections(false);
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
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && ai3.a(this.y, this.E) && vg2.t(this.F, this.G)) {
            return false;
        }
        return true;
    }

    public boolean V0() {
        return false;
    }

    public final void W0(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj1.W0(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void X0(defpackage.di1 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj1.X0(di1):void");
    }

    public final void Y0() {
        nvb nvbVar = this.resourceProvider;
        if (nvbVar instanceof cj1) {
            dj1 dj1Var = ((cj1) nvbVar).a;
            dj1Var.K = !dj1Var.K;
            dj1Var.k1();
            dj1Var.g1(false);
        } else {
            this.K = !this.K;
            k1();
        }
        b1(this.K, true);
        g1(false);
        svb.Cm++;
    }

    public final int Z0() {
        gh7 d;
        gh7 gh7Var = null;
        int i = 0;
        if (this.e != this.f) {
            hh7 hh7Var = getMessagesController().H3;
            if (hh7Var == null) {
                d = null;
            } else {
                d = hh7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().n4.g2.f());
        }
        if (this.r != this.s) {
            hh7 hh7Var2 = getMessagesController().I3;
            if (hh7Var2 != null) {
                gh7Var = hh7Var2.d(this.s);
            }
            if (gh7Var != null) {
                i = Math.max(i, gh7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, N0());
        }
        if (!ai3.a(this.y, this.E)) {
            i = Math.max(i, J0());
        }
        if (!vg2.t(this.F, this.G)) {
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
                d99 d99Var = this.L;
                if (z) {
                    i2 = d99Var.e[0];
                }
                d99Var.L(i2);
                d99 d99Var2 = this.L;
                if (d99Var2 != null) {
                    d99Var2.start();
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
        String M0 = fg6.M0(2131752393, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131752392, null);
        alertDialog$Builder.g(fg6.M0(2131751327, null), new td(this) {
            public final dj1 b;

            {
                this.b = this;
            }

            @Override
            public final void r(wd wdVar2, int i) {
                byte b = r2;
                dj1 dj1Var = this.b;
                switch (b) {
                    case 0:
                        dj1Var.finishFragment();
                        return;
                    default:
                        dj1Var.A0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(fg6.M0(2131754201, null), new td(this) {
            public final dj1 b;

            {
                this.b = this;
            }

            @Override
            public final void r(wd wdVar2, int i) {
                byte b = r2;
                dj1 dj1Var = this.b;
                switch (b) {
                    case 0:
                        dj1Var.finishFragment();
                        return;
                    default:
                        dj1Var.A0();
                        return;
                }
            }
        });
        showDialog(wdVar);
        qwb.X((TextView) wdVar.f(-2), svb.q7, getResourceProvider());
    }

    @Override
    public View createView(Context context) {
        t7 d;
        float f;
        qh7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = se2.F(M0);
            this.f = F;
            this.e = F;
            long G = se2.G(M0);
            this.n = G;
            this.h = G;
            int I = se2.I(M0);
            this.s = I;
            this.r = I;
            long J = se2.J(M0);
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
            String h = vg2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        t8 t8Var = new t8(this, (byte) 21);
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.setBackButtonImage(2131231246);
            this.simpleActionBar.setTitle(fg6.M0(2131752394, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(t8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setTitle(fg6.M0(2131752394, null));
            this.actionBar.setActionBarMenuOnItemClick(t8Var);
        }
        d99 d99Var = new d99(2131624238, ul.M(28.0f), ul.M(28.0f), true, null);
        this.L = d99Var;
        d99Var.h = true;
        if (!this.K) {
            d99Var.L(0);
            this.L.I(0);
        } else {
            d99Var.I(35);
            this.L.L(36);
        }
        this.L.a0 = true;
        int w0 = svb.w0(svb.J9, this.resourceProvider);
        this.L.M(w0, "Sunny");
        this.L.M(w0, "Path 6");
        this.L.M(w0, "Path");
        this.L.M(w0, "Path 5");
        ata ataVar2 = this.simpleActionBar;
        if (ataVar2 != null) {
            gta D = ataVar2.D();
            d99 d99Var2 = this.L;
            D.getClass();
            d = D.b(1, 0, null, d99Var2, ul.M(48.0f), null);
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
            this.N.setBackgroundColor(getThemedColor(svb.a7));
        }
        ce9 ce9Var = this.N;
        qi1 qi1Var = new qi1(this);
        this.O = qi1Var;
        ce9Var.setAdapter(qi1Var);
        new ba5(3);
        this.N.setLayoutManager(new l96());
        ce9 ce9Var2 = this.N;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(ce9Var2, n0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.N.setOnItemClickListener(new l0(this, N0, (byte) 5));
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        this.N.setItemAnimator(ee3Var);
        g61 g61Var = new g61(this.resourceProvider, context, true);
        g61Var.setRoundRadius(24);
        this.Q = g61Var;
        g61Var.i(fg6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new x91(this, (byte) 7));
        e1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            qwb.h(svb.a7, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, n0f.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, n0f.e(-1, 68, 80));
        setBulletinDelegate(new yy(this, (byte) 5));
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
            qi1 qi1Var = this.O;
            if (qi1Var != null) {
                qi1Var.f();
            }
            e1(true);
        }
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.s3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                d1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == yt7.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().G0().a(j, new hi1(this, (byte) 2));
            }
        } else if (i == yt7.A1 && j == ((Long) objArr[0]).longValue()) {
            fp5 fp5Var = this.parentLayout;
            if (fp5Var != null && fp5Var.getLastFragment() == this) {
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
                ro2 ro2Var = new ro2(2131231983, 0);
                ro2Var.n = 1;
                this.J.setSpan(ro2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) fg6.G(Z0, "BoostLevelRequired", new Object[0]));
            this.Q.g(spannableStringBuilder, z);
        }
    }

    public void g1(boolean z) {
        int themedColor;
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(svb.A8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(svb.v8);
            }
            aVar2.L(i, false);
            this.actionBar.K(getThemedColor(svb.t8), false);
        }
        if (!z) {
            this.O.f();
            ul.e0(this.N, new en0(this));
            if (this.d) {
                this.P.setBackgroundColor(getThemedColor(svb.a7));
            }
            this.Q.updateColors();
            setNavigationBarColor(getNavigationBarColor());
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.N;
        }
        return null;
    }

    public final void h1(boolean z) {
        k97 messageObject;
        View C0 = C0(this.T);
        View C02 = C0(this.U ? 1 : 0);
        View C03 = C0(this.V);
        View C04 = C0(this.X);
        if (C0 instanceof myb) {
            myb mybVar = (myb) C0;
            qd2[] cells = mybVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                qd2 qd2Var = cells[i];
                if (qd2Var != null && (messageObject = qd2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = jt8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            mybVar.setOverrideBackground(e);
        }
        if (C02 instanceof sa8) {
            ((sa8) C02).a(this.f, z);
        } else if (C02 instanceof ui1) {
            ((ui1) C02).a(this.f, z);
        }
        if (C03 instanceof ri1) {
            ri1 ri1Var = (ri1) C03;
            ri1Var.a(this.currentAccount, this.f, true);
            ri1Var.c(this.n, false, z);
        }
        if (C04 instanceof bj1) {
            bj1 bj1Var = (bj1) C04;
            String h = vg2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            bj1Var.a(h, z);
            bj1Var.setGalleryWallpaper(this.H);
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
        if (C0 instanceof wi1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                wi1 wi1Var = (wi1) C0;
                vi1 vi1Var = wi1Var.b;
                gh7 a = gh7.a(emojiStatus);
                vi1Var.c(a, true);
                wi1Var.a.c(a, true);
                vi1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                wi1 wi1Var2 = (wi1) C0;
                vi1 vi1Var2 = wi1Var2.b;
                int i = this.s;
                vi1Var2.b(i, true);
                wi1Var2.a.b(wi1Var2.h.currentAccount, i, true);
                vi1Var2.d(this.x, false, true);
            }
            wi1 wi1Var3 = (wi1) C0;
            vi1 vi1Var3 = wi1Var3.b;
            vi1Var3.e(ai3.f(this.E), false, true);
            vi1Var3.a(this.f);
            wi1Var3.updateColors();
        }
        if (C02 instanceof sa8) {
            ((sa8) C02).a(this.s, true);
        } else if (C02 instanceof ui1) {
            ((ui1) C02).a(this.f, true);
        }
        if (C03 instanceof ri1) {
            ri1 ri1Var = (ri1) C03;
            ri1Var.a(this.currentAccount, this.s, false);
            ri1Var.c(this.x, false, true);
        }
        if (C04 instanceof ri1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((ri1) C04).b(gh7.a(emojiStatus2));
            } else {
                ((ri1) C04).a(this.currentAccount, this.s, false);
            }
            ((ri1) C04).c(ai3.f(this.E), ai3.A(this.E), true);
        }
        boolean z = C05 instanceof ri1;
        long j = this.a;
        if (z) {
            ri1 ri1Var2 = (ri1) C05;
            ri1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                ri1Var2.c(H0(stickerSet2), false, false);
            } else {
                ri1Var2.c(0L, false, false);
            }
        }
        if (C06 instanceof ri1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                ((ri1) C06).d(G0(stickerSet));
            } else {
                ((ri1) C06).c(0L, false, false);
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
        qi1 qi1Var;
        qi1 qi1Var2;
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
            if (i >= 0 && (qi1Var2 = this.O) != null) {
                qi1Var2.r(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 >= 0) {
                z = true;
            }
            this.S = 11;
            this.f0 = 10;
            if (!z && (qi1Var = this.O) != null) {
                qi1Var.i(10);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj1.k1():void");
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
        getNotificationCenter().b(this, yt7.Y2);
        getNotificationCenter().b(this, yt7.s3);
        getNotificationCenter().b(this, yt7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.Y2);
        getNotificationCenter().n(this, yt7.s3);
        getNotificationCenter().n(this, yt7.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.P != null) {
            int M = ul.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.P.setLayoutParams(layoutParams);
            }
            if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
                this.P.setPadding(i, 0, i3, i4);
            }
            hh0.i(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), ul.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            z0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        uu5 uu5Var = this.mSystemInsets;
        onInsets(uu5Var.a, uu5Var.b, uu5Var.c, uu5Var.d);
    }

    @Override
    public final void setResourceProvider(nvb nvbVar) {
        this.r0 = nvbVar;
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
            themedColor = getThemedColor(svb.A8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(svb.v8);
        }
        aVar2.L(i, false);
    }

    public void z0() {
        y0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(svb.s8));
        }
        ce9 ce9Var = this.N;
        if (ce9Var != null && this.d) {
            ce9Var.setBackgroundColor(getThemedColor(svb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(svb.a7));
        }
    }

    public void a1(int i) {
    }
}
