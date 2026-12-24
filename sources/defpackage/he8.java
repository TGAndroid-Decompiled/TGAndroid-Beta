package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
public final class he8 extends FrameLayout {
    public static final int r0 = 0;
    public ge8 E;
    public final ne8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public wn9 K;
    public TL_stars.StarGift L;
    public final ArrayList M;
    public final HashMap N;
    public final SpannableStringBuilder O;
    public final String P;
    public final String Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public int V;
    public int W;
    public final me8 a;
    public int a0;
    public final yd8 b;
    public int b0;
    public final jc5 c;
    public int c0;
    public final ae8 d;
    public int d0;
    public final fn4 e;
    public int e0;
    public ke8 f;
    public int f0;
    public int g0;
    public int h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public final ArrayList m0;
    public long n;
    public final boolean n0;
    public int o0;
    public ee8 p0;
    public final oe8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final ce8 w;
    public final View x;
    public final View y;

    public he8(oe8 oe8Var, Context context, final int i) {
        super(context);
        int i2;
        this.q0 = oe8Var;
        this.e = new fn4((byte) 15, false);
        this.h = -1;
        this.n = 0L;
        this.r = null;
        this.s = null;
        this.L = null;
        this.M = new ArrayList();
        this.N = new HashMap();
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = 0;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.m0 = new ArrayList();
        this.n0 = i;
        c();
        Context context2 = getContext();
        k0c resourceProvider = oe8Var.getResourceProvider();
        sm0 sm0Var = oe8Var.H;
        yd8 yd8Var = new yd8(this, context2, resourceProvider, i);
        this.b = yd8Var;
        yd8Var.setClipToPadding(false);
        yd8Var.setSections(true);
        ((qe3) yd8Var.getItemAnimator()).m = false;
        getContext();
        jc5 jc5Var = new jc5(3);
        this.c = jc5Var;
        jc5Var.O = new es0(this, (byte) 12);
        yd8Var.i(new ks(this, (byte) 10));
        yd8Var.setLayoutManager(jc5Var);
        ae8 ae8Var = new ae8(this, context, i);
        this.d = ae8Var;
        yd8Var.setAdapter(ae8Var);
        yd8Var.setOnItemClickListener(new ph9() {
            @Override
            public final void e(int i3, View view) {
                me8 me8Var;
                he8 he8Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                he8 he8Var2 = he8.this;
                oe8 oe8Var2 = he8Var2.q0;
                ArrayList arrayList = he8Var2.m0;
                if (view instanceof ge8) {
                    ge8 ge8Var = (ge8) view;
                    boolean z = he8Var2.n0;
                    if (he8Var2.p0 == null) {
                        om omVar = ge8Var.c;
                        zba[] zbaVarArr = new zba[1];
                        Point point = bm.q;
                        int min = (int) Math.min(bm.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                        if (omVar != null) {
                            omVar.f();
                            ge8Var.c();
                            Rect rect = bm.Q;
                            rect.set(omVar.getBounds());
                            if (z) {
                                i5 = (bm.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(ge8Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                            }
                            i4 = bm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = he8Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        k0c resourceProvider2 = oe8Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        de8 de8Var = new de8(he8Var2, oe8Var2, context3, valueOf2, i6, resourceProvider2, i7, ge8Var.a(), ge8Var, zbaVarArr);
                        de8Var.h1 = true;
                        long j = he8Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        de8Var.setSelected(valueOf);
                        de8Var.setSaveState(3);
                        de8Var.x(omVar, ge8Var);
                        ee8 ee8Var = new ee8(he8Var2, de8Var);
                        he8Var2.p0 = ee8Var;
                        zbaVarArr[0] = ee8Var;
                        if (wi6.a0) {
                            i9 = 3;
                        }
                        ee8Var.showAsDropDown(ge8Var, 0, i10, i9 | 48);
                        zbaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = he8Var2.W;
                boolean z2 = i;
                if (i3 == i11) {
                    he8Var2.h = -1;
                    he8Var2.n = 0L;
                    he8Var2.r = null;
                    he8Var2.s = null;
                    he8Var2.J = null;
                    he8Var2.i();
                    if (!z2) {
                        oe8Var2.h.i();
                    }
                    ge8 ge8Var2 = he8Var2.E;
                    if (ge8Var2 != null) {
                        ge8Var2.b(true);
                    }
                    he8Var2.j(true);
                    he8Var2.f(true);
                    he8 he8Var3 = oe8Var2.n;
                    if (he8Var3 != null && (me8Var = he8Var3.a) != null && (he8Var = oe8Var2.h) != null) {
                        me8Var.a(he8Var.h);
                        return;
                    }
                    return;
                }
                int i12 = he8Var2.c0;
                if (i3 >= i12 && i3 < he8Var2.d0) {
                    int i13 = i3 - i12;
                    if (he8Var2.L == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    he8Var2.n = 0L;
                                    he8Var2.h = -1;
                                    he8Var2.J = null;
                                    he8Var2.r = null;
                                    he8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                he8Var2.n = 0L;
                                he8Var2.h = -1;
                                he8Var2.J = null;
                                he8Var2.r = pk7.p0(tL_starGiftUnique);
                                he8Var2.s = null;
                            }
                            he8Var2.j(true);
                            he8Var2.i();
                            he8Var2.f(true);
                            ge8 ge8Var3 = he8Var2.E;
                            if (ge8Var3 != null) {
                                ge8Var3.b(true);
                            }
                        }
                    } else if (he8Var2.K != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                he8Var2.n = 0L;
                                he8Var2.h = -1;
                                he8Var2.r = null;
                                he8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            he8Var2.n = 0L;
                            he8Var2.h = -1;
                            he8Var2.r = pk7.p0(tL_starGiftUnique2);
                            he8Var2.s = null;
                        }
                        he8Var2.J = tL_starGiftUnique2;
                        he8Var2.j(true);
                        he8Var2.i();
                        he8Var2.f(true);
                        ge8 ge8Var4 = he8Var2.E;
                        if (ge8Var4 != null) {
                            ge8Var4.b(true);
                        }
                    }
                }
            }
        });
        yd8Var.l(new be8(this, i));
        addView(yd8Var, n6f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new gp2(2131232256, 0), 0, 1, 33);
        if (oe8Var.a) {
            i2 = 2131752400;
        } else {
            i2 = 2131743232;
        }
        String M0 = wi6.M0(i2, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = wi6.M0(2131743231, null);
        f(false);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        yd8Var.setItemAnimator(qe3Var);
        View view = new View(getContext());
        this.x = view;
        ym0 ym0Var = new ym0(sm0Var.c(view, null, false));
        ym0Var.b(-bm.M(24.0f), true);
        ym0Var.H = 220;
        view.setBackground(ym0Var);
        addView(view, n6f.e(-1, 72, 55));
        if (i == 0) {
            this.a = new me8(oe8.z0(oe8Var), 0L, oe8.b0(oe8Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            ym0 ym0Var2 = new ym0(sm0Var.c(view2, null, false));
            ym0Var2.b(-bm.M(16.0f), false);
            view2.setBackground(ym0Var2);
            addView(view2, n6f.e(-1, 16, 55));
            ce8 ce8Var = new ce8(getContext(), oe8.c0(oe8Var), 3, 0L, oe8.d0(oe8Var));
            this.w = ce8Var;
            ce8Var.setImportantForAccessibility(4);
            ce8Var.y = oe8Var;
            ce8Var.setClipToOutline(true);
            sj sjVar = svc.a;
            ce8Var.setOutlineProvider(new qvc(0, bm.M(16.0f)));
            addView(ce8Var, n6f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        ne8 ne8Var = new ne8(getContext(), oe8.e0(oe8Var));
        this.F = ne8Var;
        qm0 c = oe8Var.F.c(ne8Var, null, false);
        vm0 vm0Var = new vm0(oe8.f0(oe8Var));
        vm0Var.e = new sz((byte) 20);
        vm0Var.f(0, 0);
        vm0Var.e(0, 0);
        vm0Var.d(0, 0);
        c.q(vm0Var);
        c.s(bm.M(18.0f));
        c.S.e = true;
        ne8Var.I = c;
        ne8Var.H = c;
        ne8Var.G = new xd8(this, (byte) 0);
        ne8Var.setVisibility(4);
        addView(ne8Var, n6f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, n6f.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he8.a():boolean");
    }

    public final boolean b() {
        yd8 yd8Var = this.b;
        if (yd8Var != null) {
            for (int i = 0; i < yd8Var.getChildCount(); i++) {
                if (yd8Var.getChildAt(i) instanceof po4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c() {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible;
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = null;
        boolean z = this.n0;
        oe8 oe8Var = this.q0;
        if (!z) {
            TLRPC.User f = oe8Var.getUserConfig().f();
            this.h = moc.n(f);
            this.n = moc.o(f);
            if (f != null) {
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    this.r = tL_emojiStatusCollectible;
                    this.s = null;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = tL_emojiStatusCollectible;
                    tL_peerColorCollectible = null;
                    tL_emojiStatusCollectible2 = tL_emojiStatusCollectible3;
                }
            }
            tL_emojiStatusCollectible = null;
            this.r = tL_emojiStatusCollectible;
            this.s = null;
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible32 = tL_emojiStatusCollectible;
            tL_peerColorCollectible = null;
            tL_emojiStatusCollectible2 = tL_emojiStatusCollectible32;
        } else {
            TLRPC.User f2 = oe8Var.getUserConfig().f();
            this.h = moc.f(f2);
            this.n = moc.g(f2);
            this.r = null;
            if (f2 != null) {
                TLRPC.PeerColor peerColor = f2.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    this.s = tL_peerColorCollectible;
                }
            }
            tL_peerColorCollectible = null;
            this.s = tL_peerColorCollectible;
        }
        if (tL_emojiStatusCollectible2 == null && tL_peerColorCollectible == null) {
            return;
        }
        this.h = -1;
        this.n = 0L;
    }

    public final void d() {
        k();
        this.d.f();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.F && !this.I) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        int i;
        boolean z = this.I;
        yd8 yd8Var = this.b;
        if (z) {
            yd8Var.I0();
        }
        d();
        if (z && (i = this.i0) >= 0) {
            this.c.g1(i, this.q0.f);
            yd8Var.post(new xd8(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        oe8 oe8Var = this.q0;
        fn4 fn4Var = this.e;
        if (tL_starGiftUnique != null) {
            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                fn4Var.b = fbb.u1(fbb.W0(wi6.a0(null, null, 2131745735, tL_starGiftUnique.getResellAmount(jk.b).d()), true), true);
                fn4Var.c = fbb.U0(wi6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                fn4Var.b = fbb.U0(wi6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                fn4Var.c = null;
            }
        } else {
            if (!oe8Var.getUserConfig().p() && !oe8Var.a) {
                obj = this.O;
            } else if (this.r != null) {
                obj = this.Q;
            } else {
                obj = this.P;
            }
            fn4Var.b = obj;
            fn4Var.c = null;
        }
        if (oe8Var.G0() == this) {
            oe8Var.S = this;
            oe8Var.R.i((CharSequence) fn4Var.b, z, true);
            oe8Var.R.g((SpannableStringBuilder) fn4Var.c, z);
        }
    }

    public final void g() {
        l61 l61Var = this.q0.R;
        if (l61Var != null) {
            l61Var.updateColors();
        }
        ce8 ce8Var = this.w;
        if (ce8Var != null) {
            ce8Var.invalidate();
        }
        j(true);
        bm.e0(this.b, new qc7(this, (byte) 11));
        ne8 ne8Var = this.F;
        if (ne8Var != null) {
            l(ne8Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.q0.f;
        float f = 0.0f;
        View view = this.x;
        ne8 ne8Var = this.F;
        if (ne8Var != null && (i = this.i0) >= 0) {
            jc5 jc5Var = this.c;
            this.G = jc5Var.m(i);
            yd8 yd8Var = this.b;
            int paddingTop = yd8Var.getPaddingTop() + i2;
            int K0 = jc5Var.K0();
            View view2 = this.G;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = z;
                this.H = !z;
                ne8Var.setVisibility(0);
                ne8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + yd8Var.getTop()) - ne8Var.getTop());
            } else if (K0 != -1 && K0 > this.i0) {
                this.I = true;
                this.H = false;
                ne8Var.setVisibility(0);
                ne8Var.setTranslationY((yd8Var.getTop() + paddingTop) - ne8Var.getTop());
            } else {
                this.I = false;
                this.H = false;
                ne8Var.setVisibility(0);
                ne8Var.setTranslationY((bm.M(1.0f) + getHeight()) - ne8Var.getTop());
            }
            boolean z2 = this.H;
            if (ne8Var.J != z2) {
                ne8Var.J = z2;
                ne8Var.invalidate();
            }
            if (this.I) {
                f = bm.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            yd8Var.invalidate();
            invalidate();
            return;
        }
        this.H = false;
        this.I = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (ne8Var != null) {
            ne8Var.setVisibility(4);
            boolean z3 = this.H;
            if (ne8Var.J != z3) {
                ne8Var.J = z3;
                ne8Var.invalidate();
            }
        }
    }

    public final void i() {
        fc7 messageObject;
        ce8 ce8Var = this.w;
        if (ce8Var != null) {
            yd2[] cells = ce8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    ke8 ke8Var = this.f;
                    if (ke8Var != null) {
                        messageObject.e1 = ke8Var.getColorId();
                    }
                    messageObject.f1 = this.n;
                    messageObject.g1 = this.s;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
        }
    }

    public final void j(boolean z) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        boolean z3;
        oe8 oe8Var;
        rd8 rd8Var;
        ke8 ke8Var = this.f;
        if (ke8Var != null) {
            ke8Var.a(this.h, z);
        }
        me8 me8Var = this.a;
        if (me8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                me8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                me8Var.c(fk7.a(this.r), z);
                me8Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (qi3.z()) {
                    me8Var.e(0L, false, z);
                } else {
                    TLRPC.User Z1 = pk7.u1(znc.t0).Z1(0L);
                    if (Z1 != null) {
                        j = qi3.f(Z1.emoji_status);
                    }
                    me8Var.e(j, qi3.z(), z);
                }
                me8Var.b(this.h, z);
                me8Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.n0;
        if (!z4 && (rd8Var = (oe8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                rd8Var.c(fk7.a(tL_emojiStatusCollectible2), z);
            } else {
                rd8Var.b(oe8.s0(oe8Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.W;
            k();
            int i2 = this.W;
            ae8 ae8Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    ae8Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                ae8Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            yd8 yd8Var = this.b;
            if (i3 < yd8Var.getChildCount()) {
                View childAt = yd8Var.getChildAt(i3);
                if (childAt instanceof vd8) {
                    vd8 vd8Var = (vd8) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == vd8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == vd8Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    vd8Var.b(z3, true);
                } else if (childAt instanceof u35) {
                    u35 u35Var = (u35) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == u35Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == u35Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    u35Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        r8b r8bVar;
        oe8 oe8Var = this.q0;
        r8b r8bVar2 = oe8Var.b;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.d0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.g0 = 0;
        ArrayList arrayList = this.m0;
        arrayList.clear();
        this.R = 0;
        this.T = 1;
        int i2 = 3;
        this.l0 = 3;
        this.S = 2;
        boolean z = this.n0;
        if (!z && (this.h >= 0 || this.r != null || this.s != null)) {
            this.W = 3;
            i = 5;
            this.l0 = 5;
            this.a0 = 4;
        } else {
            i = 3;
        }
        if (z) {
            r8bVar = oe8Var.c;
        } else {
            r8bVar = r8bVar2;
        }
        if ((!z || z) && r8bVar != null) {
            ArrayList arrayList2 = r8bVar.l;
            this.l0 = i + 1;
            this.i0 = i;
            if (this.L == null) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) arrayList2.get(i3)).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                int i4 = this.l0;
                this.c0 = i4;
                this.l0 = arrayList.size() + i4;
                int size = arrayList.size() + this.g0;
                this.g0 = size;
                int i5 = this.l0;
                this.d0 = i5;
                if (!r8bVar2.i && r8bVar2.j) {
                    if (arrayList.isEmpty()) {
                        int i6 = this.l0;
                        this.k0 = i6;
                        this.l0 = i6 + 2;
                        this.j0 = i6 + 1;
                    }
                } else {
                    this.e0 = i5;
                    int i7 = 3 - (size % 3);
                    if (size <= 0) {
                        i2 = 9;
                    } else if (i7 > 0) {
                        i2 = i7;
                    }
                    int i8 = i5 + i2;
                    this.l0 = i8;
                    this.g0 = size + i2;
                    this.f0 = i8;
                }
                if (b()) {
                    r8bVar.a();
                }
            } else if (this.K != null) {
                long e = znc.h(oe8.r0(oe8Var)).e();
                for (int i9 = 0; i9 < this.K.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i9);
                    if (qi3.n(tL_starGiftUnique.owner_id) != e && qi3.n(tL_starGiftUnique.host_id) != e) {
                        arrayList.add(tL_starGiftUnique);
                    }
                }
                int i10 = this.l0;
                this.c0 = i10;
                this.l0 = arrayList.size() + i10;
                int size2 = arrayList.size() + this.g0;
                this.g0 = size2;
                int i11 = this.l0;
                this.d0 = i11;
                wn9 wn9Var = this.K;
                if (wn9Var.z || !wn9Var.A) {
                    this.e0 = i11;
                    int i12 = 3 - (size2 % 3);
                    if (size2 <= 0) {
                        i2 = 9;
                    } else if (i12 > 0) {
                        i2 = i12;
                    }
                    int i13 = i11 + i2;
                    this.l0 = i13;
                    this.g0 = size2 + i2;
                    this.f0 = i13;
                }
                if (b()) {
                    this.K.q(false);
                }
            }
            int i14 = this.l0;
            i = i14 + 1;
            this.l0 = i;
            this.h0 = i14;
        }
        this.l0 = i + 1;
        this.V = i;
        ne8 ne8Var = this.F;
        if (ne8Var != null) {
            ne8Var.post(new xd8(this, (byte) 1));
        }
    }

    public final void l(ne8 ne8Var) {
        int i;
        int i2 = p0c.X5;
        oe8 oe8Var = this.q0;
        int themedColor = oe8Var.getThemedColor(i2);
        oe8Var.getThemedColor(p0c.U6);
        int themedColor2 = oe8Var.getThemedColor(p0c.t6);
        int themedColor3 = oe8Var.getThemedColor(p0c.A6);
        ne8Var.w.setColor(themedColor);
        ne8Var.y = p0c.p1(0.06f, themedColor3);
        ne8Var.E = themedColor2;
        ne8Var.F = themedColor3;
        cv cvVar = ne8Var.a;
        for (int i3 = 0; i3 < cvVar.getChildCount(); i3++) {
            View childAt = cvVar.getChildAt(i3);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (U == ne8Var.d) {
                    i = ne8Var.F;
                } else {
                    i = ne8Var.E;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        cvVar.invalidate();
        ne8Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        yd8 yd8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            ce8 ce8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + ce8Var.getMeasuredHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) ce8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) yd8Var.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            yd8Var.setPadding(yd8Var.getPaddingLeft(), bm.M(16.0f), yd8Var.getPaddingRight(), yd8Var.getPaddingBottom());
        } else {
            this.o0 = bm.M(230.0f) + bm.m;
            ((ViewGroup.MarginLayoutParams) yd8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
