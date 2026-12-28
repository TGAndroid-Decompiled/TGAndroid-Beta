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
public class jj1 extends e implements uv7 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public TLRPC.EmojiStatus H;
    public s1d I;
    public s1d J;
    public s1d K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public pa9 O;
    public r7 P;
    public kf9 Q;
    public wi1 R;
    public FrameLayout S;
    public v61 T;
    public si1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public ahd c;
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
    public ti1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public wie u0;
    public final SparseIntArray v0;
    public long w;
    public final x97 w0;
    public long x;
    public final x97 x0;
    public TLRPC.EmojiStatus y;
    public final x97 y0;
    public final x97 z0;

    public jj1(long j) {
        super(null);
        boolean o = aje.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(aje.u0(aje.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(2131232106).mutate();
        this.B0 = a.b.getDrawable(2131232192).mutate();
        this.a = j;
        tub O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            this.b = O0.level;
        }
        gj7.w1(this.currentAccount).I0().a(j, new x0(this, O0, (byte) 16));
        this.resourceProvider = new ij1(this);
        this.w0 = new x97(0, false, false, this.resourceProvider);
        this.x0 = new x97(0, false, true, this.resourceProvider);
        this.y0 = new x97(0, true, false, this.resourceProvider);
        this.z0 = new x97(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof xi1) {
            ((xi1) view).updateColors();
        } else if (view instanceof tfe) {
            ((tfe) view).updateColors();
        } else if (view instanceof aj1) {
            ((aj1) view).updateColors();
        } else if (view instanceof hj1) {
            ((hj1) view).updateColors();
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
            themedColor = getThemedColor(aje.u8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(aje.p8);
        }
        aVar2.M(i, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(aje.m8));
        }
        kf9 kf9Var = this.Q;
        if (kf9Var != null && this.d) {
            kf9Var.setBackgroundColor(getThemedColor(aje.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(aje.U6));
        }
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj1.I0():void");
    }

    public void J0() {
        kf9 kf9Var = new kf9(getParentActivity(), this.resourceProvider);
        this.Q = kf9Var;
        kf9Var.setSections(false);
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
        return getMessagesController().r4.w2.f();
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
        return getMessagesController().r4.n2.f();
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
        return getMessagesController().r4.m2.f();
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
        return getMessagesController().r4.v2.f();
    }

    public int b1() {
        return 2131752188;
    }

    public final boolean c1() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && fj3.a(this.y, this.H) && sg2.t(this.I, this.J)) {
            return false;
        }
        return true;
    }

    @Override
    public View createView(Context context) {
        r7 c;
        float f;
        gj7 messagesController = getMessagesController();
        long j = -this.a;
        tub O0 = messagesController.O0(Long.valueOf(j));
        if (O0 != null) {
            int F = pe2.F(O0);
            this.f = F;
            this.e = F;
            long G = pe2.G(O0);
            this.n = G;
            this.h = G;
            int I = pe2.I(O0);
            this.s = I;
            this.r = I;
            long J = pe2.J(O0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = O0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        vub P0 = getMessagesController().P0(j);
        if (P0 != null) {
            s1d s1dVar = P0.wallpaper;
            this.J = s1dVar;
            this.I = s1dVar;
            String h = sg2.h(s1dVar);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        s8 s8Var = new s8(this, (byte) 22);
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.setBackButtonImage(2131231249);
            this.simpleActionBar.setTitle(ki6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(s8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setTitle(ki6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(s8Var);
        }
        pa9 pa9Var = new pa9(2131624252, nm.M(28.0f), nm.M(28.0f), true, null);
        this.O = pa9Var;
        pa9Var.h = true;
        if (!this.N) {
            pa9Var.L(0);
            this.O.I(0);
        } else {
            pa9Var.I(35);
            this.O.L(36);
        }
        this.O.d0 = true;
        int u0 = aje.u0(aje.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        mta mtaVar2 = this.simpleActionBar;
        if (mtaVar2 != null) {
            sta E = mtaVar2.E();
            pa9 pa9Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, pa9Var2, nm.M(48.0f), null);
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
            this.Q.setBackgroundColor(getThemedColor(aje.U6));
        }
        kf9 kf9Var = this.Q;
        wi1 wi1Var = new wi1(this);
        this.R = wi1Var;
        kf9Var.setAdapter(wi1Var);
        new nd5(3);
        this.Q.setLayoutManager(new tb6());
        kf9 kf9Var2 = this.Q;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(kf9Var2, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.Q.setOnItemClickListener(new k0(this, P0, (byte) 5));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.Q.setItemAnimator(qe3Var);
        v61 v61Var = new v61(this.resourceProvider, context, true);
        v61Var.setRoundRadius(24);
        this.T = v61Var;
        v61Var.i(ki6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new o81(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            cke.h(aje.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, nqh.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, nqh.e(-1, 68, 80));
        setBulletinDelegate(new tz(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.v3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((ahd) objArr[0]);
            }
        } else if (i == yv7.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().I0().a(j, new mi1(this, (byte) 1));
            }
        } else if (i == yv7.A1 && j == ((Long) objArr[0]).longValue()) {
            jr5 jr5Var = this.parentLayout;
            if (jr5Var != null && jr5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e1(defpackage.vub r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj1.e1(vub, android.view.View, int):void");
    }

    public final void f1(defpackage.ji1 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj1.f1(ji1):void");
    }

    public final void g1() {
        wie wieVar = this.resourceProvider;
        if (wieVar instanceof ij1) {
            jj1 jj1Var = ((ij1) wieVar).a;
            jj1Var.N = !jj1Var.N;
            jj1Var.s1();
            jj1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        aje.wm++;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.Q;
        }
        return null;
    }

    public final int h1() {
        xi7 g;
        xi7 xi7Var = null;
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
            i = Math.max(i, getMessagesController().r4.l2.f());
        }
        if (this.r != this.s) {
            l01 l01Var2 = getMessagesController().L3;
            if (l01Var2 != null) {
                xi7Var = l01Var2.g(this.s);
            }
            if (xi7Var != null) {
                i = Math.max(i, xi7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!fj3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        if (!sg2.t(this.I, this.J)) {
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
                pa9 pa9Var = this.O;
                if (z) {
                    i2 = pa9Var.e[0];
                }
                pa9Var.L(i2);
                pa9 pa9Var2 = this.O;
                if (pa9Var2 != null) {
                    pa9Var2.start();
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
        String M0 = ki6.M0(2131752359, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131752358, null);
        alertDialog$Builder.g(ki6.M0(2131751292, null), new re(this) {
            public final jj1 b;

            {
                this.b = this;
            }

            @Override
            public final void u(ze zeVar2, int i) {
                byte b = r2;
                jj1 jj1Var = this.b;
                switch (b) {
                    case 0:
                        jj1Var.finishFragment();
                        return;
                    default:
                        jj1Var.I0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(ki6.M0(2131754169, null), new re(this) {
            public final jj1 b;

            {
                this.b = this;
            }

            @Override
            public final void u(ze zeVar2, int i) {
                byte b = r2;
                jj1 jj1Var = this.b;
                switch (b) {
                    case 0:
                        jj1Var.finishFragment();
                        return;
                    default:
                        jj1Var.I0();
                        return;
                }
            }
        });
        showDialog(zeVar);
        cke.X((TextView) zeVar.d(-2), aje.k7, getResourceProvider());
    }

    public final void l1(ahd ahdVar) {
        if (ahdVar != null) {
            tub O0 = getMessagesController().O0(Long.valueOf(-this.a));
            this.c = ahdVar;
            int i = ahdVar.level;
            this.b = i;
            if (O0 != null) {
                O0.level = i;
            }
            wi1 wi1Var = this.R;
            if (wi1Var != null) {
                wi1Var.f();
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
                so2 so2Var = new so2(2131231990, 0);
                so2Var.n = 1;
                this.M.setSpan(so2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) ki6.G(h1, "BoostLevelRequired", new Object[0]));
            this.T.g(spannableStringBuilder, z);
        }
    }

    public void o1(boolean z) {
        int themedColor;
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(aje.u8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(aje.p8);
            }
            aVar2.M(i, false);
            this.actionBar.L(getThemedColor(aje.n8), false);
        }
        if (!z) {
            this.R.f();
            nm.e0(this.Q, new ao0(this));
            if (this.d) {
                this.S.setBackgroundColor(getThemedColor(aje.U6));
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
        getNotificationCenter().b(this, yv7.Y2);
        getNotificationCenter().b(this, yv7.v3);
        getNotificationCenter().b(this, yv7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.Y2);
        getNotificationCenter().n(this, yv7.v3);
        getNotificationCenter().n(this, yv7.A1);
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
            tg4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        dx5 dx5Var = this.mSystemInsets;
        onInsets(dx5Var.a, dx5Var.b, dx5Var.c, dx5Var.d);
    }

    public final void p1(boolean z) {
        xa7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof ule) {
            ule uleVar = (ule) K0;
            od2[] cells = uleVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                od2 od2Var = cells[i];
                if (od2Var != null && (messageObject = od2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = av8.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            uleVar.setOverrideBackground(e);
        }
        if (K02 instanceof pc8) {
            ((pc8) K02).a(this.f, z);
        } else if (K02 instanceof aj1) {
            ((aj1) K02).a(this.f, z);
        }
        if (K03 instanceof xi1) {
            xi1 xi1Var = (xi1) K03;
            xi1Var.a(this.currentAccount, this.f, true);
            xi1Var.c(this.n, false, z);
        }
        if (K04 instanceof hj1) {
            hj1 hj1Var = (hj1) K04;
            String h = sg2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            hj1Var.a(h, z);
            hj1Var.setGalleryWallpaper(this.K);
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
        if (K0 instanceof cj1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                cj1 cj1Var = (cj1) K0;
                bj1 bj1Var = cj1Var.b;
                xi7 a = xi7.a(emojiStatus);
                bj1Var.c(a, true);
                cj1Var.a.c(a, true);
                bj1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                cj1 cj1Var2 = (cj1) K0;
                bj1 bj1Var2 = cj1Var2.b;
                int i = this.s;
                bj1Var2.b(i, true);
                cj1Var2.a.b(cj1Var2.h.currentAccount, i, true);
                bj1Var2.d(this.x, false, true);
            }
            cj1 cj1Var3 = (cj1) K0;
            bj1 bj1Var3 = cj1Var3.b;
            bj1Var3.e(fj3.f(this.H), false, true);
            bj1Var3.a(this.f);
            cj1Var3.updateColors();
        }
        if (K02 instanceof pc8) {
            ((pc8) K02).a(this.s, true);
        } else if (K02 instanceof aj1) {
            ((aj1) K02).a(this.f, true);
        }
        if (K03 instanceof xi1) {
            xi1 xi1Var = (xi1) K03;
            xi1Var.a(this.currentAccount, this.s, false);
            xi1Var.c(this.x, false, true);
        }
        if (K04 instanceof xi1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((xi1) K04).b(xi7.a(emojiStatus2));
            } else {
                ((xi1) K04).a(this.currentAccount, this.s, false);
            }
            ((xi1) K04).c(fj3.f(this.H), fj3.A(this.H), true);
        }
        boolean z = K05 instanceof xi1;
        long j = this.a;
        if (z) {
            xi1 xi1Var2 = (xi1) K05;
            xi1Var2.a(this.currentAccount, this.s, false);
            vub P0 = getMessagesController().P0(-j);
            if (P0 != null && (stickerSet2 = P0.emojiset) != null) {
                xi1Var2.c(P0(stickerSet2), false, false);
            } else {
                xi1Var2.c(0L, false, false);
            }
        }
        if (K06 instanceof xi1) {
            vub P02 = getMessagesController().P0(-j);
            if (P02 != null && (stickerSet = P02.stickerset) != null) {
                ((xi1) K06).d(O0(stickerSet));
            } else {
                ((xi1) K06).c(0L, false, false);
            }
        }
        r1();
    }

    public void r1() {
        wi1 wi1Var;
        wi1 wi1Var2;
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
            if (i >= 0 && (wi1Var2 = this.R) != null) {
                wi1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 >= 0) {
                z = true;
            }
            this.V = 11;
            this.i0 = 10;
            if (!z && (wi1Var = this.R) != null) {
                wi1Var.i(10);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj1.s1():void");
    }

    @Override
    public final void setResourceProvider(wie wieVar) {
        this.u0 = wieVar;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}
