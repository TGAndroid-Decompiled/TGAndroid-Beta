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
public final class ia8 extends FrameLayout {
    public static final int r0 = 0;
    public ha8 E;
    public final oa8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public vj9 K;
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
    public final na8 a;
    public int a0;
    public final y98 b;
    public int b0;
    public final v95 c;
    public int c0;
    public final ba8 d;
    public int d0;
    public final nm4 e;
    public int e0;
    public la8 f;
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
    public fa8 p0;
    public final pa8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final da8 w;
    public final View x;
    public final View y;

    public ia8(pa8 pa8Var, Context context, final int i) {
        super(context);
        int i2;
        this.q0 = pa8Var;
        this.e = new nm4((byte) 15, false);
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
        hvb resourceProvider = pa8Var.getResourceProvider();
        jm0 jm0Var = pa8Var.H;
        y98 y98Var = new y98(this, context2, resourceProvider, i);
        this.b = y98Var;
        y98Var.setClipToPadding(false);
        y98Var.setSections(true);
        ((yd3) y98Var.getItemAnimator()).m = false;
        getContext();
        v95 v95Var = new v95(3);
        this.c = v95Var;
        v95Var.O = new as1(this, (byte) 11);
        y98Var.i(new xr(this, (byte) 8));
        y98Var.setLayoutManager(v95Var);
        ba8 ba8Var = new ba8(this, context, i);
        this.d = ba8Var;
        y98Var.setAdapter(ba8Var);
        y98Var.setOnItemClickListener(new hd9() {
            @Override
            public final void c(int i3, View view) {
                na8 na8Var;
                ia8 ia8Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                ia8 ia8Var2 = ia8.this;
                pa8 pa8Var2 = ia8Var2.q0;
                ArrayList arrayList = ia8Var2.m0;
                if (view instanceof ha8) {
                    ha8 ha8Var = (ha8) view;
                    boolean z = ia8Var2.n0;
                    if (ia8Var2.p0 == null) {
                        cm cmVar = ha8Var.c;
                        w7a[] w7aVarArr = new w7a[1];
                        Point point = pl.q;
                        int min = (int) Math.min(pl.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(pl.M(324.0f), point.x * 0.95f);
                        if (cmVar != null) {
                            cmVar.f();
                            ha8Var.c();
                            Rect rect = pl.Q;
                            rect.set(cmVar.getBounds());
                            if (z) {
                                i5 = (pl.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(ha8Var.getHeight() - rect.centerY())) - pl.M(16.0f);
                            }
                            i4 = pl.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = ia8Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        hvb resourceProvider2 = pa8Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        ea8 ea8Var = new ea8(ia8Var2, pa8Var2, context3, valueOf2, i6, resourceProvider2, i7, ha8Var.a(), ha8Var, w7aVarArr);
                        ea8Var.h1 = true;
                        long j = ia8Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        ea8Var.setSelected(valueOf);
                        ea8Var.setSaveState(3);
                        ea8Var.y(cmVar, ha8Var);
                        fa8 fa8Var = new fa8(ia8Var2, ea8Var);
                        ia8Var2.p0 = fa8Var;
                        w7aVarArr[0] = fa8Var;
                        if (ag6.a0) {
                            i9 = 3;
                        }
                        fa8Var.showAsDropDown(ha8Var, 0, i10, i9 | 48);
                        w7aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = ia8Var2.W;
                boolean z2 = i;
                if (i3 == i11) {
                    ia8Var2.h = -1;
                    ia8Var2.n = 0L;
                    ia8Var2.r = null;
                    ia8Var2.s = null;
                    ia8Var2.J = null;
                    ia8Var2.i();
                    if (!z2) {
                        pa8Var2.h.i();
                    }
                    ha8 ha8Var2 = ia8Var2.E;
                    if (ha8Var2 != null) {
                        ha8Var2.b(true);
                    }
                    ia8Var2.j(true);
                    ia8Var2.f(true);
                    ia8 ia8Var3 = pa8Var2.n;
                    if (ia8Var3 != null && (na8Var = ia8Var3.a) != null && (ia8Var = pa8Var2.h) != null) {
                        na8Var.a(ia8Var.h);
                        return;
                    }
                    return;
                }
                int i12 = ia8Var2.c0;
                if (i3 >= i12 && i3 < ia8Var2.d0) {
                    int i13 = i3 - i12;
                    if (ia8Var2.L == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    ia8Var2.n = 0L;
                                    ia8Var2.h = -1;
                                    ia8Var2.J = null;
                                    ia8Var2.r = null;
                                    ia8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                ia8Var2.n = 0L;
                                ia8Var2.h = -1;
                                ia8Var2.J = null;
                                ia8Var2.r = kh7.p0(tL_starGiftUnique);
                                ia8Var2.s = null;
                            }
                            ia8Var2.j(true);
                            ia8Var2.i();
                            ia8Var2.f(true);
                            ha8 ha8Var3 = ia8Var2.E;
                            if (ha8Var3 != null) {
                                ha8Var3.b(true);
                            }
                        }
                    } else if (ia8Var2.K != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                ia8Var2.n = 0L;
                                ia8Var2.h = -1;
                                ia8Var2.r = null;
                                ia8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            ia8Var2.n = 0L;
                            ia8Var2.h = -1;
                            ia8Var2.r = kh7.p0(tL_starGiftUnique2);
                            ia8Var2.s = null;
                        }
                        ia8Var2.J = tL_starGiftUnique2;
                        ia8Var2.j(true);
                        ia8Var2.i();
                        ia8Var2.f(true);
                        ha8 ha8Var4 = ia8Var2.E;
                        if (ha8Var4 != null) {
                            ha8Var4.b(true);
                        }
                    }
                }
            }
        });
        y98Var.j(new ca8(this, i));
        addView(y98Var, j0f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new no2(2131232250, 0), 0, 1, 33);
        if (pa8Var.a) {
            i2 = 2131752401;
        } else {
            i2 = 2131743351;
        }
        String M0 = ag6.M0(i2, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = ag6.M0(2131743350, null);
        f(false);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        y98Var.setItemAnimator(yd3Var);
        View view = new View(getContext());
        this.x = view;
        pm0 pm0Var = new pm0(jm0Var.c(view, null, false));
        pm0Var.b(-pl.M(24.0f), true);
        pm0Var.H = 220;
        view.setBackground(pm0Var);
        addView(view, j0f.e(-1, 72, 55));
        if (i == 0) {
            this.a = new na8(pa8.y0(pa8Var), 0L, pa8.b0(pa8Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            pm0 pm0Var2 = new pm0(jm0Var.c(view2, null, false));
            pm0Var2.b(-pl.M(16.0f), false);
            view2.setBackground(pm0Var2);
            addView(view2, j0f.e(-1, 16, 55));
            da8 da8Var = new da8(getContext(), pa8.c0(pa8Var), 3, 0L, pa8.d0(pa8Var));
            this.w = da8Var;
            da8Var.setImportantForAccessibility(4);
            da8Var.x = pa8Var;
            da8Var.setClipToOutline(true);
            gj gjVar = ppc.a;
            da8Var.setOutlineProvider(new npc(0, pl.M(16.0f)));
            addView(da8Var, j0f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        oa8 oa8Var = new oa8(getContext(), pa8.e0(pa8Var));
        this.F = oa8Var;
        hm0 c = pa8Var.F.c(oa8Var, null, false);
        mm0 mm0Var = new mm0(pa8.f0(pa8Var));
        mm0Var.e = new w00((byte) 19);
        mm0Var.f(0, 0);
        mm0Var.e(0, 0);
        mm0Var.d(0, 0);
        c.q(mm0Var);
        c.s(pl.M(18.0f));
        c.S.e = true;
        oa8Var.I = c;
        oa8Var.H = c;
        oa8Var.G = new x98(this, (byte) 0);
        oa8Var.setVisibility(4);
        addView(oa8Var, j0f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, j0f.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia8.a():boolean");
    }

    public final boolean b() {
        y98 y98Var = this.b;
        if (y98Var != null) {
            for (int i = 0; i < y98Var.getChildCount(); i++) {
                if (y98Var.getChildAt(i) instanceof vn4) {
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
        pa8 pa8Var = this.q0;
        if (!z) {
            TLRPC.User f = pa8Var.getUserConfig().f();
            this.h = bjc.n(f);
            this.n = bjc.o(f);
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
            TLRPC.User f2 = pa8Var.getUserConfig().f();
            this.h = bjc.f(f2);
            this.n = bjc.g(f2);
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
        y98 y98Var = this.b;
        if (z) {
            y98Var.G0();
        }
        d();
        if (z && (i = this.i0) >= 0) {
            this.c.g1(i, this.q0.f);
            y98Var.post(new x98(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        pa8 pa8Var = this.q0;
        nm4 nm4Var = this.e;
        if (tL_starGiftUnique != null) {
            wj resellAmount = tL_starGiftUnique.getResellAmount(xj.a);
            if (tL_starGiftUnique.resale_ton_only) {
                nm4Var.b = t6b.t1(t6b.V0(ag6.a0(null, null, 2131745817, tL_starGiftUnique.getResellAmount(xj.b).d()), true), true);
                nm4Var.c = t6b.T0(ag6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                nm4Var.b = t6b.T0(ag6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                nm4Var.c = null;
            }
        } else {
            if (!pa8Var.getUserConfig().p() && !pa8Var.a) {
                obj = this.O;
            } else if (this.r != null) {
                obj = this.Q;
            } else {
                obj = this.P;
            }
            nm4Var.b = obj;
            nm4Var.c = null;
        }
        if (pa8Var.F0() == this) {
            pa8Var.S = this;
            pa8Var.R.i((CharSequence) nm4Var.b, z, true);
            pa8Var.R.g((SpannableStringBuilder) nm4Var.c, z);
        }
    }

    public final void g() {
        b61 b61Var = this.q0.R;
        if (b61Var != null) {
            b61Var.updateColors();
        }
        da8 da8Var = this.w;
        if (da8Var != null) {
            da8Var.invalidate();
        }
        j(true);
        pl.e0(this.b, new wm7(this, (byte) 9));
        oa8 oa8Var = this.F;
        if (oa8Var != null) {
            l(oa8Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.q0.f;
        float f = 0.0f;
        View view = this.x;
        oa8 oa8Var = this.F;
        if (oa8Var != null && (i = this.i0) >= 0) {
            v95 v95Var = this.c;
            this.G = v95Var.m(i);
            y98 y98Var = this.b;
            int paddingTop = y98Var.getPaddingTop() + i2;
            int K0 = v95Var.K0();
            View view2 = this.G;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = z;
                this.H = !z;
                oa8Var.setVisibility(0);
                oa8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + y98Var.getTop()) - oa8Var.getTop());
            } else if (K0 != -1 && K0 > this.i0) {
                this.I = true;
                this.H = false;
                oa8Var.setVisibility(0);
                oa8Var.setTranslationY((y98Var.getTop() + paddingTop) - oa8Var.getTop());
            } else {
                this.I = false;
                this.H = false;
                oa8Var.setVisibility(0);
                oa8Var.setTranslationY((pl.M(1.0f) + getHeight()) - oa8Var.getTop());
            }
            boolean z2 = this.H;
            if (oa8Var.J != z2) {
                oa8Var.J = z2;
                oa8Var.invalidate();
            }
            if (this.I) {
                f = pl.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            y98Var.invalidate();
            invalidate();
            return;
        }
        this.H = false;
        this.I = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (oa8Var != null) {
            oa8Var.setVisibility(4);
            boolean z3 = this.H;
            if (oa8Var.J != z3) {
                oa8Var.J = z3;
                oa8Var.invalidate();
            }
        }
    }

    public final void i() {
        e97 messageObject;
        da8 da8Var = this.w;
        if (da8Var != null) {
            ld2[] cells = da8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                ld2 ld2Var = cells[i];
                if (ld2Var != null && (messageObject = ld2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    la8 la8Var = this.f;
                    if (la8Var != null) {
                        messageObject.e1 = la8Var.getColorId();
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
        pa8 pa8Var;
        r98 r98Var;
        la8 la8Var = this.f;
        if (la8Var != null) {
            la8Var.a(this.h, z);
        }
        na8 na8Var = this.a;
        if (na8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                na8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                na8Var.c(ah7.a(this.r), z);
                na8Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (uh3.z()) {
                    na8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = kh7.s1(nic.t0).X1(0L);
                    if (X1 != null) {
                        j = uh3.f(X1.emoji_status);
                    }
                    na8Var.e(j, uh3.z(), z);
                }
                na8Var.b(this.h, z);
                na8Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.n0;
        if (!z4 && (r98Var = (pa8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                r98Var.c(ah7.a(tL_emojiStatusCollectible2), z);
            } else {
                r98Var.b(pa8.r0(pa8Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.W;
            k();
            int i2 = this.W;
            ba8 ba8Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    ba8Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                ba8Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            y98 y98Var = this.b;
            if (i3 < y98Var.getChildCount()) {
                View childAt = y98Var.getChildAt(i3);
                if (childAt instanceof v98) {
                    v98 v98Var = (v98) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == v98Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == v98Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    v98Var.b(z3, true);
                } else if (childAt instanceof k15) {
                    k15 k15Var = (k15) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == k15Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == k15Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    k15Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        f4b f4bVar;
        pa8 pa8Var = this.q0;
        f4b f4bVar2 = pa8Var.b;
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
            f4bVar = pa8Var.c;
        } else {
            f4bVar = f4bVar2;
        }
        if ((!z || z) && f4bVar != null) {
            ArrayList arrayList2 = f4bVar.l;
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
                if (!f4bVar2.i && f4bVar2.j) {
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
                    f4bVar.a();
                }
            } else if (this.K != null) {
                long e = nic.h(pa8.q0(pa8Var)).e();
                for (int i9 = 0; i9 < this.K.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i9);
                    if (uh3.n(tL_starGiftUnique.owner_id) != e && uh3.n(tL_starGiftUnique.host_id) != e) {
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
                vj9 vj9Var = this.K;
                if (vj9Var.z || !vj9Var.A) {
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
        oa8 oa8Var = this.F;
        if (oa8Var != null) {
            oa8Var.post(new x98(this, (byte) 1));
        }
    }

    public final void l(oa8 oa8Var) {
        int i;
        int i2 = lvb.d6;
        pa8 pa8Var = this.q0;
        int themedColor = pa8Var.getThemedColor(i2);
        pa8Var.getThemedColor(lvb.a7);
        int themedColor2 = pa8Var.getThemedColor(lvb.z6);
        int themedColor3 = pa8Var.getThemedColor(lvb.G6);
        oa8Var.w.setColor(themedColor);
        oa8Var.y = lvb.p1(0.06f, themedColor3);
        oa8Var.E = themedColor2;
        oa8Var.F = themedColor3;
        su suVar = oa8Var.a;
        for (int i3 = 0; i3 < suVar.getChildCount(); i3++) {
            View childAt = suVar.getChildAt(i3);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (S == oa8Var.d) {
                    i = oa8Var.F;
                } else {
                    i = oa8Var.E;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        suVar.invalidate();
        oa8Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        y98 y98Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            da8 da8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + da8Var.getMeasuredHeight() + pl.m;
            ((ViewGroup.MarginLayoutParams) da8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pl.m;
            ((ViewGroup.MarginLayoutParams) y98Var.getLayoutParams()).topMargin = this.o0 - pl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - pl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - pl.M(16.0f);
            y98Var.setPadding(y98Var.getPaddingLeft(), pl.M(16.0f), y98Var.getPaddingRight(), y98Var.getPaddingBottom());
        } else {
            this.o0 = pl.M(230.0f) + pl.m;
            ((ViewGroup.MarginLayoutParams) y98Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - pl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
