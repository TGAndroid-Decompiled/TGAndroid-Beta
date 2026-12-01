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
public final class k88 extends FrameLayout {
    public static final int r0 = 0;
    public j88 E;
    public final q88 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public zh9 K;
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
    public final p88 a;
    public int a0;
    public final a88 b;
    public int b0;
    public final r85 c;
    public int c0;
    public final d88 d;
    public int d0;
    public final jl4 e;
    public int e0;
    public n88 f;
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
    public h88 p0;
    public final r88 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final f88 w;
    public final View x;
    public final View y;

    public k88(r88 r88Var, Context context, final int i) {
        super(context);
        int i2;
        this.q0 = r88Var;
        this.e = new jl4((byte) 15, false);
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
        atb resourceProvider = r88Var.getResourceProvider();
        wl0 wl0Var = r88Var.H;
        a88 a88Var = new a88(this, context2, resourceProvider, i);
        this.b = a88Var;
        a88Var.setClipToPadding(false);
        a88Var.setSections(true);
        ((fd3) a88Var.getItemAnimator()).m = false;
        getContext();
        r85 r85Var = new r85(3);
        this.c = r85Var;
        r85Var.O = new nr1(this, (byte) 11);
        a88Var.i(new jr(this, (byte) 8));
        a88Var.setLayoutManager(r85Var);
        d88 d88Var = new d88(this, context, i);
        this.d = d88Var;
        a88Var.setAdapter(d88Var);
        a88Var.setOnItemClickListener(new ib9() {
            @Override
            public final void c(int i3, View view) {
                p88 p88Var;
                k88 k88Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                k88 k88Var2 = k88.this;
                r88 r88Var2 = k88Var2.q0;
                ArrayList arrayList = k88Var2.m0;
                if (view instanceof j88) {
                    j88 j88Var = (j88) view;
                    boolean z = k88Var2.n0;
                    if (k88Var2.p0 == null) {
                        tl tlVar = j88Var.c;
                        y5a[] y5aVarArr = new y5a[1];
                        Point point = gl.q;
                        int min = (int) Math.min(gl.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(gl.M(324.0f), point.x * 0.95f);
                        if (tlVar != null) {
                            tlVar.f();
                            j88Var.c();
                            Rect rect = gl.Q;
                            rect.set(tlVar.getBounds());
                            if (z) {
                                i5 = (gl.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(j88Var.getHeight() - rect.centerY())) - gl.M(16.0f);
                            }
                            i4 = gl.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = k88Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        atb resourceProvider2 = r88Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        g88 g88Var = new g88(k88Var2, r88Var2, context3, valueOf2, i6, resourceProvider2, i7, j88Var.a(), j88Var, y5aVarArr);
                        g88Var.h1 = true;
                        long j = k88Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        g88Var.setSelected(valueOf);
                        g88Var.setSaveState(3);
                        g88Var.y(tlVar, j88Var);
                        h88 h88Var = new h88(k88Var2, g88Var);
                        k88Var2.p0 = h88Var;
                        y5aVarArr[0] = h88Var;
                        if (ue6.a0) {
                            i9 = 3;
                        }
                        h88Var.showAsDropDown(j88Var, 0, i10, i9 | 48);
                        y5aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = k88Var2.W;
                boolean z2 = i;
                if (i3 == i11) {
                    k88Var2.h = -1;
                    k88Var2.n = 0L;
                    k88Var2.r = null;
                    k88Var2.s = null;
                    k88Var2.J = null;
                    k88Var2.i();
                    if (!z2) {
                        r88Var2.h.i();
                    }
                    j88 j88Var2 = k88Var2.E;
                    if (j88Var2 != null) {
                        j88Var2.b(true);
                    }
                    k88Var2.j(true);
                    k88Var2.f(true);
                    k88 k88Var3 = r88Var2.n;
                    if (k88Var3 != null && (p88Var = k88Var3.a) != null && (k88Var = r88Var2.h) != null) {
                        p88Var.a(k88Var.h);
                        return;
                    }
                    return;
                }
                int i12 = k88Var2.c0;
                if (i3 >= i12 && i3 < k88Var2.d0) {
                    int i13 = i3 - i12;
                    if (k88Var2.L == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    k88Var2.n = 0L;
                                    k88Var2.h = -1;
                                    k88Var2.J = null;
                                    k88Var2.r = null;
                                    k88Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                k88Var2.n = 0L;
                                k88Var2.h = -1;
                                k88Var2.J = null;
                                k88Var2.r = fg7.p0(tL_starGiftUnique);
                                k88Var2.s = null;
                            }
                            k88Var2.j(true);
                            k88Var2.i();
                            k88Var2.f(true);
                            j88 j88Var3 = k88Var2.E;
                            if (j88Var3 != null) {
                                j88Var3.b(true);
                            }
                        }
                    } else if (k88Var2.K != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                k88Var2.n = 0L;
                                k88Var2.h = -1;
                                k88Var2.r = null;
                                k88Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            k88Var2.n = 0L;
                            k88Var2.h = -1;
                            k88Var2.r = fg7.p0(tL_starGiftUnique2);
                            k88Var2.s = null;
                        }
                        k88Var2.J = tL_starGiftUnique2;
                        k88Var2.j(true);
                        k88Var2.i();
                        k88Var2.f(true);
                        j88 j88Var4 = k88Var2.E;
                        if (j88Var4 != null) {
                            j88Var4.b(true);
                        }
                    }
                }
            }
        });
        a88Var.j(new e88(this, i));
        addView(a88Var, vxe.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new zn2(2131232250, 0), 0, 1, 33);
        if (r88Var.a) {
            i2 = 2131752401;
        } else {
            i2 = 2131743400;
        }
        String M0 = ue6.M0(i2, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = ue6.M0(2131743399, null);
        f(false);
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        a88Var.setItemAnimator(fd3Var);
        View view = new View(getContext());
        this.x = view;
        cm0 cm0Var = new cm0(wl0Var.c(view, null, false));
        cm0Var.b(-gl.M(24.0f), true);
        cm0Var.H = 220;
        view.setBackground(cm0Var);
        addView(view, vxe.e(-1, 72, 55));
        if (i == 0) {
            this.a = new p88(r88.y0(r88Var), 0L, r88.b0(r88Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            cm0 cm0Var2 = new cm0(wl0Var.c(view2, null, false));
            cm0Var2.b(-gl.M(16.0f), false);
            view2.setBackground(cm0Var2);
            addView(view2, vxe.e(-1, 16, 55));
            f88 f88Var = new f88(getContext(), r88.c0(r88Var), 3, 0L, r88.d0(r88Var));
            this.w = f88Var;
            f88Var.setImportantForAccessibility(4);
            f88Var.x = r88Var;
            f88Var.setClipToOutline(true);
            xi xiVar = fnc.a;
            f88Var.setOutlineProvider(new dnc(0, gl.M(16.0f)));
            addView(f88Var, vxe.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        q88 q88Var = new q88(getContext(), r88.e0(r88Var));
        this.F = q88Var;
        ul0 c = r88Var.F.c(q88Var, null, false);
        zl0 zl0Var = new zl0(r88.f0(r88Var));
        zl0Var.e = new i00((byte) 19);
        zl0Var.f(0, 0);
        zl0Var.e(0, 0);
        zl0Var.d(0, 0);
        c.q(zl0Var);
        c.s(gl.M(18.0f));
        c.S.e = true;
        q88Var.I = c;
        q88Var.H = c;
        q88Var.G = new z78(this, (byte) 0);
        q88Var.setVisibility(4);
        addView(q88Var, vxe.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, vxe.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k88.a():boolean");
    }

    public final boolean b() {
        a88 a88Var = this.b;
        if (a88Var != null) {
            for (int i = 0; i < a88Var.getChildCount(); i++) {
                if (a88Var.getChildAt(i) instanceof rm4) {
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
        r88 r88Var = this.q0;
        if (!z) {
            TLRPC.User f = r88Var.getUserConfig().f();
            this.h = rgc.n(f);
            this.n = rgc.o(f);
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
            TLRPC.User f2 = r88Var.getUserConfig().f();
            this.h = rgc.f(f2);
            this.n = rgc.g(f2);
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
        a88 a88Var = this.b;
        if (z) {
            a88Var.G0();
        }
        d();
        if (z && (i = this.i0) >= 0) {
            this.c.g1(i, this.q0.f);
            a88Var.post(new z78(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        r88 r88Var = this.q0;
        jl4 jl4Var = this.e;
        if (tL_starGiftUnique != null) {
            nj resellAmount = tL_starGiftUnique.getResellAmount(oj.a);
            if (tL_starGiftUnique.resale_ton_only) {
                jl4Var.b = m4b.t1(m4b.V0(ue6.a0(null, null, 2131745863, tL_starGiftUnique.getResellAmount(oj.b).d()), true), true);
                jl4Var.c = m4b.T0(ue6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                jl4Var.b = m4b.T0(ue6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                jl4Var.c = null;
            }
        } else {
            if (!r88Var.getUserConfig().p() && !r88Var.a) {
                obj = this.O;
            } else if (this.r != null) {
                obj = this.Q;
            } else {
                obj = this.P;
            }
            jl4Var.b = obj;
            jl4Var.c = null;
        }
        if (r88Var.F0() == this) {
            r88Var.S = this;
            r88Var.R.i((CharSequence) jl4Var.b, z, true);
            r88Var.R.g((SpannableStringBuilder) jl4Var.c, z);
        }
    }

    public final void g() {
        o51 o51Var = this.q0.R;
        if (o51Var != null) {
            o51Var.updateColors();
        }
        f88 f88Var = this.w;
        if (f88Var != null) {
            f88Var.invalidate();
        }
        j(true);
        gl.e0(this.b, new vl7(this, (byte) 10));
        q88 q88Var = this.F;
        if (q88Var != null) {
            l(q88Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.q0.f;
        float f = 0.0f;
        View view = this.x;
        q88 q88Var = this.F;
        if (q88Var != null && (i = this.i0) >= 0) {
            r85 r85Var = this.c;
            this.G = r85Var.m(i);
            a88 a88Var = this.b;
            int paddingTop = a88Var.getPaddingTop() + i2;
            int K0 = r85Var.K0();
            View view2 = this.G;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = z;
                this.H = !z;
                q88Var.setVisibility(0);
                q88Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + a88Var.getTop()) - q88Var.getTop());
            } else if (K0 != -1 && K0 > this.i0) {
                this.I = true;
                this.H = false;
                q88Var.setVisibility(0);
                q88Var.setTranslationY((a88Var.getTop() + paddingTop) - q88Var.getTop());
            } else {
                this.I = false;
                this.H = false;
                q88Var.setVisibility(0);
                q88Var.setTranslationY((gl.M(1.0f) + getHeight()) - q88Var.getTop());
            }
            boolean z2 = this.H;
            if (q88Var.J != z2) {
                q88Var.J = z2;
                q88Var.invalidate();
            }
            if (this.I) {
                f = gl.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            a88Var.invalidate();
            invalidate();
            return;
        }
        this.H = false;
        this.I = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (q88Var != null) {
            q88Var.setVisibility(4);
            boolean z3 = this.H;
            if (q88Var.J != z3) {
                q88Var.J = z3;
                q88Var.invalidate();
            }
        }
    }

    public final void i() {
        z77 messageObject;
        f88 f88Var = this.w;
        if (f88Var != null) {
            yc2[] cells = f88Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                yc2 yc2Var = cells[i];
                if (yc2Var != null && (messageObject = yc2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    n88 n88Var = this.f;
                    if (n88Var != null) {
                        messageObject.e1 = n88Var.getColorId();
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
        r88 r88Var;
        t78 t78Var;
        n88 n88Var = this.f;
        if (n88Var != null) {
            n88Var.a(this.h, z);
        }
        p88 p88Var = this.a;
        if (p88Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                p88Var.e(tL_emojiStatusCollectible.document_id, true, z);
                p88Var.c(vf7.a(this.r), z);
                p88Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (bh3.z()) {
                    p88Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = fg7.s1(dgc.t0).X1(0L);
                    if (X1 != null) {
                        j = bh3.f(X1.emoji_status);
                    }
                    p88Var.e(j, bh3.z(), z);
                }
                p88Var.b(this.h, z);
                p88Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.n0;
        if (!z4 && (t78Var = (r88Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                t78Var.c(vf7.a(tL_emojiStatusCollectible2), z);
            } else {
                t78Var.b(r88.r0(r88Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.W;
            k();
            int i2 = this.W;
            d88 d88Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    d88Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                d88Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            a88 a88Var = this.b;
            if (i3 < a88Var.getChildCount()) {
                View childAt = a88Var.getChildAt(i3);
                if (childAt instanceof x78) {
                    x78 x78Var = (x78) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == x78Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == x78Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    x78Var.b(z3, true);
                } else if (childAt instanceof g05) {
                    g05 g05Var = (g05) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == g05Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == g05Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    g05Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        a2b a2bVar;
        r88 r88Var = this.q0;
        a2b a2bVar2 = r88Var.b;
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
            a2bVar = r88Var.c;
        } else {
            a2bVar = a2bVar2;
        }
        if ((!z || z) && a2bVar != null) {
            ArrayList arrayList2 = a2bVar.l;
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
                if (!a2bVar2.i && a2bVar2.j) {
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
                    a2bVar.a();
                }
            } else if (this.K != null) {
                long e = dgc.h(r88.q0(r88Var)).e();
                for (int i9 = 0; i9 < this.K.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i9);
                    if (bh3.n(tL_starGiftUnique.owner_id) != e && bh3.n(tL_starGiftUnique.host_id) != e) {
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
                zh9 zh9Var = this.K;
                if (zh9Var.z || !zh9Var.A) {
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
        q88 q88Var = this.F;
        if (q88Var != null) {
            q88Var.post(new z78(this, (byte) 1));
        }
    }

    public final void l(q88 q88Var) {
        int i;
        int i2 = etb.d6;
        r88 r88Var = this.q0;
        int themedColor = r88Var.getThemedColor(i2);
        r88Var.getThemedColor(etb.a7);
        int themedColor2 = r88Var.getThemedColor(etb.z6);
        int themedColor3 = r88Var.getThemedColor(etb.G6);
        q88Var.w.setColor(themedColor);
        q88Var.y = etb.p1(0.06f, themedColor3);
        q88Var.E = themedColor2;
        q88Var.F = themedColor3;
        eu euVar = q88Var.a;
        for (int i3 = 0; i3 < euVar.getChildCount(); i3++) {
            View childAt = euVar.getChildAt(i3);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (S == q88Var.d) {
                    i = q88Var.F;
                } else {
                    i = q88Var.E;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        euVar.invalidate();
        q88Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        a88 a88Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            f88 f88Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + f88Var.getMeasuredHeight() + gl.m;
            ((ViewGroup.MarginLayoutParams) f88Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + gl.m;
            ((ViewGroup.MarginLayoutParams) a88Var.getLayoutParams()).topMargin = this.o0 - gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - gl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - gl.M(16.0f);
            a88Var.setPadding(a88Var.getPaddingLeft(), gl.M(16.0f), a88Var.getPaddingRight(), a88Var.getPaddingBottom());
        } else {
            this.o0 = gl.M(230.0f) + gl.m;
            ((ViewGroup.MarginLayoutParams) a88Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - gl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
