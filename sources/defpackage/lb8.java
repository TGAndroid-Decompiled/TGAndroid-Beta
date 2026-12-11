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
public final class lb8 extends FrameLayout {
    public static final int r0 = 0;
    public kb8 E;
    public final rb8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public sk9 K;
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
    public final qb8 a;
    public int a0;
    public final bb8 b;
    public int b0;
    public final gb5 c;
    public int c0;
    public final eb8 d;
    public int d0;
    public final bq4 e;
    public int e0;
    public ob8 f;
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
    public ib8 p0;
    public final sb8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final gb8 w;
    public final View x;
    public final View y;

    public lb8(sb8 sb8Var, Context context, final int i) {
        super(context);
        int i2;
        this.q0 = sb8Var;
        this.e = new bq4((byte) 14);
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
        ewb resourceProvider = sb8Var.getResourceProvider();
        tm0 tm0Var = sb8Var.H;
        bb8 bb8Var = new bb8(this, context2, resourceProvider, i);
        this.b = bb8Var;
        bb8Var.setClipToPadding(false);
        bb8Var.setSections(true);
        ((he3) bb8Var.getItemAnimator()).m = false;
        getContext();
        gb5 gb5Var = new gb5(3);
        this.c = gb5Var;
        gb5Var.O = new js1(this, (byte) 11);
        bb8Var.i(new js(this, (byte) 8));
        bb8Var.setLayoutManager(gb5Var);
        eb8 eb8Var = new eb8(this, context, i);
        this.d = eb8Var;
        bb8Var.setAdapter(eb8Var);
        bb8Var.setOnItemClickListener(new me9() {
            @Override
            public final void d(int i3, View view) {
                qb8 qb8Var;
                lb8 lb8Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                lb8 lb8Var2 = lb8.this;
                sb8 sb8Var2 = lb8Var2.q0;
                ArrayList arrayList = lb8Var2.m0;
                if (view instanceof kb8) {
                    kb8 kb8Var = (kb8) view;
                    boolean z = lb8Var2.n0;
                    if (lb8Var2.p0 == null) {
                        nm nmVar = kb8Var.c;
                        u8a[] u8aVarArr = new u8a[1];
                        Point point = am.q;
                        int min = (int) Math.min(am.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(am.M(324.0f), point.x * 0.95f);
                        if (nmVar != null) {
                            nmVar.f();
                            kb8Var.c();
                            Rect rect = am.Q;
                            rect.set(nmVar.getBounds());
                            if (z) {
                                i5 = (am.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(kb8Var.getHeight() - rect.centerY())) - am.M(16.0f);
                            }
                            i4 = am.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = lb8Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        ewb resourceProvider2 = sb8Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        hb8 hb8Var = new hb8(lb8Var2, sb8Var2, context3, valueOf2, i6, resourceProvider2, i7, kb8Var.a(), kb8Var, u8aVarArr);
                        hb8Var.h1 = true;
                        long j = lb8Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        hb8Var.setSelected(valueOf);
                        hb8Var.setSaveState(3);
                        hb8Var.y(nmVar, kb8Var);
                        ib8 ib8Var = new ib8(lb8Var2, hb8Var);
                        lb8Var2.p0 = ib8Var;
                        u8aVarArr[0] = ib8Var;
                        if (jh6.a0) {
                            i9 = 3;
                        }
                        ib8Var.showAsDropDown(kb8Var, 0, i10, i9 | 48);
                        u8aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = lb8Var2.W;
                boolean z2 = i;
                if (i3 == i11) {
                    lb8Var2.h = -1;
                    lb8Var2.n = 0L;
                    lb8Var2.r = null;
                    lb8Var2.s = null;
                    lb8Var2.J = null;
                    lb8Var2.i();
                    if (!z2) {
                        sb8Var2.h.i();
                    }
                    kb8 kb8Var2 = lb8Var2.E;
                    if (kb8Var2 != null) {
                        kb8Var2.b(true);
                    }
                    lb8Var2.j(true);
                    lb8Var2.f(true);
                    lb8 lb8Var3 = sb8Var2.n;
                    if (lb8Var3 != null && (qb8Var = lb8Var3.a) != null && (lb8Var = sb8Var2.h) != null) {
                        qb8Var.a(lb8Var.h);
                        return;
                    }
                    return;
                }
                int i12 = lb8Var2.c0;
                if (i3 >= i12 && i3 < lb8Var2.d0) {
                    int i13 = i3 - i12;
                    if (lb8Var2.L == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    lb8Var2.n = 0L;
                                    lb8Var2.h = -1;
                                    lb8Var2.J = null;
                                    lb8Var2.r = null;
                                    lb8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                lb8Var2.n = 0L;
                                lb8Var2.h = -1;
                                lb8Var2.J = null;
                                lb8Var2.r = li7.p0(tL_starGiftUnique);
                                lb8Var2.s = null;
                            }
                            lb8Var2.j(true);
                            lb8Var2.i();
                            lb8Var2.f(true);
                            kb8 kb8Var3 = lb8Var2.E;
                            if (kb8Var3 != null) {
                                kb8Var3.b(true);
                            }
                        }
                    } else if (lb8Var2.K != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                lb8Var2.n = 0L;
                                lb8Var2.h = -1;
                                lb8Var2.r = null;
                                lb8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            lb8Var2.n = 0L;
                            lb8Var2.h = -1;
                            lb8Var2.r = li7.p0(tL_starGiftUnique2);
                            lb8Var2.s = null;
                        }
                        lb8Var2.J = tL_starGiftUnique2;
                        lb8Var2.j(true);
                        lb8Var2.i();
                        lb8Var2.f(true);
                        kb8 kb8Var4 = lb8Var2.E;
                        if (kb8Var4 != null) {
                            kb8Var4.b(true);
                        }
                    }
                }
            }
        });
        bb8Var.j(new fb8(this, i));
        addView(bb8Var, b1f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new wo2(2131232252, 0), 0, 1, 33);
        if (sb8Var.a) {
            i2 = 2131752403;
        } else {
            i2 = 2131743329;
        }
        String M0 = jh6.M0(i2, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = jh6.M0(2131743328, null);
        f(false);
        he3 he3Var = new he3();
        he3Var.n(350L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        bb8Var.setItemAnimator(he3Var);
        View view = new View(getContext());
        this.x = view;
        an0 an0Var = new an0(tm0Var.c(view, null, false));
        an0Var.b(-am.M(24.0f), true);
        an0Var.H = 220;
        view.setBackground(an0Var);
        addView(view, b1f.e(-1, 72, 55));
        if (i == 0) {
            this.a = new qb8(sb8.z0(sb8Var), 0L, sb8.c0(sb8Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            an0 an0Var2 = new an0(tm0Var.c(view2, null, false));
            an0Var2.b(-am.M(16.0f), false);
            view2.setBackground(an0Var2);
            addView(view2, b1f.e(-1, 16, 55));
            gb8 gb8Var = new gb8(getContext(), sb8.d0(sb8Var), 3, 0L, sb8.e0(sb8Var));
            this.w = gb8Var;
            gb8Var.setImportantForAccessibility(4);
            gb8Var.x = sb8Var;
            gb8Var.setClipToOutline(true);
            rj rjVar = gqc.a;
            gb8Var.setOutlineProvider(new eqc(0, am.M(16.0f)));
            addView(gb8Var, b1f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        rb8 rb8Var = new rb8(getContext(), sb8.f0(sb8Var));
        this.F = rb8Var;
        rm0 c = sb8Var.F.c(rb8Var, null, false);
        xm0 xm0Var = new xm0(sb8.g0(sb8Var));
        xm0Var.e = new f10((byte) 19);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        c.q(xm0Var);
        c.s(am.M(18.0f));
        c.T.e = true;
        rb8Var.I = c;
        rb8Var.H = c;
        rb8Var.G = new ab8(this, (byte) 0);
        rb8Var.setVisibility(4);
        addView(rb8Var, b1f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, b1f.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb8.a():boolean");
    }

    public final boolean b() {
        bb8 bb8Var = this.b;
        if (bb8Var != null) {
            for (int i = 0; i < bb8Var.getChildCount(); i++) {
                if (bb8Var.getChildAt(i) instanceof ao4) {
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
        sb8 sb8Var = this.q0;
        if (!z) {
            TLRPC.User f = sb8Var.getUserConfig().f();
            this.h = rjc.n(f);
            this.n = rjc.o(f);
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
            TLRPC.User f2 = sb8Var.getUserConfig().f();
            this.h = rjc.f(f2);
            this.n = rjc.g(f2);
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
        bb8 bb8Var = this.b;
        if (z) {
            bb8Var.G0();
        }
        d();
        if (z && (i = this.i0) >= 0) {
            this.c.g1(i, this.q0.f);
            bb8Var.post(new ab8(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        sb8 sb8Var = this.q0;
        bq4 bq4Var = this.e;
        if (tL_starGiftUnique != null) {
            hk resellAmount = tL_starGiftUnique.getResellAmount(ik.a);
            if (tL_starGiftUnique.resale_ton_only) {
                bq4Var.b = t7b.u1(t7b.W0(jh6.a0(null, null, 2131745801, tL_starGiftUnique.getResellAmount(ik.b).d()), true), true);
                bq4Var.c = t7b.U0(jh6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                bq4Var.b = t7b.U0(jh6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                bq4Var.c = null;
            }
        } else {
            if (!sb8Var.getUserConfig().p() && !sb8Var.a) {
                obj = this.O;
            } else if (this.r != null) {
                obj = this.Q;
            } else {
                obj = this.P;
            }
            bq4Var.b = obj;
            bq4Var.c = null;
        }
        if (sb8Var.G0() == this) {
            sb8Var.S = this;
            sb8Var.R.i((CharSequence) bq4Var.b, z, true);
            sb8Var.R.g((SpannableStringBuilder) bq4Var.c, z);
        }
    }

    public final void g() {
        l61 l61Var = this.q0.R;
        if (l61Var != null) {
            l61Var.updateColors();
        }
        gb8 gb8Var = this.w;
        if (gb8Var != null) {
            gb8Var.invalidate();
        }
        j(true);
        am.e0(this.b, new vn7(this, (byte) 9));
        rb8 rb8Var = this.F;
        if (rb8Var != null) {
            l(rb8Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.q0.f;
        float f = 0.0f;
        View view = this.x;
        rb8 rb8Var = this.F;
        if (rb8Var != null && (i = this.i0) >= 0) {
            gb5 gb5Var = this.c;
            this.G = gb5Var.m(i);
            bb8 bb8Var = this.b;
            int paddingTop = bb8Var.getPaddingTop() + i2;
            int K0 = gb5Var.K0();
            View view2 = this.G;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = z;
                this.H = !z;
                rb8Var.setVisibility(0);
                rb8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + bb8Var.getTop()) - rb8Var.getTop());
            } else if (K0 != -1 && K0 > this.i0) {
                this.I = true;
                this.H = false;
                rb8Var.setVisibility(0);
                rb8Var.setTranslationY((bb8Var.getTop() + paddingTop) - rb8Var.getTop());
            } else {
                this.I = false;
                this.H = false;
                rb8Var.setVisibility(0);
                rb8Var.setTranslationY((am.M(1.0f) + getHeight()) - rb8Var.getTop());
            }
            boolean z2 = this.H;
            if (rb8Var.J != z2) {
                rb8Var.J = z2;
                rb8Var.invalidate();
            }
            if (this.I) {
                f = am.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            bb8Var.invalidate();
            invalidate();
            return;
        }
        this.H = false;
        this.I = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (rb8Var != null) {
            rb8Var.setVisibility(4);
            boolean z3 = this.H;
            if (rb8Var.J != z3) {
                rb8Var.J = z3;
                rb8Var.invalidate();
            }
        }
    }

    public final void i() {
        ca7 messageObject;
        gb8 gb8Var = this.w;
        if (gb8Var != null) {
            td2[] cells = gb8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                td2 td2Var = cells[i];
                if (td2Var != null && (messageObject = td2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    ob8 ob8Var = this.f;
                    if (ob8Var != null) {
                        messageObject.e1 = ob8Var.getColorId();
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
        sb8 sb8Var;
        ua8 ua8Var;
        ob8 ob8Var = this.f;
        if (ob8Var != null) {
            ob8Var.a(this.h, z);
        }
        qb8 qb8Var = this.a;
        if (qb8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                qb8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                qb8Var.c(ai7.a(this.r), z);
                qb8Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (fi3.z()) {
                    qb8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = li7.s1(djc.t0).X1(0L);
                    if (X1 != null) {
                        j = fi3.f(X1.emoji_status);
                    }
                    qb8Var.e(j, fi3.z(), z);
                }
                qb8Var.b(this.h, z);
                qb8Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.n0;
        if (!z4 && (ua8Var = (sb8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                ua8Var.c(ai7.a(tL_emojiStatusCollectible2), z);
            } else {
                ua8Var.b(sb8.s0(sb8Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.W;
            k();
            int i2 = this.W;
            eb8 eb8Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    eb8Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                eb8Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            bb8 bb8Var = this.b;
            if (i3 < bb8Var.getChildCount()) {
                View childAt = bb8Var.getChildAt(i3);
                if (childAt instanceof ya8) {
                    ya8 ya8Var = (ya8) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == ya8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == ya8Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ya8Var.b(z3, true);
                } else if (childAt instanceof u25) {
                    u25 u25Var = (u25) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == u25Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == u25Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    u25Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        f5b f5bVar;
        sb8 sb8Var = this.q0;
        f5b f5bVar2 = sb8Var.b;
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
            f5bVar = sb8Var.c;
        } else {
            f5bVar = f5bVar2;
        }
        if ((!z || z) && f5bVar != null) {
            ArrayList arrayList2 = f5bVar.l;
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
                if (!f5bVar2.i && f5bVar2.j) {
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
                    f5bVar.a();
                }
            } else if (this.K != null) {
                long e = djc.h(sb8.r0(sb8Var)).e();
                for (int i9 = 0; i9 < this.K.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i9);
                    if (fi3.n(tL_starGiftUnique.owner_id) != e && fi3.n(tL_starGiftUnique.host_id) != e) {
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
                sk9 sk9Var = this.K;
                if (sk9Var.y || !sk9Var.z) {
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
                    this.K.p(false);
                }
            }
            int i14 = this.l0;
            i = i14 + 1;
            this.l0 = i;
            this.h0 = i14;
        }
        this.l0 = i + 1;
        this.V = i;
        rb8 rb8Var = this.F;
        if (rb8Var != null) {
            rb8Var.post(new ab8(this, (byte) 1));
        }
    }

    public final void l(rb8 rb8Var) {
        int i;
        int i2 = jwb.d6;
        sb8 sb8Var = this.q0;
        int themedColor = sb8Var.getThemedColor(i2);
        sb8Var.getThemedColor(jwb.a7);
        int themedColor2 = sb8Var.getThemedColor(jwb.z6);
        int themedColor3 = sb8Var.getThemedColor(jwb.G6);
        rb8Var.w.setColor(themedColor);
        rb8Var.y = jwb.r1(0.06f, themedColor3);
        rb8Var.E = themedColor2;
        rb8Var.F = themedColor3;
        bv bvVar = rb8Var.a;
        for (int i3 = 0; i3 < bvVar.getChildCount(); i3++) {
            View childAt = bvVar.getChildAt(i3);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (S == rb8Var.d) {
                    i = rb8Var.F;
                } else {
                    i = rb8Var.E;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        bvVar.invalidate();
        rb8Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        bb8 bb8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            gb8 gb8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + gb8Var.getMeasuredHeight() + am.m;
            ((ViewGroup.MarginLayoutParams) gb8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + am.m;
            ((ViewGroup.MarginLayoutParams) bb8Var.getLayoutParams()).topMargin = this.o0 - am.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - am.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - am.M(16.0f);
            bb8Var.setPadding(bb8Var.getPaddingLeft(), am.M(16.0f), bb8Var.getPaddingRight(), bb8Var.getPaddingBottom());
        } else {
            this.o0 = am.M(230.0f) + am.m;
            ((ViewGroup.MarginLayoutParams) bb8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - am.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
