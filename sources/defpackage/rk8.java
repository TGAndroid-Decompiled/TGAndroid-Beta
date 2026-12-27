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
public final class rk8 extends FrameLayout {
    public static final int u0 = 0;
    public qk8 H;
    public final xk8 I;
    public View J;
    public boolean K;
    public boolean L;
    public TL_stars.TL_starGiftUnique M;
    public ju9 N;
    public TL_stars.StarGift O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final wk8 a;
    public final int a0;
    public final ik8 b;
    public int b0;
    public final rh5 c;
    public int c0;
    public final kk8 d;
    public int d0;
    public final ti4 e;
    public int e0;
    public uk8 f;
    public int f0;
    public int g0;
    public int h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public final ArrayList p0;
    public final boolean q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public int r0;
    public TLRPC.TL_peerColorCollectible s;
    public ok8 s0;
    public final yk8 t0;
    public final mk8 w;
    public final View x;
    public final View y;

    public rk8(yk8 yk8Var, Context context, final int i) {
        super(context);
        int i2;
        this.t0 = yk8Var;
        this.e = new ti4((byte) 18, false);
        this.h = -1;
        this.n = 0L;
        this.r = null;
        this.s = null;
        this.O = null;
        this.P = new ArrayList();
        this.Q = new HashMap();
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.p0 = new ArrayList();
        this.q0 = i;
        c();
        Context context2 = getContext();
        krd resourceProvider = yk8Var.getResourceProvider();
        go0 go0Var = yk8Var.K;
        ik8 ik8Var = new ik8(this, context2, resourceProvider, i);
        this.b = ik8Var;
        ik8Var.setClipToPadding(false);
        ik8Var.setSections(true);
        ((lh3) ik8Var.getItemAnimator()).m = false;
        getContext();
        rh5 rh5Var = new rh5(3);
        this.c = rh5Var;
        rh5Var.O = new rt0(this, (byte) 12);
        ik8Var.i(new kt(this, (byte) 12));
        ik8Var.setLayoutManager(rh5Var);
        kk8 kk8Var = new kk8(this, context, i);
        this.d = kk8Var;
        ik8Var.setAdapter(kk8Var);
        ik8Var.setOnItemClickListener(new co9() {
            @Override
            public final void e(int i3, View view) {
                wk8 wk8Var;
                rk8 rk8Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                rk8 rk8Var2 = rk8.this;
                yk8 yk8Var2 = rk8Var2.t0;
                ArrayList arrayList = rk8Var2.p0;
                if (view instanceof qk8) {
                    qk8 qk8Var = (qk8) view;
                    boolean z = rk8Var2.q0;
                    if (rk8Var2.s0 == null) {
                        nn nnVar = qk8Var.c;
                        gja[] gjaVarArr = new gja[1];
                        Point point = an.q;
                        int min = (int) Math.min(an.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(an.M(324.0f), point.x * 0.95f);
                        if (nnVar != null) {
                            nnVar.f();
                            qk8Var.c();
                            Rect rect = an.Q;
                            rect.set(nnVar.getBounds());
                            if (z) {
                                i5 = (an.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(qk8Var.getHeight() - rect.centerY())) - an.M(16.0f);
                            }
                            i4 = an.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = rk8Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        krd resourceProvider2 = yk8Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        nk8 nk8Var = new nk8(rk8Var2, yk8Var2, context3, valueOf2, i6, resourceProvider2, i7, qk8Var.a(), qk8Var, gjaVarArr);
                        nk8Var.k1 = true;
                        long j = rk8Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        nk8Var.setSelected(valueOf);
                        nk8Var.setSaveState(3);
                        nk8Var.x(nnVar, qk8Var);
                        ok8 ok8Var = new ok8(rk8Var2, nk8Var);
                        rk8Var2.s0 = ok8Var;
                        gjaVarArr[0] = ok8Var;
                        if (qo6.a0) {
                            i9 = 3;
                        }
                        ok8Var.showAsDropDown(qk8Var, 0, i10, i9 | 48);
                        gjaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = rk8Var2.c0;
                boolean z2 = i;
                if (i3 == i11) {
                    rk8Var2.h = -1;
                    rk8Var2.n = 0L;
                    rk8Var2.r = null;
                    rk8Var2.s = null;
                    rk8Var2.M = null;
                    rk8Var2.i();
                    if (!z2) {
                        yk8Var2.h.i();
                    }
                    qk8 qk8Var2 = rk8Var2.H;
                    if (qk8Var2 != null) {
                        qk8Var2.b(true);
                    }
                    rk8Var2.j(true);
                    rk8Var2.f(true);
                    rk8 rk8Var3 = yk8Var2.n;
                    if (rk8Var3 != null && (wk8Var = rk8Var3.a) != null && (rk8Var = yk8Var2.h) != null) {
                        wk8Var.a(rk8Var.h);
                        return;
                    }
                    return;
                }
                int i12 = rk8Var2.f0;
                if (i3 >= i12 && i3 < rk8Var2.g0) {
                    int i13 = i3 - i12;
                    if (rk8Var2.O == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    rk8Var2.n = 0L;
                                    rk8Var2.h = -1;
                                    rk8Var2.M = null;
                                    rk8Var2.r = null;
                                    rk8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                rk8Var2.n = 0L;
                                rk8Var2.h = -1;
                                rk8Var2.M = null;
                                rk8Var2.r = kq7.q0(tL_starGiftUnique);
                                rk8Var2.s = null;
                            }
                            rk8Var2.j(true);
                            rk8Var2.i();
                            rk8Var2.f(true);
                            qk8 qk8Var3 = rk8Var2.H;
                            if (qk8Var3 != null) {
                                qk8Var3.b(true);
                            }
                        }
                    } else if (rk8Var2.N != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                rk8Var2.n = 0L;
                                rk8Var2.h = -1;
                                rk8Var2.r = null;
                                rk8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            rk8Var2.n = 0L;
                            rk8Var2.h = -1;
                            rk8Var2.r = kq7.q0(tL_starGiftUnique2);
                            rk8Var2.s = null;
                        }
                        rk8Var2.M = tL_starGiftUnique2;
                        rk8Var2.j(true);
                        rk8Var2.i();
                        rk8Var2.f(true);
                        qk8 qk8Var4 = rk8Var2.H;
                        if (qk8Var4 != null) {
                            qk8Var4.b(true);
                        }
                    }
                }
            }
        });
        ik8Var.l(new lk8(this, i));
        addView(ik8Var, tzg.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new hr2(2131232257, 0), 0, 1, 33);
        if (yk8Var.a) {
            i2 = 2131752368;
        } else {
            i2 = 2131743204;
        }
        String M0 = qo6.M0(i2, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = qo6.M0(2131743203, null);
        f(false);
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        ik8Var.setItemAnimator(lh3Var);
        View view = new View(getContext());
        this.x = view;
        no0 no0Var = new no0(go0Var.c(view, null, false));
        no0Var.b(-an.M(24.0f), true);
        no0Var.K = 220;
        view.setBackground(no0Var);
        addView(view, tzg.e(-1, 72, 55));
        if (i == 0) {
            this.a = new wk8(yk8.G0(yk8Var), 0L, yk8.j0(yk8Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            no0 no0Var2 = new no0(go0Var.c(view2, null, false));
            no0Var2.b(-an.M(16.0f), false);
            view2.setBackground(no0Var2);
            addView(view2, tzg.e(-1, 16, 55));
            mk8 mk8Var = new mk8(getContext(), yk8.k0(yk8Var), 3, 0L, yk8.l0(yk8Var));
            this.w = mk8Var;
            mk8Var.setImportantForAccessibility(4);
            mk8Var.y = yk8Var;
            mk8Var.setClipToOutline(true);
            sk skVar = joe.a;
            mk8Var.setOutlineProvider(new hoe(0, an.M(16.0f)));
            addView(mk8Var, tzg.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        xk8 xk8Var = new xk8(getContext(), yk8.m0(yk8Var));
        this.I = xk8Var;
        eo0 c = yk8Var.I.c(xk8Var, null, false);
        jo0 jo0Var = new jo0(yk8.n0(yk8Var));
        jo0Var.e = new yz((byte) 22);
        jo0Var.f(0, 0);
        jo0Var.e(0, 0);
        jo0Var.d(0, 0);
        c.q(jo0Var);
        c.s(an.M(18.0f));
        c.V.e = true;
        xk8Var.L = c;
        xk8Var.K = c;
        xk8Var.J = new hk8(this, (byte) 0);
        xk8Var.setVisibility(4);
        addView(xk8Var, tzg.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, tzg.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk8.a():boolean");
    }

    public final boolean b() {
        ik8 ik8Var = this.b;
        if (ik8Var != null) {
            for (int i = 0; i < ik8Var.getChildCount(); i++) {
                if (ik8Var.getChildAt(i) instanceof it4) {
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
        boolean z = this.q0;
        yk8 yk8Var = this.t0;
        if (!z) {
            TLRPC.User f = yk8Var.getUserConfig().f();
            this.h = zfe.n(f);
            this.n = zfe.o(f);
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
            TLRPC.User f2 = yk8Var.getUserConfig().f();
            this.h = zfe.f(f2);
            this.n = zfe.g(f2);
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
        if (view == this.I && !this.L) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        int i;
        boolean z = this.L;
        ik8 ik8Var = this.b;
        if (z) {
            ik8Var.I0();
        }
        d();
        if (z && (i = this.l0) >= 0) {
            this.c.g1(i, this.t0.f);
            ik8Var.post(new hk8(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.M;
        yk8 yk8Var = this.t0;
        ti4 ti4Var = this.e;
        if (tL_starGiftUnique != null) {
            hl resellAmount = tL_starGiftUnique.getResellAmount(il.a);
            if (tL_starGiftUnique.resale_ton_only) {
                ti4Var.b = wib.B1(wib.d1(qo6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(il.b).d()), true), true);
                ti4Var.c = wib.b1(qo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                ti4Var.b = wib.b1(qo6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                ti4Var.c = null;
            }
        } else {
            if (!yk8Var.getUserConfig().p() && !yk8Var.a) {
                obj = this.R;
            } else if (this.r != null) {
                obj = this.T;
            } else {
                obj = this.S;
            }
            ti4Var.b = obj;
            ti4Var.c = null;
        }
        if (yk8Var.N0() == this) {
            yk8Var.V = this;
            yk8Var.U.i((CharSequence) ti4Var.b, z, true);
            yk8Var.U.g((SpannableStringBuilder) ti4Var.c, z);
        }
    }

    public final void g() {
        z71 z71Var = this.t0.U;
        if (z71Var != null) {
            z71Var.updateColors();
        }
        mk8 mk8Var = this.w;
        if (mk8Var != null) {
            mk8Var.invalidate();
        }
        j(true);
        an.e0(this.b, new gi7(this, (byte) 11));
        xk8 xk8Var = this.I;
        if (xk8Var != null) {
            l(xk8Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.t0.f;
        float f = 0.0f;
        View view = this.x;
        xk8 xk8Var = this.I;
        if (xk8Var != null && (i = this.l0) >= 0) {
            rh5 rh5Var = this.c;
            this.J = rh5Var.m(i);
            ik8 ik8Var = this.b;
            int paddingTop = ik8Var.getPaddingTop() + i2;
            int K0 = rh5Var.K0();
            View view2 = this.J;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.L = z;
                this.K = !z;
                xk8Var.setVisibility(0);
                xk8Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + ik8Var.getTop()) - xk8Var.getTop());
            } else if (K0 != -1 && K0 > this.l0) {
                this.L = true;
                this.K = false;
                xk8Var.setVisibility(0);
                xk8Var.setTranslationY((ik8Var.getTop() + paddingTop) - xk8Var.getTop());
            } else {
                this.L = false;
                this.K = false;
                xk8Var.setVisibility(0);
                xk8Var.setTranslationY((an.M(1.0f) + getHeight()) - xk8Var.getTop());
            }
            boolean z2 = this.K;
            if (xk8Var.M != z2) {
                xk8Var.M = z2;
                xk8Var.invalidate();
            }
            if (this.L) {
                f = an.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            ik8Var.invalidate();
            invalidate();
            return;
        }
        this.K = false;
        this.L = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (xk8Var != null) {
            xk8Var.setVisibility(4);
            boolean z3 = this.K;
            if (xk8Var.M != z3) {
                xk8Var.M = z3;
                xk8Var.invalidate();
            }
        }
    }

    public final void i() {
        vh7 messageObject;
        mk8 mk8Var = this.w;
        if (mk8Var != null) {
            wf2[] cells = mk8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                wf2 wf2Var = cells[i];
                if (wf2Var != null && (messageObject = wf2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    uk8 uk8Var = this.f;
                    if (uk8Var != null) {
                        messageObject.e1 = uk8Var.getColorId();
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
        yk8 yk8Var;
        bk8 bk8Var;
        uk8 uk8Var = this.f;
        if (uk8Var != null) {
            uk8Var.a(this.h, z);
        }
        wk8 wk8Var = this.a;
        if (wk8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                wk8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                wk8Var.c(aq7.a(this.r), z);
                wk8Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (dm3.z()) {
                    wk8Var.e(0L, false, z);
                } else {
                    TLRPC.User b2 = kq7.w1(mfe.w0).b2(0L);
                    if (b2 != null) {
                        j = dm3.f(b2.emoji_status);
                    }
                    wk8Var.e(j, dm3.z(), z);
                }
                wk8Var.b(this.h, z);
                wk8Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.q0;
        if (!z4 && (bk8Var = (yk8Var = this.t0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                bk8Var.c(aq7.a(tL_emojiStatusCollectible2), z);
            } else {
                bk8Var.b(yk8.z0(yk8Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.c0;
            k();
            int i2 = this.c0;
            kk8 kk8Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    kk8Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                kk8Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            ik8 ik8Var = this.b;
            if (i3 < ik8Var.getChildCount()) {
                View childAt = ik8Var.getChildAt(i3);
                if (childAt instanceof fk8) {
                    fk8 fk8Var = (fk8) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == fk8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == fk8Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    fk8Var.b(z3, true);
                } else if (childAt instanceof r85) {
                    r85 r85Var = (r85) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == r85Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == r85Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r85Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        jgb jgbVar;
        yk8 yk8Var = this.t0;
        jgb jgbVar2 = yk8Var.b;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.g0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.j0 = 0;
        ArrayList arrayList = this.p0;
        arrayList.clear();
        this.U = 0;
        this.W = 1;
        int i2 = 3;
        this.o0 = 3;
        this.V = 2;
        boolean z = this.q0;
        if (!z && (this.h >= 0 || this.r != null || this.s != null)) {
            this.c0 = 3;
            i = 5;
            this.o0 = 5;
            this.d0 = 4;
        } else {
            i = 3;
        }
        if (z) {
            jgbVar = yk8Var.c;
        } else {
            jgbVar = jgbVar2;
        }
        if ((!z || z) && jgbVar != null) {
            ArrayList arrayList2 = jgbVar.l;
            this.o0 = i + 1;
            this.l0 = i;
            if (this.O == null) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) arrayList2.get(i3)).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                int i4 = this.o0;
                this.f0 = i4;
                this.o0 = arrayList.size() + i4;
                int size = arrayList.size() + this.j0;
                this.j0 = size;
                int i5 = this.o0;
                this.g0 = i5;
                if (!jgbVar2.i && jgbVar2.j) {
                    if (arrayList.isEmpty()) {
                        int i6 = this.o0;
                        this.n0 = i6;
                        this.o0 = i6 + 2;
                        this.m0 = i6 + 1;
                    }
                } else {
                    this.h0 = i5;
                    int i7 = 3 - (size % 3);
                    if (size <= 0) {
                        i2 = 9;
                    } else if (i7 > 0) {
                        i2 = i7;
                    }
                    int i8 = i5 + i2;
                    this.o0 = i8;
                    this.j0 = size + i2;
                    this.i0 = i8;
                }
                if (b()) {
                    jgbVar.a();
                }
            } else if (this.N != null) {
                long e = mfe.h(yk8.y0(yk8Var)).e();
                for (int i9 = 0; i9 < this.N.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.N.e.get(i9);
                    if (dm3.n(tL_starGiftUnique.owner_id) != e && dm3.n(tL_starGiftUnique.host_id) != e) {
                        arrayList.add(tL_starGiftUnique);
                    }
                }
                int i10 = this.o0;
                this.f0 = i10;
                this.o0 = arrayList.size() + i10;
                int size2 = arrayList.size() + this.j0;
                this.j0 = size2;
                int i11 = this.o0;
                this.g0 = i11;
                ju9 ju9Var = this.N;
                if (ju9Var.z || !ju9Var.A) {
                    this.h0 = i11;
                    int i12 = 3 - (size2 % 3);
                    if (size2 <= 0) {
                        i2 = 9;
                    } else if (i12 > 0) {
                        i2 = i12;
                    }
                    int i13 = i11 + i2;
                    this.o0 = i13;
                    this.j0 = size2 + i2;
                    this.i0 = i13;
                }
                if (b()) {
                    this.N.q(false);
                }
            }
            int i14 = this.o0;
            i = i14 + 1;
            this.o0 = i;
            this.k0 = i14;
        }
        this.o0 = i + 1;
        this.b0 = i;
        xk8 xk8Var = this.I;
        if (xk8Var != null) {
            xk8Var.post(new hk8(this, (byte) 1));
        }
    }

    public final void l(xk8 xk8Var) {
        int i;
        int i2 = ord.X5;
        yk8 yk8Var = this.t0;
        int themedColor = yk8Var.getThemedColor(i2);
        yk8Var.getThemedColor(ord.U6);
        int themedColor2 = yk8Var.getThemedColor(ord.t6);
        int themedColor3 = yk8Var.getThemedColor(ord.A6);
        xk8Var.w.setColor(themedColor);
        xk8Var.y = ord.q1(0.06f, themedColor3);
        xk8Var.H = themedColor2;
        xk8Var.I = themedColor3;
        cw cwVar = xk8Var.a;
        for (int i3 = 0; i3 < cwVar.getChildCount(); i3++) {
            View childAt = cwVar.getChildAt(i3);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (U == xk8Var.d) {
                    i = xk8Var.I;
                } else {
                    i = xk8Var.H;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        cwVar.invalidate();
        xk8Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        ik8 ik8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            mk8 mk8Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + mk8Var.getMeasuredHeight() + an.m;
            ((ViewGroup.MarginLayoutParams) mk8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + an.m;
            ((ViewGroup.MarginLayoutParams) ik8Var.getLayoutParams()).topMargin = this.r0 - an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - an.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - an.M(16.0f);
            ik8Var.setPadding(ik8Var.getPaddingLeft(), an.M(16.0f), ik8Var.getPaddingRight(), ik8Var.getPaddingBottom());
        } else {
            this.r0 = an.M(230.0f) + an.m;
            ((ViewGroup.MarginLayoutParams) ik8Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - an.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
