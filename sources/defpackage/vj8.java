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
import org.telegram.ui.ActionBar.e;
public final class vj8 extends FrameLayout {
    public static final int u0 = 0;
    public uj8 H;
    public final bk8 I;
    public View J;
    public boolean K;
    public boolean L;
    public TL_stars.TL_starGiftUnique M;
    public ot9 N;
    public TL_stars.StarGift O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final ak8 a;
    public final int a0;
    public final lj8 b;
    public int b0;
    public final wh5 c;
    public int c0;
    public final oj8 d;
    public int d0;
    public final yi4 e;
    public int e0;
    public yj8 f;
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
    public sj8 s0;
    public final ck8 t0;
    public final qj8 w;
    public final View x;
    public final View y;

    public vj8(ck8 ck8Var, Context context, final int i) {
        super(context);
        int i2;
        dx5 dx5Var;
        z6c z6cVar;
        z6c z6cVar2;
        z6c z6cVar3;
        int i3;
        z6c z6cVar4;
        this.t0 = ck8Var;
        this.e = new yi4((byte) 18, false);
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
        z6c resourceProvider = ck8Var.getResourceProvider();
        jo0 jo0Var = ck8Var.K;
        lj8 lj8Var = new lj8(this, context2, resourceProvider, i);
        this.b = lj8Var;
        lj8Var.setClipToPadding(false);
        lj8Var.setSections(true);
        ((rh3) lj8Var.getItemAnimator()).m = false;
        getContext();
        wh5 wh5Var = new wh5(3);
        this.c = wh5Var;
        wh5Var.O = new vt0(this, (byte) 12);
        lj8Var.i(new mt(this, (byte) 10));
        lj8Var.setLayoutManager(wh5Var);
        oj8 oj8Var = new oj8(this, context, i);
        this.d = oj8Var;
        lj8Var.setAdapter(oj8Var);
        lj8Var.setOnItemClickListener(new in9() {
            @Override
            public final void d(int i4, View view) {
                ak8 ak8Var;
                vj8 vj8Var;
                int i5;
                int i6;
                int i7;
                int i8;
                Long valueOf;
                vj8 vj8Var2 = vj8.this;
                ck8 ck8Var2 = vj8Var2.t0;
                ArrayList arrayList = vj8Var2.p0;
                if (view instanceof uj8) {
                    uj8 uj8Var = (uj8) view;
                    boolean z = vj8Var2.q0;
                    if (vj8Var2.s0 == null) {
                        pn pnVar = uj8Var.c;
                        oia[] oiaVarArr = new oia[1];
                        Point point = cn.q;
                        int min = (int) Math.min(cn.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(cn.M(324.0f), point.x * 0.95f);
                        if (pnVar != null) {
                            pnVar.f();
                            uj8Var.c();
                            Rect rect = cn.Q;
                            rect.set(pnVar.getBounds());
                            if (z) {
                                i6 = (cn.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i6 = (-(uj8Var.getHeight() - rect.centerY())) - cn.M(16.0f);
                            }
                            i5 = cn.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i5 = 0;
                            i6 = 0;
                        }
                        int i9 = i5;
                        Context context3 = vj8Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i9);
                        int i10 = 5;
                        if (z) {
                            i7 = 5;
                        } else {
                            i7 = 7;
                        }
                        z6c resourceProvider2 = ck8Var2.getResourceProvider();
                        if (z) {
                            i8 = 24;
                        } else {
                            i8 = 16;
                        }
                        int i11 = i6;
                        rj8 rj8Var = new rj8(vj8Var2, ck8Var2, context3, valueOf2, i7, resourceProvider2, i8, uj8Var.a(), uj8Var, oiaVarArr);
                        rj8Var.k1 = true;
                        long j = vj8Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        rj8Var.setSelected(valueOf);
                        rj8Var.setSaveState(3);
                        rj8Var.x(pnVar, uj8Var);
                        sj8 sj8Var = new sj8(vj8Var2, rj8Var);
                        vj8Var2.s0 = sj8Var;
                        oiaVarArr[0] = sj8Var;
                        if (uo6.a0) {
                            i10 = 3;
                        }
                        sj8Var.showAsDropDown(uj8Var, 0, i11, i10 | 48);
                        oiaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i12 = vj8Var2.c0;
                boolean z2 = i;
                if (i4 == i12) {
                    vj8Var2.h = -1;
                    vj8Var2.n = 0L;
                    vj8Var2.r = null;
                    vj8Var2.s = null;
                    vj8Var2.M = null;
                    vj8Var2.i();
                    if (!z2) {
                        ck8Var2.h.i();
                    }
                    uj8 uj8Var2 = vj8Var2.H;
                    if (uj8Var2 != null) {
                        uj8Var2.b(true);
                    }
                    vj8Var2.j(true);
                    vj8Var2.f(true);
                    vj8 vj8Var3 = ck8Var2.n;
                    if (vj8Var3 != null && (ak8Var = vj8Var3.a) != null && (vj8Var = ck8Var2.h) != null) {
                        ak8Var.a(vj8Var.h);
                        return;
                    }
                    return;
                }
                int i13 = vj8Var2.f0;
                if (i4 >= i13 && i4 < vj8Var2.g0) {
                    int i14 = i4 - i13;
                    if (vj8Var2.O == null) {
                        if (i14 >= 0 && i14 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i14);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    vj8Var2.n = 0L;
                                    vj8Var2.h = -1;
                                    vj8Var2.M = null;
                                    vj8Var2.r = null;
                                    vj8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                vj8Var2.n = 0L;
                                vj8Var2.h = -1;
                                vj8Var2.M = null;
                                vj8Var2.r = cq7.q0(tL_starGiftUnique);
                                vj8Var2.s = null;
                            }
                            vj8Var2.j(true);
                            vj8Var2.i();
                            vj8Var2.f(true);
                            uj8 uj8Var3 = vj8Var2.H;
                            if (uj8Var3 != null) {
                                uj8Var3.b(true);
                            }
                        }
                    } else if (vj8Var2.N != null && i14 >= 0 && i14 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i14);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                vj8Var2.n = 0L;
                                vj8Var2.h = -1;
                                vj8Var2.r = null;
                                vj8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            vj8Var2.n = 0L;
                            vj8Var2.h = -1;
                            vj8Var2.r = cq7.q0(tL_starGiftUnique2);
                            vj8Var2.s = null;
                        }
                        vj8Var2.M = tL_starGiftUnique2;
                        vj8Var2.j(true);
                        vj8Var2.i();
                        vj8Var2.f(true);
                        uj8 uj8Var4 = vj8Var2.H;
                        if (uj8Var4 != null) {
                            uj8Var4.b(true);
                        }
                    }
                }
            }
        });
        lj8Var.l(new pj8(this, i));
        addView(lj8Var, eff.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new nr2(2131232257, 0), 0, 1, 33);
        if (ck8Var.a) {
            i2 = 2131752368;
        } else {
            i2 = 2131743204;
        }
        String M0 = uo6.M0(i2, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = uo6.M0(2131743203, null);
        f(false);
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        lj8Var.setItemAnimator(rh3Var);
        View view = new View(getContext());
        this.x = view;
        qo0 qo0Var = new qo0(jo0Var.c(view, null, false));
        qo0Var.b(-cn.M(24.0f), true);
        qo0Var.K = 220;
        view.setBackground(qo0Var);
        addView(view, eff.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i3 = ((e) ck8Var).currentAccount;
            z6cVar4 = ((e) ck8Var).resourceProvider;
            this.a = new ak8(i3, 0L, z6cVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            qo0 qo0Var2 = new qo0(jo0Var.c(view2, null, false));
            qo0Var2.b(-cn.M(16.0f), false);
            view2.setBackground(qo0Var2);
            addView(view2, eff.e(-1, 16, 55));
            Context context4 = getContext();
            dx5Var = ((e) ck8Var).parentLayout;
            z6cVar = ((e) ck8Var).resourceProvider;
            qj8 qj8Var = new qj8(context4, dx5Var, 3, 0L, z6cVar);
            this.w = qj8Var;
            qj8Var.setImportantForAccessibility(4);
            qj8Var.y = ck8Var;
            qj8Var.setClipToOutline(true);
            tk tkVar = s3d.a;
            qj8Var.setOutlineProvider(new q3d(0, cn.M(16.0f)));
            addView(qj8Var, eff.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        z6cVar2 = ((e) ck8Var).resourceProvider;
        bk8 bk8Var = new bk8(context5, z6cVar2);
        this.I = bk8Var;
        ho0 c = ck8Var.I.c(bk8Var, null, false);
        z6cVar3 = ((e) ck8Var).resourceProvider;
        mo0 mo0Var = new mo0(z6cVar3);
        mo0Var.e = new a00((byte) 22);
        mo0Var.f(0, 0);
        mo0Var.e(0, 0);
        mo0Var.d(0, 0);
        c.q(mo0Var);
        c.s(cn.M(18.0f));
        c.V.e = true;
        bk8Var.L = c;
        bk8Var.K = c;
        bk8Var.J = new kj8(this, (byte) 0);
        bk8Var.setVisibility(4);
        addView(bk8Var, eff.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, eff.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj8.a():boolean");
    }

    public final boolean b() {
        lj8 lj8Var = this.b;
        if (lj8Var != null) {
            for (int i = 0; i < lj8Var.getChildCount(); i++) {
                if (lj8Var.getChildAt(i) instanceof nt4) {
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
        ck8 ck8Var = this.t0;
        if (!z) {
            TLRPC.User f = ck8Var.getUserConfig().f();
            this.h = lvc.n(f);
            this.n = lvc.o(f);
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
            TLRPC.User f2 = ck8Var.getUserConfig().f();
            this.h = lvc.f(f2);
            this.n = lvc.g(f2);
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
        lj8 lj8Var = this.b;
        if (z) {
            lj8Var.I0();
        }
        d();
        if (z && (i = this.l0) >= 0) {
            this.c.g1(i, this.t0.f);
            lj8Var.post(new kj8(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.M;
        ck8 ck8Var = this.t0;
        yi4 yi4Var = this.e;
        if (tL_starGiftUnique != null) {
            jl resellAmount = tL_starGiftUnique.getResellAmount(kl.a);
            if (tL_starGiftUnique.resale_ton_only) {
                yi4Var.b = eib.B1(eib.d1(uo6.a0(null, null, 2131745707, tL_starGiftUnique.getResellAmount(kl.b).d()), true), true);
                yi4Var.c = eib.b1(uo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                yi4Var.b = eib.b1(uo6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                yi4Var.c = null;
            }
        } else {
            if (!ck8Var.getUserConfig().p() && !ck8Var.a) {
                obj = this.R;
            } else if (this.r != null) {
                obj = this.T;
            } else {
                obj = this.S;
            }
            yi4Var.b = obj;
            yi4Var.c = null;
        }
        if (ck8Var.N0() == this) {
            ck8Var.V = this;
            ck8Var.U.i((CharSequence) yi4Var.b, z, true);
            ck8Var.U.g((SpannableStringBuilder) yi4Var.c, z);
        }
    }

    public final void g() {
        d81 d81Var = this.t0.U;
        if (d81Var != null) {
            d81Var.updateColors();
        }
        qj8 qj8Var = this.w;
        if (qj8Var != null) {
            qj8Var.invalidate();
        }
        j(true);
        cn.e0(this.b, new bi7(this, (byte) 11));
        bk8 bk8Var = this.I;
        if (bk8Var != null) {
            l(bk8Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.t0.f;
        float f = 0.0f;
        View view = this.x;
        bk8 bk8Var = this.I;
        if (bk8Var != null && (i = this.l0) >= 0) {
            wh5 wh5Var = this.c;
            this.J = wh5Var.m(i);
            lj8 lj8Var = this.b;
            int paddingTop = lj8Var.getPaddingTop() + i2;
            int K0 = wh5Var.K0();
            View view2 = this.J;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.L = z;
                this.K = !z;
                bk8Var.setVisibility(0);
                bk8Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + lj8Var.getTop()) - bk8Var.getTop());
            } else if (K0 != -1 && K0 > this.l0) {
                this.L = true;
                this.K = false;
                bk8Var.setVisibility(0);
                bk8Var.setTranslationY((lj8Var.getTop() + paddingTop) - bk8Var.getTop());
            } else {
                this.L = false;
                this.K = false;
                bk8Var.setVisibility(0);
                bk8Var.setTranslationY((cn.M(1.0f) + getHeight()) - bk8Var.getTop());
            }
            boolean z2 = this.K;
            if (bk8Var.M != z2) {
                bk8Var.M = z2;
                bk8Var.invalidate();
            }
            if (this.L) {
                f = cn.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            lj8Var.invalidate();
            invalidate();
            return;
        }
        this.K = false;
        this.L = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (bk8Var != null) {
            bk8Var.setVisibility(4);
            boolean z3 = this.K;
            if (bk8Var.M != z3) {
                bk8Var.M = z3;
                bk8Var.invalidate();
            }
        }
    }

    public final void i() {
        qh7 messageObject;
        qj8 qj8Var = this.w;
        if (qj8Var != null) {
            dg2[] cells = qj8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                dg2 dg2Var = cells[i];
                if (dg2Var != null && (messageObject = dg2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    yj8 yj8Var = this.f;
                    if (yj8Var != null) {
                        messageObject.e1 = yj8Var.getColorId();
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
        ck8 ck8Var;
        ej8 ej8Var;
        int i;
        yj8 yj8Var = this.f;
        if (yj8Var != null) {
            yj8Var.a(this.h, z);
        }
        ak8 ak8Var = this.a;
        if (ak8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                ak8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                ak8Var.c(sp7.a(this.r), z);
                ak8Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (im3.z()) {
                    ak8Var.e(0L, false, z);
                } else {
                    TLRPC.User b2 = cq7.w1(yuc.w0).b2(0L);
                    if (b2 != null) {
                        j = im3.f(b2.emoji_status);
                    }
                    ak8Var.e(j, im3.z(), z);
                }
                ak8Var.b(this.h, z);
                ak8Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.q0;
        if (!z4 && (ej8Var = (ck8Var = this.t0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 == null) {
                i = ((e) ck8Var).currentAccount;
                ej8Var.b(i, this.h, z);
            } else {
                ej8Var.c(sp7.a(tL_emojiStatusCollectible2), z);
            }
        }
        if (!z4) {
            int i2 = this.c0;
            k();
            int i3 = this.c0;
            oj8 oj8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    oj8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                oj8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            lj8 lj8Var = this.b;
            if (i4 < lj8Var.getChildCount()) {
                View childAt = lj8Var.getChildAt(i4);
                if (childAt instanceof ij8) {
                    ij8 ij8Var = (ij8) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == ij8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == ij8Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ij8Var.b(z3, true);
                } else if (childAt instanceof u85) {
                    u85 u85Var = (u85) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == u85Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == u85Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    u85Var.f(z2, true);
                }
                i4++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        qfb qfbVar;
        int i2;
        ck8 ck8Var = this.t0;
        qfb qfbVar2 = ck8Var.b;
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
        int i3 = 3;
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
            qfbVar = ck8Var.c;
        } else {
            qfbVar = qfbVar2;
        }
        if ((!z || z) && qfbVar != null) {
            ArrayList arrayList2 = qfbVar.l;
            this.o0 = i + 1;
            this.l0 = i;
            if (this.O == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) arrayList2.get(i4)).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                int i5 = this.o0;
                this.f0 = i5;
                this.o0 = arrayList.size() + i5;
                int size = arrayList.size() + this.j0;
                this.j0 = size;
                int i6 = this.o0;
                this.g0 = i6;
                if (!qfbVar2.i && qfbVar2.j) {
                    if (arrayList.isEmpty()) {
                        int i7 = this.o0;
                        this.n0 = i7;
                        this.o0 = i7 + 2;
                        this.m0 = i7 + 1;
                    }
                } else {
                    this.h0 = i6;
                    int i8 = 3 - (size % 3);
                    if (size <= 0) {
                        i3 = 9;
                    } else if (i8 > 0) {
                        i3 = i8;
                    }
                    int i9 = i6 + i3;
                    this.o0 = i9;
                    this.j0 = size + i3;
                    this.i0 = i9;
                }
                if (b()) {
                    qfbVar.a();
                }
            } else if (this.N != null) {
                i2 = ((e) ck8Var).currentAccount;
                long e = yuc.h(i2).e();
                for (int i10 = 0; i10 < this.N.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.N.e.get(i10);
                    if (im3.n(tL_starGiftUnique.owner_id) != e && im3.n(tL_starGiftUnique.host_id) != e) {
                        arrayList.add(tL_starGiftUnique);
                    }
                }
                int i11 = this.o0;
                this.f0 = i11;
                this.o0 = arrayList.size() + i11;
                int size2 = arrayList.size() + this.j0;
                this.j0 = size2;
                int i12 = this.o0;
                this.g0 = i12;
                ot9 ot9Var = this.N;
                if (ot9Var.z || !ot9Var.A) {
                    this.h0 = i12;
                    int i13 = 3 - (size2 % 3);
                    if (size2 <= 0) {
                        i3 = 9;
                    } else if (i13 > 0) {
                        i3 = i13;
                    }
                    int i14 = i12 + i3;
                    this.o0 = i14;
                    this.j0 = size2 + i3;
                    this.i0 = i14;
                }
                if (b()) {
                    this.N.q(false);
                }
            }
            int i15 = this.o0;
            i = i15 + 1;
            this.o0 = i;
            this.k0 = i15;
        }
        this.o0 = i + 1;
        this.b0 = i;
        bk8 bk8Var = this.I;
        if (bk8Var != null) {
            bk8Var.post(new kj8(this, (byte) 1));
        }
    }

    public final void l(bk8 bk8Var) {
        int i;
        int i2 = d7c.X5;
        ck8 ck8Var = this.t0;
        int themedColor = ck8Var.getThemedColor(i2);
        ck8Var.getThemedColor(d7c.U6);
        int themedColor2 = ck8Var.getThemedColor(d7c.t6);
        int themedColor3 = ck8Var.getThemedColor(d7c.A6);
        bk8Var.w.setColor(themedColor);
        bk8Var.y = d7c.q1(0.06f, themedColor3);
        bk8Var.H = themedColor2;
        bk8Var.I = themedColor3;
        ew ewVar = bk8Var.a;
        for (int i3 = 0; i3 < ewVar.getChildCount(); i3++) {
            View childAt = ewVar.getChildAt(i3);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (U == bk8Var.d) {
                    i = bk8Var.I;
                } else {
                    i = bk8Var.H;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        ewVar.invalidate();
        bk8Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        lj8 lj8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            qj8 qj8Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + qj8Var.getMeasuredHeight() + cn.m;
            ((ViewGroup.MarginLayoutParams) qj8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cn.m;
            ((ViewGroup.MarginLayoutParams) lj8Var.getLayoutParams()).topMargin = this.r0 - cn.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - cn.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - cn.M(16.0f);
            lj8Var.setPadding(lj8Var.getPaddingLeft(), cn.M(16.0f), lj8Var.getPaddingRight(), lj8Var.getPaddingBottom());
        } else {
            this.r0 = cn.M(230.0f) + cn.m;
            ((ViewGroup.MarginLayoutParams) lj8Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - cn.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
