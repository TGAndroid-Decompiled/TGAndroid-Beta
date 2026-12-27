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
public class uk1 extends e implements a38 {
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
    public qj9 O;
    public t7 P;
    public oo9 Q;
    public hk1 R;
    public FrameLayout S;
    public z71 T;
    public dk1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public opc c;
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
    public ek1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public krd u0;
    public final SparseIntArray v0;
    public long w;
    public final vg7 w0;
    public long x;
    public final vg7 x0;
    public TLRPC.EmojiStatus y;
    public final vg7 y0;
    public final vg7 z0;

    public uk1(long j) {
        super(null);
        boolean o = ord.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(ord.u0(ord.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(2131232106).mutate();
        this.B0 = a.b.getDrawable(2131232192).mutate();
        this.a = j;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            this.b = O0.level;
        }
        kq7.w1(this.currentAccount).I0().a(j, new x0(this, O0, (byte) 16));
        this.resourceProvider = new tk1(this);
        this.w0 = new vg7(0, false, false, this.resourceProvider);
        this.x0 = new vg7(0, false, true, this.resourceProvider);
        this.y0 = new vg7(0, true, false, this.resourceProvider);
        this.z0 = new vg7(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof ik1) {
            ((ik1) view).updateColors();
        } else if (view instanceof hod) {
            ((hod) view).updateColors();
        } else if (view instanceof lk1) {
            ((lk1) view).updateColors();
        } else if (view instanceof sk1) {
            ((sk1) view).updateColors();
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
            themedColor = getThemedColor(ord.u8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(ord.p8);
        }
        aVar2.L(i, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(ord.m8));
        }
        oo9 oo9Var = this.Q;
        if (oo9Var != null && this.d) {
            oo9Var.setBackgroundColor(getThemedColor(ord.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(ord.U6));
        }
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk1.I0():void");
    }

    public void J0() {
        oo9 oo9Var = new oo9(getParentActivity(), this.resourceProvider);
        this.Q = oo9Var;
        oo9Var.setSections(false);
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
        return getMessagesController().r4.x2.f();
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
        return getMessagesController().r4.o2.f();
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
        return getMessagesController().r4.n2.f();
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
        return getMessagesController().r4.w2.f();
    }

    public int b1() {
        return 2131752188;
    }

    public final boolean c1() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && dm3.a(this.y, this.H) && fj2.t(this.I, this.J)) {
            return false;
        }
        return true;
    }

    @Override
    public View createView(Context context) {
        t7 c;
        float f;
        kq7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        if (O0 != null) {
            int F = yg2.F(O0);
            this.f = F;
            this.e = F;
            long G = yg2.G(O0);
            this.n = G;
            this.h = G;
            int I = yg2.I(O0);
            this.s = I;
            this.r = I;
            long J = yg2.J(O0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = O0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull P0 = getMessagesController().P0(j);
        if (P0 != null) {
            TLRPC.WallPaper wallPaper = P0.wallpaper;
            this.J = wallPaper;
            this.I = wallPaper;
            String h = fj2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.setBackButtonImage(2131231249);
            this.simpleActionBar.setTitle(qo6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231249);
            this.actionBar.setTitle(qo6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        qj9 qj9Var = new qj9(2131624252, an.M(28.0f), an.M(28.0f), true, null);
        this.O = qj9Var;
        qj9Var.h = true;
        if (!this.N) {
            qj9Var.L(0);
            this.O.I(0);
        } else {
            qj9Var.I(35);
            this.O.L(36);
        }
        this.O.d0 = true;
        int u0 = ord.u0(ord.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        n4b n4bVar2 = this.simpleActionBar;
        if (n4bVar2 != null) {
            t4b E = n4bVar2.E();
            qj9 qj9Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, qj9Var2, an.M(48.0f), null);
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
            this.Q.setBackgroundColor(getThemedColor(ord.U6));
        }
        oo9 oo9Var = this.Q;
        hk1 hk1Var = new hk1(this);
        this.R = hk1Var;
        oo9Var.setAdapter(hk1Var);
        new rh5(3);
        this.Q.setLayoutManager(new xh6());
        oo9 oo9Var2 = this.Q;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(oo9Var2, tzg.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.Q.setOnItemClickListener(new k0(this, P0, (byte) 5));
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.Q.setItemAnimator(lh3Var);
        z71 z71Var = new z71(this.resourceProvider, context, true);
        z71Var.setRoundRadius(24);
        this.T = z71Var;
        z71Var.i(qo6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new t91(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            qsd.h(ord.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, tzg.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, tzg.e(-1, 68, 80));
        setBulletinDelegate(new i00(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.v3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((opc) objArr[0]);
            }
        } else if (i == e38.Y2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().I0().a(j, new yj1(this, (byte) 2));
            }
        } else if (i == e38.A1 && j == ((Long) objArr[0]).longValue()) {
            yw5 yw5Var = this.parentLayout;
            if (yw5Var != null && yw5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e1(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk1.e1(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void f1(defpackage.uj1 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk1.f1(uj1):void");
    }

    public final void g1() {
        krd krdVar = this.resourceProvider;
        if (krdVar instanceof tk1) {
            uk1 uk1Var = ((tk1) krdVar).a;
            uk1Var.N = !uk1Var.N;
            uk1Var.s1();
            uk1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        ord.wm++;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.Q;
        }
        return null;
    }

    public final int h1() {
        aq7 d;
        aq7 aq7Var = null;
        int i = 0;
        if (this.e != this.f) {
            bq7 bq7Var = getMessagesController().K3;
            if (bq7Var == null) {
                d = null;
            } else {
                d = bq7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.m2.f());
        }
        if (this.r != this.s) {
            bq7 bq7Var2 = getMessagesController().L3;
            if (bq7Var2 != null) {
                aq7Var = bq7Var2.d(this.s);
            }
            if (aq7Var != null) {
                i = Math.max(i, aq7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!dm3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        if (!fj2.t(this.I, this.J)) {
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
                qj9 qj9Var = this.O;
                if (z) {
                    i2 = qj9Var.e[0];
                }
                qj9Var.L(i2);
                qj9 qj9Var2 = this.O;
                if (qj9Var2 != null) {
                    qj9Var2.start();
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
        String M0 = qo6.M0(2131752359, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131752358, null);
        alertDialog$Builder.g(qo6.M0(2131751292, null), new ve(this) {
            public final uk1 b;

            {
                this.b = this;
            }

            @Override
            public final void o(df dfVar2, int i) {
                byte b = r2;
                uk1 uk1Var = this.b;
                switch (b) {
                    case 0:
                        uk1Var.finishFragment();
                        return;
                    default:
                        uk1Var.I0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(qo6.M0(2131754169, null), new ve(this) {
            public final uk1 b;

            {
                this.b = this;
            }

            @Override
            public final void o(df dfVar2, int i) {
                byte b = r2;
                uk1 uk1Var = this.b;
                switch (b) {
                    case 0:
                        uk1Var.finishFragment();
                        return;
                    default:
                        uk1Var.I0();
                        return;
                }
            }
        });
        showDialog(dfVar);
        qsd.X((TextView) dfVar.d(-2), ord.k7, getResourceProvider());
    }

    public final void l1(opc opcVar) {
        if (opcVar != null) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.a));
            this.c = opcVar;
            int i = opcVar.level;
            this.b = i;
            if (O0 != null) {
                O0.level = i;
            }
            hk1 hk1Var = this.R;
            if (hk1Var != null) {
                hk1Var.f();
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
                hr2 hr2Var = new hr2(2131231990, 0);
                hr2Var.n = 1;
                this.M.setSpan(hr2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) qo6.G(h1, "BoostLevelRequired", new Object[0]));
            this.T.g(spannableStringBuilder, z);
        }
    }

    public void o1(boolean z) {
        int themedColor;
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(ord.u8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(ord.p8);
            }
            aVar2.L(i, false);
            this.actionBar.K(getThemedColor(ord.n8), false);
        }
        if (!z) {
            this.R.f();
            an.e0(this.Q, new wo0(this));
            if (this.d) {
                this.S.setBackgroundColor(getThemedColor(ord.U6));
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
        getNotificationCenter().b(this, e38.Y2);
        getNotificationCenter().b(this, e38.v3);
        getNotificationCenter().b(this, e38.A1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.Y2);
        getNotificationCenter().n(this, e38.v3);
        getNotificationCenter().n(this, e38.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.S != null) {
            int M = an.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.S.setLayoutParams(layoutParams);
            }
            if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
                this.S.setPadding(i, 0, i3, i4);
            }
            wi0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), an.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        t26 t26Var = this.mSystemInsets;
        onInsets(t26Var.a, t26Var.b, t26Var.c, t26Var.d);
    }

    public final void p1(boolean z) {
        vh7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof oud) {
            oud oudVar = (oud) K0;
            wf2[] cells = oudVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                wf2 wf2Var = cells[i];
                if (wf2Var != null && (messageObject = wf2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = n39.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            oudVar.setOverrideBackground(e);
        }
        if (K02 instanceof uk8) {
            ((uk8) K02).a(this.f, z);
        } else if (K02 instanceof lk1) {
            ((lk1) K02).a(this.f, z);
        }
        if (K03 instanceof ik1) {
            ik1 ik1Var = (ik1) K03;
            ik1Var.a(this.currentAccount, this.f, true);
            ik1Var.c(this.n, false, z);
        }
        if (K04 instanceof sk1) {
            sk1 sk1Var = (sk1) K04;
            String h = fj2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            sk1Var.a(h, z);
            sk1Var.setGalleryWallpaper(this.K);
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
        if (K0 instanceof nk1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                nk1 nk1Var = (nk1) K0;
                mk1 mk1Var = nk1Var.b;
                aq7 a = aq7.a(emojiStatus);
                mk1Var.c(a, true);
                nk1Var.a.c(a, true);
                mk1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                nk1 nk1Var2 = (nk1) K0;
                mk1 mk1Var2 = nk1Var2.b;
                int i = this.s;
                mk1Var2.b(i, true);
                nk1Var2.a.b(nk1Var2.h.currentAccount, i, true);
                mk1Var2.d(this.x, false, true);
            }
            nk1 nk1Var3 = (nk1) K0;
            mk1 mk1Var3 = nk1Var3.b;
            mk1Var3.e(dm3.f(this.H), false, true);
            mk1Var3.a(this.f);
            nk1Var3.updateColors();
        }
        if (K02 instanceof uk8) {
            ((uk8) K02).a(this.s, true);
        } else if (K02 instanceof lk1) {
            ((lk1) K02).a(this.f, true);
        }
        if (K03 instanceof ik1) {
            ik1 ik1Var = (ik1) K03;
            ik1Var.a(this.currentAccount, this.s, false);
            ik1Var.c(this.x, false, true);
        }
        if (K04 instanceof ik1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((ik1) K04).b(aq7.a(emojiStatus2));
            } else {
                ((ik1) K04).a(this.currentAccount, this.s, false);
            }
            ((ik1) K04).c(dm3.f(this.H), dm3.A(this.H), true);
        }
        boolean z = K05 instanceof ik1;
        long j = this.a;
        if (z) {
            ik1 ik1Var2 = (ik1) K05;
            ik1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull P0 = getMessagesController().P0(-j);
            if (P0 != null && (stickerSet2 = P0.emojiset) != null) {
                ik1Var2.c(P0(stickerSet2), false, false);
            } else {
                ik1Var2.c(0L, false, false);
            }
        }
        if (K06 instanceof ik1) {
            TLRPC.ChatFull P02 = getMessagesController().P0(-j);
            if (P02 != null && (stickerSet = P02.stickerset) != null) {
                ((ik1) K06).d(O0(stickerSet));
            } else {
                ((ik1) K06).c(0L, false, false);
            }
        }
        r1();
    }

    public void r1() {
        hk1 hk1Var;
        hk1 hk1Var2;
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
            if (i >= 0 && (hk1Var2 = this.R) != null) {
                hk1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 >= 0) {
                z = true;
            }
            this.V = 11;
            this.i0 = 10;
            if (!z && (hk1Var = this.R) != null) {
                hk1Var.i(10);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk1.s1():void");
    }

    @Override
    public final void setResourceProvider(krd krdVar) {
        this.u0 = krdVar;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}
