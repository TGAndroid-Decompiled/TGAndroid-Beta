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
public final class a98 extends FrameLayout {
    public static final int r0 = 0;
    public z88 E;
    public final g98 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public pi9 K;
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
    public final f98 a;
    public int a0;
    public final q88 b;
    public int b0;
    public final n95 c;
    public int c0;
    public final t88 d;
    public int d0;
    public final em4 e;
    public int e0;
    public d98 f;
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
    public x88 p0;
    public final h98 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final v88 w;
    public final View x;
    public final View y;

    public a98(h98 h98Var, Context context, final int i) {
        super(context);
        int i2;
        this.q0 = h98Var;
        this.e = new em4((byte) 15, false);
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
        stb resourceProvider = h98Var.getResourceProvider();
        jm0 jm0Var = h98Var.H;
        q88 q88Var = new q88(this, context2, resourceProvider, i);
        this.b = q88Var;
        q88Var.setClipToPadding(false);
        q88Var.setSections(true);
        ((zd3) q88Var.getItemAnimator()).m = false;
        getContext();
        n95 n95Var = new n95(3);
        this.c = n95Var;
        n95Var.O = new bs1(this, (byte) 11);
        q88Var.i(new xr(this, (byte) 8));
        q88Var.setLayoutManager(n95Var);
        t88 t88Var = new t88(this, context, i);
        this.d = t88Var;
        q88Var.setAdapter(t88Var);
        q88Var.setOnItemClickListener(new ac9() {
            @Override
            public final void c(int i3, View view) {
                f98 f98Var;
                a98 a98Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                a98 a98Var2 = a98.this;
                h98 h98Var2 = a98Var2.q0;
                ArrayList arrayList = a98Var2.m0;
                if (view instanceof z88) {
                    z88 z88Var = (z88) view;
                    boolean z = a98Var2.n0;
                    if (a98Var2.p0 == null) {
                        cm cmVar = z88Var.c;
                        o6a[] o6aVarArr = new o6a[1];
                        Point point = pl.q;
                        int min = (int) Math.min(pl.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(pl.M(324.0f), point.x * 0.95f);
                        if (cmVar != null) {
                            cmVar.f();
                            z88Var.c();
                            Rect rect = pl.Q;
                            rect.set(cmVar.getBounds());
                            if (z) {
                                i5 = (pl.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(z88Var.getHeight() - rect.centerY())) - pl.M(16.0f);
                            }
                            i4 = pl.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = a98Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        stb resourceProvider2 = h98Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        w88 w88Var = new w88(a98Var2, h98Var2, context3, valueOf2, i6, resourceProvider2, i7, z88Var.a(), z88Var, o6aVarArr);
                        w88Var.h1 = true;
                        long j = a98Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        w88Var.setSelected(valueOf);
                        w88Var.setSaveState(3);
                        w88Var.y(cmVar, z88Var);
                        x88 x88Var = new x88(a98Var2, w88Var);
                        a98Var2.p0 = x88Var;
                        o6aVarArr[0] = x88Var;
                        if (qf6.a0) {
                            i9 = 3;
                        }
                        x88Var.showAsDropDown(z88Var, 0, i10, i9 | 48);
                        o6aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = a98Var2.W;
                boolean z2 = i;
                if (i3 == i11) {
                    a98Var2.h = -1;
                    a98Var2.n = 0L;
                    a98Var2.r = null;
                    a98Var2.s = null;
                    a98Var2.J = null;
                    a98Var2.i();
                    if (!z2) {
                        h98Var2.h.i();
                    }
                    z88 z88Var2 = a98Var2.E;
                    if (z88Var2 != null) {
                        z88Var2.b(true);
                    }
                    a98Var2.j(true);
                    a98Var2.f(true);
                    a98 a98Var3 = h98Var2.n;
                    if (a98Var3 != null && (f98Var = a98Var3.a) != null && (a98Var = h98Var2.h) != null) {
                        f98Var.a(a98Var.h);
                        return;
                    }
                    return;
                }
                int i12 = a98Var2.c0;
                if (i3 >= i12 && i3 < a98Var2.d0) {
                    int i13 = i3 - i12;
                    if (a98Var2.L == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    a98Var2.n = 0L;
                                    a98Var2.h = -1;
                                    a98Var2.J = null;
                                    a98Var2.r = null;
                                    a98Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                a98Var2.n = 0L;
                                a98Var2.h = -1;
                                a98Var2.J = null;
                                a98Var2.r = ah7.p0(tL_starGiftUnique);
                                a98Var2.s = null;
                            }
                            a98Var2.j(true);
                            a98Var2.i();
                            a98Var2.f(true);
                            z88 z88Var3 = a98Var2.E;
                            if (z88Var3 != null) {
                                z88Var3.b(true);
                            }
                        }
                    } else if (a98Var2.K != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                a98Var2.n = 0L;
                                a98Var2.h = -1;
                                a98Var2.r = null;
                                a98Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            a98Var2.n = 0L;
                            a98Var2.h = -1;
                            a98Var2.r = ah7.p0(tL_starGiftUnique2);
                            a98Var2.s = null;
                        }
                        a98Var2.J = tL_starGiftUnique2;
                        a98Var2.j(true);
                        a98Var2.i();
                        a98Var2.f(true);
                        z88 z88Var4 = a98Var2.E;
                        if (z88Var4 != null) {
                            z88Var4.b(true);
                        }
                    }
                }
            }
        });
        q88Var.j(new u88(this, i));
        addView(q88Var, sye.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new no2(2131232250, 0), 0, 1, 33);
        if (h98Var.a) {
            i2 = 2131752401;
        } else {
            i2 = 2131743394;
        }
        String M0 = qf6.M0(i2, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = qf6.M0(2131743393, null);
        f(false);
        zd3 zd3Var = new zd3();
        zd3Var.n(350L);
        zd3Var.o(k63.h);
        zd3Var.C = false;
        zd3Var.m = false;
        q88Var.setItemAnimator(zd3Var);
        View view = new View(getContext());
        this.x = view;
        pm0 pm0Var = new pm0(jm0Var.c(view, null, false));
        pm0Var.b(-pl.M(24.0f), true);
        pm0Var.H = 220;
        view.setBackground(pm0Var);
        addView(view, sye.e(-1, 72, 55));
        if (i == 0) {
            this.a = new f98(h98.y0(h98Var), 0L, h98.b0(h98Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            pm0 pm0Var2 = new pm0(jm0Var.c(view2, null, false));
            pm0Var2.b(-pl.M(16.0f), false);
            view2.setBackground(pm0Var2);
            addView(view2, sye.e(-1, 16, 55));
            v88 v88Var = new v88(getContext(), h98.c0(h98Var), 3, 0L, h98.d0(h98Var));
            this.w = v88Var;
            v88Var.setImportantForAccessibility(4);
            v88Var.x = h98Var;
            v88Var.setClipToOutline(true);
            gj gjVar = aoc.a;
            v88Var.setOutlineProvider(new ync(0, pl.M(16.0f)));
            addView(v88Var, sye.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        g98 g98Var = new g98(getContext(), h98.e0(h98Var));
        this.F = g98Var;
        hm0 c = h98Var.F.c(g98Var, null, false);
        mm0 mm0Var = new mm0(h98.f0(h98Var));
        mm0Var.e = new w00((byte) 19);
        mm0Var.f(0, 0);
        mm0Var.e(0, 0);
        mm0Var.d(0, 0);
        c.q(mm0Var);
        c.s(pl.M(18.0f));
        c.S.e = true;
        g98Var.I = c;
        g98Var.H = c;
        g98Var.G = new p88(this, (byte) 0);
        g98Var.setVisibility(4);
        addView(g98Var, sye.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, sye.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a98.a():boolean");
    }

    public final boolean b() {
        q88 q88Var = this.b;
        if (q88Var != null) {
            for (int i = 0; i < q88Var.getChildCount(); i++) {
                if (q88Var.getChildAt(i) instanceof mn4) {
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
        h98 h98Var = this.q0;
        if (!z) {
            TLRPC.User f = h98Var.getUserConfig().f();
            this.h = mhc.n(f);
            this.n = mhc.o(f);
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
            TLRPC.User f2 = h98Var.getUserConfig().f();
            this.h = mhc.f(f2);
            this.n = mhc.g(f2);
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
        q88 q88Var = this.b;
        if (z) {
            q88Var.G0();
        }
        d();
        if (z && (i = this.i0) >= 0) {
            this.c.g1(i, this.q0.f);
            q88Var.post(new p88(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        h98 h98Var = this.q0;
        em4 em4Var = this.e;
        if (tL_starGiftUnique != null) {
            wj resellAmount = tL_starGiftUnique.getResellAmount(xj.a);
            if (tL_starGiftUnique.resale_ton_only) {
                em4Var.b = f5b.t1(f5b.V0(qf6.a0(null, null, 2131745858, tL_starGiftUnique.getResellAmount(xj.b).d()), true), true);
                em4Var.c = f5b.T0(qf6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                em4Var.b = f5b.T0(qf6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                em4Var.c = null;
            }
        } else {
            if (!h98Var.getUserConfig().p() && !h98Var.a) {
                obj = this.O;
            } else if (this.r != null) {
                obj = this.Q;
            } else {
                obj = this.P;
            }
            em4Var.b = obj;
            em4Var.c = null;
        }
        if (h98Var.F0() == this) {
            h98Var.S = this;
            h98Var.R.i((CharSequence) em4Var.b, z, true);
            h98Var.R.g((SpannableStringBuilder) em4Var.c, z);
        }
    }

    public final void g() {
        b61 b61Var = this.q0.R;
        if (b61Var != null) {
            b61Var.updateColors();
        }
        v88 v88Var = this.w;
        if (v88Var != null) {
            v88Var.invalidate();
        }
        j(true);
        pl.e0(this.b, new lm7(this, (byte) 10));
        g98 g98Var = this.F;
        if (g98Var != null) {
            l(g98Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.q0.f;
        float f = 0.0f;
        View view = this.x;
        g98 g98Var = this.F;
        if (g98Var != null && (i = this.i0) >= 0) {
            n95 n95Var = this.c;
            this.G = n95Var.m(i);
            q88 q88Var = this.b;
            int paddingTop = q88Var.getPaddingTop() + i2;
            int K0 = n95Var.K0();
            View view2 = this.G;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = z;
                this.H = !z;
                g98Var.setVisibility(0);
                g98Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + q88Var.getTop()) - g98Var.getTop());
            } else if (K0 != -1 && K0 > this.i0) {
                this.I = true;
                this.H = false;
                g98Var.setVisibility(0);
                g98Var.setTranslationY((q88Var.getTop() + paddingTop) - g98Var.getTop());
            } else {
                this.I = false;
                this.H = false;
                g98Var.setVisibility(0);
                g98Var.setTranslationY((pl.M(1.0f) + getHeight()) - g98Var.getTop());
            }
            boolean z2 = this.H;
            if (g98Var.J != z2) {
                g98Var.J = z2;
                g98Var.invalidate();
            }
            if (this.I) {
                f = pl.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            q88Var.invalidate();
            invalidate();
            return;
        }
        this.H = false;
        this.I = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (g98Var != null) {
            g98Var.setVisibility(4);
            boolean z3 = this.H;
            if (g98Var.J != z3) {
                g98Var.J = z3;
                g98Var.invalidate();
            }
        }
    }

    public final void i() {
        u87 messageObject;
        v88 v88Var = this.w;
        if (v88Var != null) {
            md2[] cells = v88Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                md2 md2Var = cells[i];
                if (md2Var != null && (messageObject = md2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    d98 d98Var = this.f;
                    if (d98Var != null) {
                        messageObject.e1 = d98Var.getColorId();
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
        h98 h98Var;
        j88 j88Var;
        d98 d98Var = this.f;
        if (d98Var != null) {
            d98Var.a(this.h, z);
        }
        f98 f98Var = this.a;
        if (f98Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                f98Var.e(tL_emojiStatusCollectible.document_id, true, z);
                f98Var.c(qg7.a(this.r), z);
                f98Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (vh3.z()) {
                    f98Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = ah7.s1(ygc.t0).X1(0L);
                    if (X1 != null) {
                        j = vh3.f(X1.emoji_status);
                    }
                    f98Var.e(j, vh3.z(), z);
                }
                f98Var.b(this.h, z);
                f98Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.n0;
        if (!z4 && (j88Var = (h98Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                j88Var.c(qg7.a(tL_emojiStatusCollectible2), z);
            } else {
                j88Var.b(h98.r0(h98Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.W;
            k();
            int i2 = this.W;
            t88 t88Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    t88Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                t88Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            q88 q88Var = this.b;
            if (i3 < q88Var.getChildCount()) {
                View childAt = q88Var.getChildAt(i3);
                if (childAt instanceof n88) {
                    n88 n88Var = (n88) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == n88Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == n88Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    n88Var.b(z3, true);
                } else if (childAt instanceof c15) {
                    c15 c15Var = (c15) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == c15Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == c15Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c15Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        t2b t2bVar;
        h98 h98Var = this.q0;
        t2b t2bVar2 = h98Var.b;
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
            t2bVar = h98Var.c;
        } else {
            t2bVar = t2bVar2;
        }
        if ((!z || z) && t2bVar != null) {
            ArrayList arrayList2 = t2bVar.l;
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
                if (!t2bVar2.i && t2bVar2.j) {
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
                    t2bVar.a();
                }
            } else if (this.K != null) {
                long e = ygc.h(h98.q0(h98Var)).e();
                for (int i9 = 0; i9 < this.K.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i9);
                    if (vh3.n(tL_starGiftUnique.owner_id) != e && vh3.n(tL_starGiftUnique.host_id) != e) {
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
                pi9 pi9Var = this.K;
                if (pi9Var.z || !pi9Var.A) {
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
        g98 g98Var = this.F;
        if (g98Var != null) {
            g98Var.post(new p88(this, (byte) 1));
        }
    }

    public final void l(g98 g98Var) {
        int i;
        int i2 = wtb.d6;
        h98 h98Var = this.q0;
        int themedColor = h98Var.getThemedColor(i2);
        h98Var.getThemedColor(wtb.a7);
        int themedColor2 = h98Var.getThemedColor(wtb.z6);
        int themedColor3 = h98Var.getThemedColor(wtb.G6);
        g98Var.w.setColor(themedColor);
        g98Var.y = wtb.p1(0.06f, themedColor3);
        g98Var.E = themedColor2;
        g98Var.F = themedColor3;
        su suVar = g98Var.a;
        for (int i3 = 0; i3 < suVar.getChildCount(); i3++) {
            View childAt = suVar.getChildAt(i3);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (S == g98Var.d) {
                    i = g98Var.F;
                } else {
                    i = g98Var.E;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        suVar.invalidate();
        g98Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        q88 q88Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            v88 v88Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + v88Var.getMeasuredHeight() + pl.m;
            ((ViewGroup.MarginLayoutParams) v88Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pl.m;
            ((ViewGroup.MarginLayoutParams) q88Var.getLayoutParams()).topMargin = this.o0 - pl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - pl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - pl.M(16.0f);
            q88Var.setPadding(q88Var.getPaddingLeft(), pl.M(16.0f), q88Var.getPaddingRight(), q88Var.getPaddingBottom());
        } else {
            this.o0 = pl.M(230.0f) + pl.m;
            ((ViewGroup.MarginLayoutParams) q88Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - pl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
