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
public class fj1 extends e implements nu7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public z99 L;
    public t7 M;
    public ye9 N;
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
    public ewb r0;
    public int s;
    public final SparseIntArray s0;
    public final b97 t0;
    public final b97 u0;
    public final b97 v0;
    public long w;
    public final b97 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public fj1(long j) {
        super(null);
        boolean o = jwb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(jwb.w0(jwb.d7, this.resourceProvider));
        this.x0 = a.b.getDrawable(2131232101).mutate();
        this.y0 = a.b.getDrawable(2131232187).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        li7.s1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 15));
        this.resourceProvider = new ej1(this);
        this.t0 = new b97(0, false, false, this.resourceProvider);
        this.u0 = new b97(0, false, true, this.resourceProvider);
        this.v0 = new b97(0, true, false, this.resourceProvider);
        this.w0 = new b97(0, true, true, this.resourceProvider);
    }

    public static void g1(View view) {
        if (view instanceof ti1) {
            ((ti1) view).updateColors();
        } else if (view instanceof btb) {
            ((btb) view).updateColors();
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
            aVar.setBackgroundColor(getThemedColor(jwb.s8));
        }
        ye9 ye9Var = this.N;
        if (ye9Var != null && this.d) {
            ye9Var.setBackgroundColor(getThemedColor(jwb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(jwb.a7));
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj1.B0():void");
    }

    public void C0() {
        ye9 ye9Var = new ye9(getParentActivity(), this.resourceProvider);
        this.N = ye9Var;
        ye9Var.setSections(false);
    }

    public final View D0(int i) {
        for (int i2 = 0; i2 < this.N.getChildCount(); i2++) {
            View childAt = this.N.getChildAt(i2);
            this.N.getClass();
            if (RecyclerView.S(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int E0() {
        return getMessagesController().n4.q2.f();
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
        return getMessagesController().n4.h2.f();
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
        return getMessagesController().n4.g2.f();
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
        return getMessagesController().n4.p2.f();
    }

    public int U0() {
        return 2131752223;
    }

    public final boolean V0() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && fi3.a(this.y, this.E) && yg2.t(this.F, this.G)) {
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
        ewb ewbVar = this.resourceProvider;
        if (ewbVar instanceof ej1) {
            fj1 fj1Var = ((ej1) ewbVar).a;
            fj1Var.K = !fj1Var.K;
            fj1Var.l1();
            fj1Var.h1(false);
        } else {
            this.K = !this.K;
            l1();
        }
        c1(this.K, true);
        h1(false);
        jwb.Cm++;
    }

    public final int a1() {
        ai7 d;
        ai7 ai7Var = null;
        int i = 0;
        if (this.e != this.f) {
            bi7 bi7Var = getMessagesController().H3;
            if (bi7Var == null) {
                d = null;
            } else {
                d = bi7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().n4.f2.f());
        }
        if (this.r != this.s) {
            bi7 bi7Var2 = getMessagesController().I3;
            if (bi7Var2 != null) {
                ai7Var = bi7Var2.d(this.s);
            }
            if (ai7Var != null) {
                i = Math.max(i, ai7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, O0());
        }
        if (!fi3.a(this.y, this.E)) {
            i = Math.max(i, K0());
        }
        if (!yg2.t(this.F, this.G)) {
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
                z99 z99Var = this.L;
                if (z) {
                    i2 = z99Var.e[0];
                }
                z99Var.L(i2);
                z99 z99Var2 = this.L;
                if (z99Var2 != null) {
                    z99Var2.start();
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
        li7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = ve2.F(M0);
            this.f = F;
            this.e = F;
            long G = ve2.G(M0);
            this.n = G;
            this.h = G;
            int I = ve2.I(M0);
            this.s = I;
            this.r = I;
            long J = ve2.J(M0);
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
            String h = yg2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        t8 t8Var = new t8(this, (byte) 22);
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            qtaVar.setBackButtonImage(2131231246);
            this.simpleActionBar.setTitle(jh6.M0(2131752395, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(t8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setTitle(jh6.M0(2131752395, null));
            this.actionBar.setActionBarMenuOnItemClick(t8Var);
        }
        z99 z99Var = new z99(2131624238, am.M(28.0f), am.M(28.0f), true, null);
        this.L = z99Var;
        z99Var.h = true;
        if (!this.K) {
            z99Var.L(0);
            this.L.I(0);
        } else {
            z99Var.I(35);
            this.L.L(36);
        }
        this.L.a0 = true;
        int w0 = jwb.w0(jwb.J9, this.resourceProvider);
        this.L.M(w0, "Sunny");
        this.L.M(w0, "Path 6");
        this.L.M(w0, "Path");
        this.L.M(w0, "Path 5");
        qta qtaVar2 = this.simpleActionBar;
        if (qtaVar2 != null) {
            wta D = qtaVar2.D();
            z99 z99Var2 = this.L;
            D.getClass();
            c = D.b(1, 0, null, z99Var2, am.M(48.0f), null);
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
            this.N.setBackgroundColor(getThemedColor(jwb.a7));
        }
        ye9 ye9Var = this.N;
        si1 si1Var = new si1(this);
        this.O = si1Var;
        ye9Var.setAdapter(si1Var);
        new gb5(3);
        this.N.setLayoutManager(new pa6());
        ye9 ye9Var2 = this.N;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(ye9Var2, b1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.N.setOnItemClickListener(new l0(this, N0, (byte) 5));
        he3 he3Var = new he3();
        he3Var.n(350L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        this.N.setItemAnimator(he3Var);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        l61Var.setRoundRadius(24);
        this.Q = l61Var;
        l61Var.i(jh6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new u81(this, (byte) 8));
        f1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            hxb.h(jwb.a7, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, b1f.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, b1f.e(-1, 68, 80));
        setBulletinDelegate(new cz(this, (byte) 5));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d1() {
        if (getVisibleDialog() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = jh6.M0(2131752394, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752393, null);
        alertDialog$Builder.g(jh6.M0(2131751328, null), new ud(this) {
            public final fj1 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ce ceVar2, int i) {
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
        alertDialog$Builder.j(jh6.M0(2131754201, null), new ud(this) {
            public final fj1 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ce ceVar2, int i) {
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
        showDialog(ceVar);
        hxb.X((TextView) ceVar.d(-2), jwb.q7, getResourceProvider());
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.s3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                e1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == ru7.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().G0().a(j, new ji1(this, (byte) 2));
            }
        } else if (i == ru7.A1 && j == ((Long) objArr[0]).longValue()) {
            iq5 iq5Var = this.parentLayout;
            if (iq5Var != null && iq5Var.getLastFragment() == this) {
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
                wo2 wo2Var = new wo2(2131231985, 0);
                wo2Var.n = 1;
                this.J.setSpan(wo2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) jh6.G(a1, "BoostLevelRequired", new Object[0]));
            this.Q.g(spannableStringBuilder, z);
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.N;
        }
        return null;
    }

    public void h1(boolean z) {
        int themedColor;
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            qtaVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(jwb.A8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(jwb.v8);
            }
            aVar2.L(i, false);
            this.actionBar.K(getThemedColor(jwb.t8), false);
        }
        if (!z) {
            this.O.f();
            am.e0(this.N, new jn0(this));
            if (this.d) {
                this.P.setBackgroundColor(getThemedColor(jwb.a7));
            }
            this.Q.updateColors();
            setNavigationBarColor(getNavigationBarColor());
        }
    }

    public final void i1(boolean z) {
        ca7 messageObject;
        View D0 = D0(this.T);
        View D02 = D0(this.U ? 1 : 0);
        View D03 = D0(this.V);
        View D04 = D0(this.X);
        if (D0 instanceof czb) {
            czb czbVar = (czb) D0;
            td2[] cells = czbVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                td2 td2Var = cells[i];
                if (td2Var != null && (messageObject = td2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = gu8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            czbVar.setOverrideBackground(e);
        }
        if (D02 instanceof ob8) {
            ((ob8) D02).a(this.f, z);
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
            String h = yg2.h(this.G);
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
                ai7 a = ai7.a(emojiStatus);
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
            xi1Var3.e(fi3.f(this.E), false, true);
            xi1Var3.a(this.f);
            yi1Var3.updateColors();
        }
        if (D02 instanceof ob8) {
            ((ob8) D02).a(this.s, true);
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
                ((ti1) D04).b(ai7.a(emojiStatus2));
            } else {
                ((ti1) D04).a(this.currentAccount, this.s, false);
            }
            ((ti1) D04).c(fi3.f(this.E), fi3.A(this.E), true);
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
                si1Var2.r(i);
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
        getMediaDataController().a1();
        getNotificationCenter().b(this, ru7.Y2);
        getNotificationCenter().b(this, ru7.s3);
        getNotificationCenter().b(this, ru7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.Y2);
        getNotificationCenter().n(this, ru7.s3);
        getNotificationCenter().n(this, ru7.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.P != null) {
            int M = am.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.P.setLayoutParams(layoutParams);
            }
            if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
                this.P.setPadding(i, 0, i3, i4);
            }
            oh0.i(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), am.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            A0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        xv5 xv5Var = this.mSystemInsets;
        onInsets(xv5Var.a, xv5Var.b, xv5Var.c, xv5Var.d);
    }

    @Override
    public final void setResourceProvider(ewb ewbVar) {
        this.r0 = ewbVar;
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
            themedColor = getThemedColor(jwb.A8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(jwb.v8);
        }
        aVar2.L(i, false);
    }

    public void b1(int i) {
    }
}
