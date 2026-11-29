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
public final class i68 extends FrameLayout {
    public static final int r0 = 0;
    public h68 E;
    public final o68 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public yf9 K;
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
    public final n68 a;
    public int a0;
    public final y58 b;
    public int b0;
    public final m75 c;
    public int c0;
    public final b68 d;
    public int d0;
    public final pk4 e;
    public int e0;
    public l68 f;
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
    public f68 p0;
    public final p68 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final d68 w;
    public final View x;
    public final View y;

    public i68(p68 p68Var, Context context, final int i) {
        super(context);
        int i2;
        this.q0 = p68Var;
        this.e = new pk4((byte) 15, false);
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
        wqb resourceProvider = p68Var.getResourceProvider();
        lm0 lm0Var = p68Var.H;
        y58 y58Var = new y58(this, context2, resourceProvider, i);
        this.b = y58Var;
        y58Var.setClipToPadding(false);
        y58Var.setSections(true);
        ((hd3) y58Var.getItemAnimator()).m = false;
        getContext();
        m75 m75Var = new m75(3);
        this.c = m75Var;
        m75Var.O = new as1(this, (byte) 11);
        y58Var.i(new ks(this, (byte) 8));
        y58Var.setLayoutManager(m75Var);
        b68 b68Var = new b68(this, context, i);
        this.d = b68Var;
        y58Var.setAdapter(b68Var);
        y58Var.setOnItemClickListener(new i99() {
            @Override
            public final void d(int i3, View view) {
                n68 n68Var;
                i68 i68Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                i68 i68Var2 = i68.this;
                p68 p68Var2 = i68Var2.q0;
                ArrayList arrayList = i68Var2.m0;
                if (view instanceof h68) {
                    h68 h68Var = (h68) view;
                    boolean z = i68Var2.n0;
                    if (i68Var2.p0 == null) {
                        um umVar = h68Var.c;
                        w3a[] w3aVarArr = new w3a[1];
                        Point point = hm.q;
                        int min = (int) Math.min(hm.L(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(hm.L(324.0f), point.x * 0.95f);
                        if (umVar != null) {
                            umVar.f();
                            h68Var.c();
                            Rect rect = hm.Q;
                            rect.set(umVar.getBounds());
                            if (z) {
                                i5 = (hm.L(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(h68Var.getHeight() - rect.centerY())) - hm.L(16.0f);
                            }
                            i4 = hm.L(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = i68Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        wqb resourceProvider2 = p68Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        e68 e68Var = new e68(i68Var2, p68Var2, context3, valueOf2, i6, resourceProvider2, i7, h68Var.a(), h68Var, w3aVarArr);
                        e68Var.h1 = true;
                        long j = i68Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        e68Var.setSelected(valueOf);
                        e68Var.setSaveState(3);
                        e68Var.y(umVar, h68Var);
                        f68 f68Var = new f68(i68Var2, e68Var);
                        i68Var2.p0 = f68Var;
                        w3aVarArr[0] = f68Var;
                        if (nd6.a0) {
                            i9 = 3;
                        }
                        f68Var.showAsDropDown(h68Var, 0, i10, i9 | 48);
                        w3aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = i68Var2.W;
                boolean z2 = i;
                if (i3 == i11) {
                    i68Var2.h = -1;
                    i68Var2.n = 0L;
                    i68Var2.r = null;
                    i68Var2.s = null;
                    i68Var2.J = null;
                    i68Var2.i();
                    if (!z2) {
                        p68Var2.h.i();
                    }
                    h68 h68Var2 = i68Var2.E;
                    if (h68Var2 != null) {
                        h68Var2.b(true);
                    }
                    i68Var2.j(true);
                    i68Var2.f(true);
                    i68 i68Var3 = p68Var2.n;
                    if (i68Var3 != null && (n68Var = i68Var3.a) != null && (i68Var = p68Var2.h) != null) {
                        n68Var.a(i68Var.h);
                        return;
                    }
                    return;
                }
                int i12 = i68Var2.c0;
                if (i3 >= i12 && i3 < i68Var2.d0) {
                    int i13 = i3 - i12;
                    if (i68Var2.L == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    i68Var2.n = 0L;
                                    i68Var2.h = -1;
                                    i68Var2.J = null;
                                    i68Var2.r = null;
                                    i68Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                i68Var2.n = 0L;
                                i68Var2.h = -1;
                                i68Var2.J = null;
                                i68Var2.r = ye7.p0(tL_starGiftUnique);
                                i68Var2.s = null;
                            }
                            i68Var2.j(true);
                            i68Var2.i();
                            i68Var2.f(true);
                            h68 h68Var3 = i68Var2.E;
                            if (h68Var3 != null) {
                                h68Var3.b(true);
                            }
                        }
                    } else if (i68Var2.K != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                i68Var2.n = 0L;
                                i68Var2.h = -1;
                                i68Var2.r = null;
                                i68Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            i68Var2.n = 0L;
                            i68Var2.h = -1;
                            i68Var2.r = ye7.p0(tL_starGiftUnique2);
                            i68Var2.s = null;
                        }
                        i68Var2.J = tL_starGiftUnique2;
                        i68Var2.j(true);
                        i68Var2.i();
                        i68Var2.f(true);
                        h68 h68Var4 = i68Var2.E;
                        if (h68Var4 != null) {
                            h68Var4.b(true);
                        }
                    }
                }
            }
        });
        y58Var.j(new c68(this, i));
        addView(y58Var, dve.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new do2(2131232248, 0), 0, 1, 33);
        if (p68Var.a) {
            i2 = 2131752377;
        } else {
            i2 = 2131743378;
        }
        String M0 = nd6.M0(i2, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = nd6.M0(2131743377, null);
        f(false);
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        y58Var.setItemAnimator(hd3Var);
        View view = new View(getContext());
        this.x = view;
        rm0 rm0Var = new rm0(lm0Var.c(view, null, false));
        rm0Var.b(-hm.L(24.0f), true);
        rm0Var.H = 220;
        view.setBackground(rm0Var);
        addView(view, dve.e(-1, 72, 55));
        if (i == 0) {
            this.a = new n68(p68.y0(p68Var), 0L, p68.b0(p68Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            rm0 rm0Var2 = new rm0(lm0Var.c(view2, null, false));
            rm0Var2.b(-hm.L(16.0f), false);
            view2.setBackground(rm0Var2);
            addView(view2, dve.e(-1, 16, 55));
            d68 d68Var = new d68(getContext(), p68.c0(p68Var), 3, 0L, p68.d0(p68Var));
            this.w = d68Var;
            d68Var.setImportantForAccessibility(4);
            d68Var.x = p68Var;
            d68Var.setClipToOutline(true);
            yj yjVar = blc.a;
            d68Var.setOutlineProvider(new zkc(0, hm.L(16.0f)));
            addView(d68Var, dve.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        o68 o68Var = new o68(getContext(), p68.e0(p68Var));
        this.F = o68Var;
        jm0 c = p68Var.F.c(o68Var, null, false);
        om0 om0Var = new om0(p68.f0(p68Var));
        om0Var.e = new w00((byte) 19);
        om0Var.f(0, 0);
        om0Var.e(0, 0);
        om0Var.d(0, 0);
        c.q(om0Var);
        c.s(hm.L(18.0f));
        c.S.e = true;
        o68Var.I = c;
        o68Var.H = c;
        o68Var.G = new x58(this, (byte) 0);
        o68Var.setVisibility(4);
        addView(o68Var, dve.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, dve.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i68.a():boolean");
    }

    public final boolean b() {
        y58 y58Var = this.b;
        if (y58Var != null) {
            for (int i = 0; i < y58Var.getChildCount(); i++) {
                if (y58Var.getChildAt(i) instanceof xl4) {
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
        p68 p68Var = this.q0;
        if (!z) {
            TLRPC.User f = p68Var.getUserConfig().f();
            this.h = nec.n(f);
            this.n = nec.o(f);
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
            TLRPC.User f2 = p68Var.getUserConfig().f();
            this.h = nec.f(f2);
            this.n = nec.g(f2);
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
        y58 y58Var = this.b;
        if (z) {
            y58Var.E0();
        }
        d();
        if (z && (i = this.i0) >= 0) {
            this.c.g1(i, this.q0.f);
            y58Var.post(new x58(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        p68 p68Var = this.q0;
        pk4 pk4Var = this.e;
        if (tL_starGiftUnique != null) {
            ok resellAmount = tL_starGiftUnique.getResellAmount(pk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                pk4Var.b = h2b.t1(h2b.V0(nd6.a0(null, null, 2131745841, tL_starGiftUnique.getResellAmount(pk.b).d()), true), true);
                pk4Var.c = h2b.T0(nd6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                pk4Var.b = h2b.T0(nd6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                pk4Var.c = null;
            }
        } else {
            if (!p68Var.getUserConfig().p() && !p68Var.a) {
                obj = this.O;
            } else if (this.r != null) {
                obj = this.Q;
            } else {
                obj = this.P;
            }
            pk4Var.b = obj;
            pk4Var.c = null;
        }
        if (p68Var.F0() == this) {
            p68Var.S = this;
            p68Var.R.i((CharSequence) pk4Var.b, z, true);
            p68Var.R.g((SpannableStringBuilder) pk4Var.c, z);
        }
    }

    public final void g() {
        c61 c61Var = this.q0.R;
        if (c61Var != null) {
            c61Var.updateColors();
        }
        d68 d68Var = this.w;
        if (d68Var != null) {
            d68Var.invalidate();
        }
        j(true);
        hm.d0(this.b, new nk7(this, (byte) 10));
        o68 o68Var = this.F;
        if (o68Var != null) {
            l(o68Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.q0.f;
        float f = 0.0f;
        View view = this.x;
        o68 o68Var = this.F;
        if (o68Var != null && (i = this.i0) >= 0) {
            m75 m75Var = this.c;
            this.G = m75Var.m(i);
            y58 y58Var = this.b;
            int paddingTop = y58Var.getPaddingTop() + i2;
            int K0 = m75Var.K0();
            View view2 = this.G;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = z;
                this.H = !z;
                o68Var.setVisibility(0);
                o68Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + y58Var.getTop()) - o68Var.getTop());
            } else if (K0 != -1 && K0 > this.i0) {
                this.I = true;
                this.H = false;
                o68Var.setVisibility(0);
                o68Var.setTranslationY((y58Var.getTop() + paddingTop) - o68Var.getTop());
            } else {
                this.I = false;
                this.H = false;
                o68Var.setVisibility(0);
                o68Var.setTranslationY((hm.L(1.0f) + getHeight()) - o68Var.getTop());
            }
            boolean z2 = this.H;
            if (o68Var.J != z2) {
                o68Var.J = z2;
                o68Var.invalidate();
            }
            if (this.I) {
                f = hm.L(36.0f) + i2;
            }
            view.setTranslationY(f);
            y58Var.invalidate();
            invalidate();
            return;
        }
        this.H = false;
        this.I = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (o68Var != null) {
            o68Var.setVisibility(4);
            boolean z3 = this.H;
            if (o68Var.J != z3) {
                o68Var.J = z3;
                o68Var.invalidate();
            }
        }
    }

    public final void i() {
        s67 messageObject;
        d68 d68Var = this.w;
        if (d68Var != null) {
            bd2[] cells = d68Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                bd2 bd2Var = cells[i];
                if (bd2Var != null && (messageObject = bd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    l68 l68Var = this.f;
                    if (l68Var != null) {
                        messageObject.e1 = l68Var.getColorId();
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
        p68 p68Var;
        r58 r58Var;
        l68 l68Var = this.f;
        if (l68Var != null) {
            l68Var.a(this.h, z);
        }
        n68 n68Var = this.a;
        if (n68Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                n68Var.e(tL_emojiStatusCollectible.document_id, true, z);
                n68Var.c(oe7.a(this.r), z);
                n68Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (fh3.z()) {
                    n68Var.e(0L, false, z);
                } else {
                    TLRPC.User Y1 = ye7.t1(aec.t0).Y1(0L);
                    if (Y1 != null) {
                        j = fh3.f(Y1.emoji_status);
                    }
                    n68Var.e(j, fh3.z(), z);
                }
                n68Var.b(this.h, z);
                n68Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.n0;
        if (!z4 && (r58Var = (p68Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                r58Var.c(oe7.a(tL_emojiStatusCollectible2), z);
            } else {
                r58Var.b(p68.r0(p68Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.W;
            k();
            int i2 = this.W;
            b68 b68Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    b68Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                b68Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            y58 y58Var = this.b;
            if (i3 < y58Var.getChildCount()) {
                View childAt = y58Var.getChildAt(i3);
                if (childAt instanceof v58) {
                    v58 v58Var = (v58) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == v58Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == v58Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    v58Var.b(z3, true);
                } else if (childAt instanceof lz4) {
                    lz4 lz4Var = (lz4) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == lz4Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == lz4Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    lz4Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        vza vzaVar;
        p68 p68Var = this.q0;
        vza vzaVar2 = p68Var.b;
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
            vzaVar = p68Var.c;
        } else {
            vzaVar = vzaVar2;
        }
        if ((!z || z) && vzaVar != null) {
            ArrayList arrayList2 = vzaVar.l;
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
                if (!vzaVar2.i && vzaVar2.j) {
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
                    vzaVar.a();
                }
            } else if (this.K != null) {
                long e = aec.h(p68.q0(p68Var)).e();
                for (int i9 = 0; i9 < this.K.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i9);
                    if (fh3.n(tL_starGiftUnique.owner_id) != e && fh3.n(tL_starGiftUnique.host_id) != e) {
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
                yf9 yf9Var = this.K;
                if (yf9Var.z || !yf9Var.A) {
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
                    this.K.o(false);
                }
            }
            int i14 = this.l0;
            i = i14 + 1;
            this.l0 = i;
            this.h0 = i14;
        }
        this.l0 = i + 1;
        this.V = i;
        o68 o68Var = this.F;
        if (o68Var != null) {
            o68Var.post(new x58(this, (byte) 1));
        }
    }

    public final void l(o68 o68Var) {
        int i;
        int i2 = brb.d6;
        p68 p68Var = this.q0;
        int themedColor = p68Var.getThemedColor(i2);
        p68Var.getThemedColor(brb.a7);
        int themedColor2 = p68Var.getThemedColor(brb.z6);
        int themedColor3 = p68Var.getThemedColor(brb.G6);
        o68Var.w.setColor(themedColor);
        o68Var.y = brb.p1(0.06f, themedColor3);
        o68Var.E = themedColor2;
        o68Var.F = themedColor3;
        fv fvVar = o68Var.a;
        for (int i3 = 0; i3 < fvVar.getChildCount(); i3++) {
            View childAt = fvVar.getChildAt(i3);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (S == o68Var.d) {
                    i = o68Var.F;
                } else {
                    i = o68Var.E;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        fvVar.invalidate();
        o68Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        y58 y58Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            d68 d68Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + d68Var.getMeasuredHeight() + hm.m;
            ((ViewGroup.MarginLayoutParams) d68Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + hm.m;
            ((ViewGroup.MarginLayoutParams) y58Var.getLayoutParams()).topMargin = this.o0 - hm.L(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - hm.L(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - hm.L(16.0f);
            y58Var.setPadding(y58Var.getPaddingLeft(), hm.L(16.0f), y58Var.getPaddingRight(), y58Var.getPaddingBottom());
        } else {
            this.o0 = hm.L(230.0f) + hm.m;
            ((ViewGroup.MarginLayoutParams) y58Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - hm.L(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
