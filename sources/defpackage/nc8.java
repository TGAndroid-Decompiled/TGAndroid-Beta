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
public final class nc8 extends FrameLayout {
    public static final int r0 = 0;
    public mc8 E;
    public final tc8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public ul9 K;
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
    public final sc8 a;
    public int a0;
    public final dc8 b;
    public int b0;
    public final yb5 c;
    public int c0;
    public final gc8 d;
    public int d0;
    public final oq4 e;
    public int e0;
    public qc8 f;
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
    public kc8 p0;
    public final uc8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final ic8 w;
    public final View x;
    public final View y;

    public nc8(uc8 uc8Var, Context context, final int i) {
        super(context);
        int i2;
        this.q0 = uc8Var;
        this.e = new oq4((byte) 14);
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
        rxb resourceProvider = uc8Var.getResourceProvider();
        tm0 tm0Var = uc8Var.H;
        dc8 dc8Var = new dc8(this, context2, resourceProvider, i);
        this.b = dc8Var;
        dc8Var.setClipToPadding(false);
        dc8Var.setSections(true);
        ((ve3) dc8Var.getItemAnimator()).m = false;
        getContext();
        yb5 yb5Var = new yb5(3);
        this.c = yb5Var;
        yb5Var.O = new is1(this, (byte) 11);
        dc8Var.i(new ks(this, (byte) 9));
        dc8Var.setLayoutManager(yb5Var);
        gc8 gc8Var = new gc8(this, context, i);
        this.d = gc8Var;
        dc8Var.setAdapter(gc8Var);
        dc8Var.setOnItemClickListener(new of9() {
            @Override
            public final void c(int i3, View view) {
                sc8 sc8Var;
                nc8 nc8Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                nc8 nc8Var2 = nc8.this;
                uc8 uc8Var2 = nc8Var2.q0;
                ArrayList arrayList = nc8Var2.m0;
                if (view instanceof mc8) {
                    mc8 mc8Var = (mc8) view;
                    boolean z = nc8Var2.n0;
                    if (nc8Var2.p0 == null) {
                        om omVar = mc8Var.c;
                        y9a[] y9aVarArr = new y9a[1];
                        Point point = bm.q;
                        int min = (int) Math.min(bm.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                        if (omVar != null) {
                            omVar.f();
                            mc8Var.c();
                            Rect rect = bm.Q;
                            rect.set(omVar.getBounds());
                            if (z) {
                                i5 = (bm.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(mc8Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                            }
                            i4 = bm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = nc8Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        rxb resourceProvider2 = uc8Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        jc8 jc8Var = new jc8(nc8Var2, uc8Var2, context3, valueOf2, i6, resourceProvider2, i7, mc8Var.a(), mc8Var, y9aVarArr);
                        jc8Var.h1 = true;
                        long j = nc8Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        jc8Var.setSelected(valueOf);
                        jc8Var.setSaveState(3);
                        jc8Var.y(omVar, mc8Var);
                        kc8 kc8Var = new kc8(nc8Var2, jc8Var);
                        nc8Var2.p0 = kc8Var;
                        y9aVarArr[0] = kc8Var;
                        if (fi6.a0) {
                            i9 = 3;
                        }
                        kc8Var.showAsDropDown(mc8Var, 0, i10, i9 | 48);
                        y9aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = nc8Var2.W;
                boolean z2 = i;
                if (i3 == i11) {
                    nc8Var2.h = -1;
                    nc8Var2.n = 0L;
                    nc8Var2.r = null;
                    nc8Var2.s = null;
                    nc8Var2.J = null;
                    nc8Var2.i();
                    if (!z2) {
                        uc8Var2.h.i();
                    }
                    mc8 mc8Var2 = nc8Var2.E;
                    if (mc8Var2 != null) {
                        mc8Var2.b(true);
                    }
                    nc8Var2.j(true);
                    nc8Var2.f(true);
                    nc8 nc8Var3 = uc8Var2.n;
                    if (nc8Var3 != null && (sc8Var = nc8Var3.a) != null && (nc8Var = uc8Var2.h) != null) {
                        sc8Var.a(nc8Var.h);
                        return;
                    }
                    return;
                }
                int i12 = nc8Var2.c0;
                if (i3 >= i12 && i3 < nc8Var2.d0) {
                    int i13 = i3 - i12;
                    if (nc8Var2.L == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    nc8Var2.n = 0L;
                                    nc8Var2.h = -1;
                                    nc8Var2.J = null;
                                    nc8Var2.r = null;
                                    nc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                nc8Var2.n = 0L;
                                nc8Var2.h = -1;
                                nc8Var2.J = null;
                                nc8Var2.r = ij7.p0(tL_starGiftUnique);
                                nc8Var2.s = null;
                            }
                            nc8Var2.j(true);
                            nc8Var2.i();
                            nc8Var2.f(true);
                            mc8 mc8Var3 = nc8Var2.E;
                            if (mc8Var3 != null) {
                                mc8Var3.b(true);
                            }
                        }
                    } else if (nc8Var2.K != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                nc8Var2.n = 0L;
                                nc8Var2.h = -1;
                                nc8Var2.r = null;
                                nc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            nc8Var2.n = 0L;
                            nc8Var2.h = -1;
                            nc8Var2.r = ij7.p0(tL_starGiftUnique2);
                            nc8Var2.s = null;
                        }
                        nc8Var2.J = tL_starGiftUnique2;
                        nc8Var2.j(true);
                        nc8Var2.i();
                        nc8Var2.f(true);
                        mc8 mc8Var4 = nc8Var2.E;
                        if (mc8Var4 != null) {
                            mc8Var4.b(true);
                        }
                    }
                }
            }
        });
        dc8Var.k(new hc8(this, i));
        addView(dc8Var, x2f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new ip2(2131232252, 0), 0, 1, 33);
        if (uc8Var.a) {
            i2 = 2131752403;
        } else {
            i2 = 2131743313;
        }
        String M0 = fi6.M0(i2, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = fi6.M0(2131743312, null);
        f(false);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        dc8Var.setItemAnimator(ve3Var);
        View view = new View(getContext());
        this.x = view;
        an0 an0Var = new an0(tm0Var.c(view, null, false));
        an0Var.b(-bm.M(24.0f), true);
        an0Var.H = 220;
        view.setBackground(an0Var);
        addView(view, x2f.e(-1, 72, 55));
        if (i == 0) {
            this.a = new sc8(uc8.z0(uc8Var), 0L, uc8.c0(uc8Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            an0 an0Var2 = new an0(tm0Var.c(view2, null, false));
            an0Var2.b(-bm.M(16.0f), false);
            view2.setBackground(an0Var2);
            addView(view2, x2f.e(-1, 16, 55));
            ic8 ic8Var = new ic8(getContext(), uc8.d0(uc8Var), 3, 0L, uc8.e0(uc8Var));
            this.w = ic8Var;
            ic8Var.setImportantForAccessibility(4);
            ic8Var.y = uc8Var;
            ic8Var.setClipToOutline(true);
            sj sjVar = zrc.a;
            ic8Var.setOutlineProvider(new xrc(0, bm.M(16.0f)));
            addView(ic8Var, x2f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        tc8 tc8Var = new tc8(getContext(), uc8.f0(uc8Var));
        this.F = tc8Var;
        rm0 c = uc8Var.F.c(tc8Var, null, false);
        xm0 xm0Var = new xm0(uc8.g0(uc8Var));
        xm0Var.e = new g10((byte) 19);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        c.q(xm0Var);
        c.s(bm.M(18.0f));
        c.T.e = true;
        tc8Var.I = c;
        tc8Var.H = c;
        tc8Var.G = new cc8(this, (byte) 0);
        tc8Var.setVisibility(4);
        addView(tc8Var, x2f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, x2f.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc8.a():boolean");
    }

    public final boolean b() {
        dc8 dc8Var = this.b;
        if (dc8Var != null) {
            for (int i = 0; i < dc8Var.getChildCount(); i++) {
                if (dc8Var.getChildAt(i) instanceof oo4) {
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
        uc8 uc8Var = this.q0;
        if (!z) {
            TLRPC.User f = uc8Var.getUserConfig().f();
            this.h = klc.n(f);
            this.n = klc.o(f);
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
            TLRPC.User f2 = uc8Var.getUserConfig().f();
            this.h = klc.f(f2);
            this.n = klc.g(f2);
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
        dc8 dc8Var = this.b;
        if (z) {
            dc8Var.H0();
        }
        d();
        if (z && (i = this.i0) >= 0) {
            this.c.g1(i, this.q0.f);
            dc8Var.post(new cc8(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        uc8 uc8Var = this.q0;
        oq4 oq4Var = this.e;
        if (tL_starGiftUnique != null) {
            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                oq4Var.b = g9b.u1(g9b.W0(fi6.a0(null, null, 2131745785, tL_starGiftUnique.getResellAmount(jk.b).d()), true), true);
                oq4Var.c = g9b.U0(fi6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                oq4Var.b = g9b.U0(fi6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                oq4Var.c = null;
            }
        } else {
            if (!uc8Var.getUserConfig().p() && !uc8Var.a) {
                obj = this.O;
            } else if (this.r != null) {
                obj = this.Q;
            } else {
                obj = this.P;
            }
            oq4Var.b = obj;
            oq4Var.c = null;
        }
        if (uc8Var.G0() == this) {
            uc8Var.S = this;
            uc8Var.R.i((CharSequence) oq4Var.b, z, true);
            uc8Var.R.g((SpannableStringBuilder) oq4Var.c, z);
        }
    }

    public final void g() {
        o61 o61Var = this.q0.R;
        if (o61Var != null) {
            o61Var.updateColors();
        }
        ic8 ic8Var = this.w;
        if (ic8Var != null) {
            ic8Var.invalidate();
        }
        j(true);
        bm.e0(this.b, new lc7(this, (byte) 10));
        tc8 tc8Var = this.F;
        if (tc8Var != null) {
            l(tc8Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.q0.f;
        float f = 0.0f;
        View view = this.x;
        tc8 tc8Var = this.F;
        if (tc8Var != null && (i = this.i0) >= 0) {
            yb5 yb5Var = this.c;
            this.G = yb5Var.m(i);
            dc8 dc8Var = this.b;
            int paddingTop = dc8Var.getPaddingTop() + i2;
            int K0 = yb5Var.K0();
            View view2 = this.G;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = z;
                this.H = !z;
                tc8Var.setVisibility(0);
                tc8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + dc8Var.getTop()) - tc8Var.getTop());
            } else if (K0 != -1 && K0 > this.i0) {
                this.I = true;
                this.H = false;
                tc8Var.setVisibility(0);
                tc8Var.setTranslationY((dc8Var.getTop() + paddingTop) - tc8Var.getTop());
            } else {
                this.I = false;
                this.H = false;
                tc8Var.setVisibility(0);
                tc8Var.setTranslationY((bm.M(1.0f) + getHeight()) - tc8Var.getTop());
            }
            boolean z2 = this.H;
            if (tc8Var.J != z2) {
                tc8Var.J = z2;
                tc8Var.invalidate();
            }
            if (this.I) {
                f = bm.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            dc8Var.invalidate();
            invalidate();
            return;
        }
        this.H = false;
        this.I = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (tc8Var != null) {
            tc8Var.setVisibility(4);
            boolean z3 = this.H;
            if (tc8Var.J != z3) {
                tc8Var.J = z3;
                tc8Var.invalidate();
            }
        }
    }

    public final void i() {
        xa7 messageObject;
        ic8 ic8Var = this.w;
        if (ic8Var != null) {
            yd2[] cells = ic8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    qc8 qc8Var = this.f;
                    if (qc8Var != null) {
                        messageObject.e1 = qc8Var.getColorId();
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
        uc8 uc8Var;
        wb8 wb8Var;
        qc8 qc8Var = this.f;
        if (qc8Var != null) {
            qc8Var.a(this.h, z);
        }
        sc8 sc8Var = this.a;
        if (sc8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                sc8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                sc8Var.c(xi7.a(this.r), z);
                sc8Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (ri3.z()) {
                    sc8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = ij7.s1(wkc.t0).X1(0L);
                    if (X1 != null) {
                        j = ri3.f(X1.emoji_status);
                    }
                    sc8Var.e(j, ri3.z(), z);
                }
                sc8Var.b(this.h, z);
                sc8Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.n0;
        if (!z4 && (wb8Var = (uc8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                wb8Var.c(xi7.a(tL_emojiStatusCollectible2), z);
            } else {
                wb8Var.b(uc8.s0(uc8Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.W;
            k();
            int i2 = this.W;
            gc8 gc8Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    gc8Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                gc8Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            dc8 dc8Var = this.b;
            if (i3 < dc8Var.getChildCount()) {
                View childAt = dc8Var.getChildAt(i3);
                if (childAt instanceof ac8) {
                    ac8 ac8Var = (ac8) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == ac8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == ac8Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ac8Var.b(z3, true);
                } else if (childAt instanceof h35) {
                    h35 h35Var = (h35) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == h35Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == h35Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h35Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        r6b r6bVar;
        uc8 uc8Var = this.q0;
        r6b r6bVar2 = uc8Var.b;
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
            r6bVar = uc8Var.c;
        } else {
            r6bVar = r6bVar2;
        }
        if ((!z || z) && r6bVar != null) {
            ArrayList arrayList2 = r6bVar.l;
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
                if (!r6bVar2.i && r6bVar2.j) {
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
                    r6bVar.a();
                }
            } else if (this.K != null) {
                long e = wkc.h(uc8.r0(uc8Var)).e();
                for (int i9 = 0; i9 < this.K.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i9);
                    if (ri3.n(tL_starGiftUnique.owner_id) != e && ri3.n(tL_starGiftUnique.host_id) != e) {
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
                ul9 ul9Var = this.K;
                if (ul9Var.y || !ul9Var.z) {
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
        tc8 tc8Var = this.F;
        if (tc8Var != null) {
            tc8Var.post(new cc8(this, (byte) 1));
        }
    }

    public final void l(tc8 tc8Var) {
        int i;
        int i2 = vxb.X5;
        uc8 uc8Var = this.q0;
        int themedColor = uc8Var.getThemedColor(i2);
        uc8Var.getThemedColor(vxb.U6);
        int themedColor2 = uc8Var.getThemedColor(vxb.t6);
        int themedColor3 = uc8Var.getThemedColor(vxb.A6);
        tc8Var.w.setColor(themedColor);
        tc8Var.y = vxb.p1(0.06f, themedColor3);
        tc8Var.E = themedColor2;
        tc8Var.F = themedColor3;
        cv cvVar = tc8Var.a;
        for (int i3 = 0; i3 < cvVar.getChildCount(); i3++) {
            View childAt = cvVar.getChildAt(i3);
            int T = RecyclerView.T(childAt);
            if (T != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (T == tc8Var.d) {
                    i = tc8Var.F;
                } else {
                    i = tc8Var.E;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        cvVar.invalidate();
        tc8Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        dc8 dc8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            ic8 ic8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + ic8Var.getMeasuredHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) ic8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) dc8Var.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            dc8Var.setPadding(dc8Var.getPaddingLeft(), bm.M(16.0f), dc8Var.getPaddingRight(), dc8Var.getPaddingBottom());
        } else {
            this.o0 = bm.M(230.0f) + bm.m;
            ((ViewGroup.MarginLayoutParams) dc8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
