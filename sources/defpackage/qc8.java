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
public final class qc8 extends FrameLayout {
    public static final int r0 = 0;
    public pc8 E;
    public final wc8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public xl9 K;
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
    public final vc8 a;
    public int a0;
    public final gc8 b;
    public int b0;
    public final ac5 c;
    public int c0;
    public final jc8 d;
    public int d0;
    public final qq4 e;
    public int e0;
    public tc8 f;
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
    public nc8 p0;
    public final xc8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final lc8 w;
    public final View x;
    public final View y;

    public qc8(xc8 xc8Var, Context context, final int i) {
        super(context);
        int i2;
        this.q0 = xc8Var;
        this.e = new qq4((byte) 14);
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
        yxb resourceProvider = xc8Var.getResourceProvider();
        tm0 tm0Var = xc8Var.H;
        gc8 gc8Var = new gc8(this, context2, resourceProvider, i);
        this.b = gc8Var;
        gc8Var.setClipToPadding(false);
        gc8Var.setSections(true);
        ((ve3) gc8Var.getItemAnimator()).m = false;
        getContext();
        ac5 ac5Var = new ac5(3);
        this.c = ac5Var;
        ac5Var.O = new is1(this, (byte) 11);
        gc8Var.i(new ks(this, (byte) 9));
        gc8Var.setLayoutManager(ac5Var);
        jc8 jc8Var = new jc8(this, context, i);
        this.d = jc8Var;
        gc8Var.setAdapter(jc8Var);
        gc8Var.setOnItemClickListener(new rf9() {
            @Override
            public final void c(int i3, View view) {
                vc8 vc8Var;
                qc8 qc8Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                qc8 qc8Var2 = qc8.this;
                xc8 xc8Var2 = qc8Var2.q0;
                ArrayList arrayList = qc8Var2.m0;
                if (view instanceof pc8) {
                    pc8 pc8Var = (pc8) view;
                    boolean z = qc8Var2.n0;
                    if (qc8Var2.p0 == null) {
                        om omVar = pc8Var.c;
                        baa[] baaVarArr = new baa[1];
                        Point point = bm.q;
                        int min = (int) Math.min(bm.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                        if (omVar != null) {
                            omVar.f();
                            pc8Var.c();
                            Rect rect = bm.Q;
                            rect.set(omVar.getBounds());
                            if (z) {
                                i5 = (bm.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(pc8Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                            }
                            i4 = bm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = qc8Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        yxb resourceProvider2 = xc8Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        mc8 mc8Var = new mc8(qc8Var2, xc8Var2, context3, valueOf2, i6, resourceProvider2, i7, pc8Var.a(), pc8Var, baaVarArr);
                        mc8Var.h1 = true;
                        long j = qc8Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        mc8Var.setSelected(valueOf);
                        mc8Var.setSaveState(3);
                        mc8Var.y(omVar, pc8Var);
                        nc8 nc8Var = new nc8(qc8Var2, mc8Var);
                        qc8Var2.p0 = nc8Var;
                        baaVarArr[0] = nc8Var;
                        if (hi6.a0) {
                            i9 = 3;
                        }
                        nc8Var.showAsDropDown(pc8Var, 0, i10, i9 | 48);
                        baaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = qc8Var2.W;
                boolean z2 = i;
                if (i3 == i11) {
                    qc8Var2.h = -1;
                    qc8Var2.n = 0L;
                    qc8Var2.r = null;
                    qc8Var2.s = null;
                    qc8Var2.J = null;
                    qc8Var2.i();
                    if (!z2) {
                        xc8Var2.h.i();
                    }
                    pc8 pc8Var2 = qc8Var2.E;
                    if (pc8Var2 != null) {
                        pc8Var2.b(true);
                    }
                    qc8Var2.j(true);
                    qc8Var2.f(true);
                    qc8 qc8Var3 = xc8Var2.n;
                    if (qc8Var3 != null && (vc8Var = qc8Var3.a) != null && (qc8Var = xc8Var2.h) != null) {
                        vc8Var.a(qc8Var.h);
                        return;
                    }
                    return;
                }
                int i12 = qc8Var2.c0;
                if (i3 >= i12 && i3 < qc8Var2.d0) {
                    int i13 = i3 - i12;
                    if (qc8Var2.L == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    qc8Var2.n = 0L;
                                    qc8Var2.h = -1;
                                    qc8Var2.J = null;
                                    qc8Var2.r = null;
                                    qc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                qc8Var2.n = 0L;
                                qc8Var2.h = -1;
                                qc8Var2.J = null;
                                qc8Var2.r = lj7.p0(tL_starGiftUnique);
                                qc8Var2.s = null;
                            }
                            qc8Var2.j(true);
                            qc8Var2.i();
                            qc8Var2.f(true);
                            pc8 pc8Var3 = qc8Var2.E;
                            if (pc8Var3 != null) {
                                pc8Var3.b(true);
                            }
                        }
                    } else if (qc8Var2.K != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                qc8Var2.n = 0L;
                                qc8Var2.h = -1;
                                qc8Var2.r = null;
                                qc8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            qc8Var2.n = 0L;
                            qc8Var2.h = -1;
                            qc8Var2.r = lj7.p0(tL_starGiftUnique2);
                            qc8Var2.s = null;
                        }
                        qc8Var2.J = tL_starGiftUnique2;
                        qc8Var2.j(true);
                        qc8Var2.i();
                        qc8Var2.f(true);
                        pc8 pc8Var4 = qc8Var2.E;
                        if (pc8Var4 != null) {
                            pc8Var4.b(true);
                        }
                    }
                }
            }
        });
        gc8Var.k(new kc8(this, i));
        addView(gc8Var, h3f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new ip2(2131232252, 0), 0, 1, 33);
        if (xc8Var.a) {
            i2 = 2131752403;
        } else {
            i2 = 2131743313;
        }
        String M0 = hi6.M0(i2, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = hi6.M0(2131743312, null);
        f(false);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        gc8Var.setItemAnimator(ve3Var);
        View view = new View(getContext());
        this.x = view;
        an0 an0Var = new an0(tm0Var.c(view, null, false));
        an0Var.b(-bm.M(24.0f), true);
        an0Var.H = 220;
        view.setBackground(an0Var);
        addView(view, h3f.e(-1, 72, 55));
        if (i == 0) {
            this.a = new vc8(xc8.z0(xc8Var), 0L, xc8.c0(xc8Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            an0 an0Var2 = new an0(tm0Var.c(view2, null, false));
            an0Var2.b(-bm.M(16.0f), false);
            view2.setBackground(an0Var2);
            addView(view2, h3f.e(-1, 16, 55));
            lc8 lc8Var = new lc8(getContext(), xc8.d0(xc8Var), 3, 0L, xc8.e0(xc8Var));
            this.w = lc8Var;
            lc8Var.setImportantForAccessibility(4);
            lc8Var.y = xc8Var;
            lc8Var.setClipToOutline(true);
            sj sjVar = hsc.a;
            lc8Var.setOutlineProvider(new fsc(0, bm.M(16.0f)));
            addView(lc8Var, h3f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        wc8 wc8Var = new wc8(getContext(), xc8.f0(xc8Var));
        this.F = wc8Var;
        rm0 c = xc8Var.F.c(wc8Var, null, false);
        xm0 xm0Var = new xm0(xc8.g0(xc8Var));
        xm0Var.e = new g10((byte) 19);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        c.q(xm0Var);
        c.s(bm.M(18.0f));
        c.T.e = true;
        wc8Var.I = c;
        wc8Var.H = c;
        wc8Var.G = new fc8(this, (byte) 0);
        wc8Var.setVisibility(4);
        addView(wc8Var, h3f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, h3f.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc8.a():boolean");
    }

    public final boolean b() {
        gc8 gc8Var = this.b;
        if (gc8Var != null) {
            for (int i = 0; i < gc8Var.getChildCount(); i++) {
                if (gc8Var.getChildAt(i) instanceof qo4) {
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
        xc8 xc8Var = this.q0;
        if (!z) {
            TLRPC.User f = xc8Var.getUserConfig().f();
            this.h = rlc.n(f);
            this.n = rlc.o(f);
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
            TLRPC.User f2 = xc8Var.getUserConfig().f();
            this.h = rlc.f(f2);
            this.n = rlc.g(f2);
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
        gc8 gc8Var = this.b;
        if (z) {
            gc8Var.H0();
        }
        d();
        if (z && (i = this.i0) >= 0) {
            this.c.g1(i, this.q0.f);
            gc8Var.post(new fc8(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        xc8 xc8Var = this.q0;
        qq4 qq4Var = this.e;
        if (tL_starGiftUnique != null) {
            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                qq4Var.b = j9b.u1(j9b.W0(hi6.a0(null, null, 2131745785, tL_starGiftUnique.getResellAmount(jk.b).d()), true), true);
                qq4Var.c = j9b.U0(hi6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                qq4Var.b = j9b.U0(hi6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                qq4Var.c = null;
            }
        } else {
            if (!xc8Var.getUserConfig().p() && !xc8Var.a) {
                obj = this.O;
            } else if (this.r != null) {
                obj = this.Q;
            } else {
                obj = this.P;
            }
            qq4Var.b = obj;
            qq4Var.c = null;
        }
        if (xc8Var.G0() == this) {
            xc8Var.S = this;
            xc8Var.R.i((CharSequence) qq4Var.b, z, true);
            xc8Var.R.g((SpannableStringBuilder) qq4Var.c, z);
        }
    }

    public final void g() {
        o61 o61Var = this.q0.R;
        if (o61Var != null) {
            o61Var.updateColors();
        }
        lc8 lc8Var = this.w;
        if (lc8Var != null) {
            lc8Var.invalidate();
        }
        j(true);
        bm.e0(this.b, new lb7(this, (byte) 11));
        wc8 wc8Var = this.F;
        if (wc8Var != null) {
            l(wc8Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.q0.f;
        float f = 0.0f;
        View view = this.x;
        wc8 wc8Var = this.F;
        if (wc8Var != null && (i = this.i0) >= 0) {
            ac5 ac5Var = this.c;
            this.G = ac5Var.m(i);
            gc8 gc8Var = this.b;
            int paddingTop = gc8Var.getPaddingTop() + i2;
            int K0 = ac5Var.K0();
            View view2 = this.G;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = z;
                this.H = !z;
                wc8Var.setVisibility(0);
                wc8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + gc8Var.getTop()) - wc8Var.getTop());
            } else if (K0 != -1 && K0 > this.i0) {
                this.I = true;
                this.H = false;
                wc8Var.setVisibility(0);
                wc8Var.setTranslationY((gc8Var.getTop() + paddingTop) - wc8Var.getTop());
            } else {
                this.I = false;
                this.H = false;
                wc8Var.setVisibility(0);
                wc8Var.setTranslationY((bm.M(1.0f) + getHeight()) - wc8Var.getTop());
            }
            boolean z2 = this.H;
            if (wc8Var.J != z2) {
                wc8Var.J = z2;
                wc8Var.invalidate();
            }
            if (this.I) {
                f = bm.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            gc8Var.invalidate();
            invalidate();
            return;
        }
        this.H = false;
        this.I = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (wc8Var != null) {
            wc8Var.setVisibility(4);
            boolean z3 = this.H;
            if (wc8Var.J != z3) {
                wc8Var.J = z3;
                wc8Var.invalidate();
            }
        }
    }

    public final void i() {
        ab7 messageObject;
        lc8 lc8Var = this.w;
        if (lc8Var != null) {
            yd2[] cells = lc8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    tc8 tc8Var = this.f;
                    if (tc8Var != null) {
                        messageObject.e1 = tc8Var.getColorId();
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
        xc8 xc8Var;
        zb8 zb8Var;
        tc8 tc8Var = this.f;
        if (tc8Var != null) {
            tc8Var.a(this.h, z);
        }
        vc8 vc8Var = this.a;
        if (vc8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                vc8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                vc8Var.c(aj7.a(this.r), z);
                vc8Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (si3.z()) {
                    vc8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = lj7.s1(dlc.t0).X1(0L);
                    if (X1 != null) {
                        j = si3.f(X1.emoji_status);
                    }
                    vc8Var.e(j, si3.z(), z);
                }
                vc8Var.b(this.h, z);
                vc8Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.n0;
        if (!z4 && (zb8Var = (xc8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                zb8Var.c(aj7.a(tL_emojiStatusCollectible2), z);
            } else {
                zb8Var.b(xc8.s0(xc8Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.W;
            k();
            int i2 = this.W;
            jc8 jc8Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    jc8Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                jc8Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            gc8 gc8Var = this.b;
            if (i3 < gc8Var.getChildCount()) {
                View childAt = gc8Var.getChildAt(i3);
                if (childAt instanceof dc8) {
                    dc8 dc8Var = (dc8) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == dc8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == dc8Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    dc8Var.b(z3, true);
                } else if (childAt instanceof j35) {
                    j35 j35Var = (j35) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == j35Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == j35Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j35Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        u6b u6bVar;
        xc8 xc8Var = this.q0;
        u6b u6bVar2 = xc8Var.b;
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
            u6bVar = xc8Var.c;
        } else {
            u6bVar = u6bVar2;
        }
        if ((!z || z) && u6bVar != null) {
            ArrayList arrayList2 = u6bVar.l;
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
                if (!u6bVar2.i && u6bVar2.j) {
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
                    u6bVar.a();
                }
            } else if (this.K != null) {
                long e = dlc.h(xc8.r0(xc8Var)).e();
                for (int i9 = 0; i9 < this.K.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i9);
                    if (si3.n(tL_starGiftUnique.owner_id) != e && si3.n(tL_starGiftUnique.host_id) != e) {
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
                xl9 xl9Var = this.K;
                if (xl9Var.y || !xl9Var.z) {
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
        wc8 wc8Var = this.F;
        if (wc8Var != null) {
            wc8Var.post(new fc8(this, (byte) 1));
        }
    }

    public final void l(wc8 wc8Var) {
        int i;
        int i2 = cyb.X5;
        xc8 xc8Var = this.q0;
        int themedColor = xc8Var.getThemedColor(i2);
        xc8Var.getThemedColor(cyb.U6);
        int themedColor2 = xc8Var.getThemedColor(cyb.t6);
        int themedColor3 = xc8Var.getThemedColor(cyb.A6);
        wc8Var.w.setColor(themedColor);
        wc8Var.y = cyb.p1(0.06f, themedColor3);
        wc8Var.E = themedColor2;
        wc8Var.F = themedColor3;
        cv cvVar = wc8Var.a;
        for (int i3 = 0; i3 < cvVar.getChildCount(); i3++) {
            View childAt = cvVar.getChildAt(i3);
            int T = RecyclerView.T(childAt);
            if (T != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (T == wc8Var.d) {
                    i = wc8Var.F;
                } else {
                    i = wc8Var.E;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        cvVar.invalidate();
        wc8Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        gc8 gc8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            lc8 lc8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + lc8Var.getMeasuredHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) lc8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) gc8Var.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            gc8Var.setPadding(gc8Var.getPaddingLeft(), bm.M(16.0f), gc8Var.getPaddingRight(), gc8Var.getPaddingBottom());
        } else {
            this.o0 = bm.M(230.0f) + bm.m;
            ((ViewGroup.MarginLayoutParams) gc8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
