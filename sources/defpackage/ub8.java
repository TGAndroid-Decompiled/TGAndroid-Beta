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
public final class ub8 extends FrameLayout {
    public static final int r0 = 0;
    public tb8 E;
    public final ac8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public al9 K;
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
    public final zb8 a;
    public int a0;
    public final kb8 b;
    public int b0;
    public final gb5 c;
    public int c0;
    public final nb8 d;
    public int d0;
    public final dq4 e;
    public int e0;
    public xb8 f;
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
    public rb8 p0;
    public final bc8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final pb8 w;
    public final View x;
    public final View y;

    public ub8(bc8 bc8Var, Context context, final int i) {
        super(context);
        int i2;
        jq5 jq5Var;
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        int i3;
        iwb iwbVar4;
        this.q0 = bc8Var;
        this.e = new dq4((byte) 14);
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
        iwb resourceProvider = bc8Var.getResourceProvider();
        sm0 sm0Var = bc8Var.H;
        kb8 kb8Var = new kb8(this, context2, resourceProvider, i);
        this.b = kb8Var;
        kb8Var.setClipToPadding(false);
        kb8Var.setSections(true);
        ((je3) kb8Var.getItemAnimator()).m = false;
        getContext();
        gb5 gb5Var = new gb5(3);
        this.c = gb5Var;
        gb5Var.O = new ls1(this, (byte) 11);
        kb8Var.i(new js(this, (byte) 8));
        kb8Var.setLayoutManager(gb5Var);
        nb8 nb8Var = new nb8(this, context, i);
        this.d = nb8Var;
        kb8Var.setAdapter(nb8Var);
        kb8Var.setOnItemClickListener(new ve9() {
            @Override
            public final void d(int i4, View view) {
                zb8 zb8Var;
                ub8 ub8Var;
                int i5;
                int i6;
                int i7;
                int i8;
                Long valueOf;
                ub8 ub8Var2 = ub8.this;
                bc8 bc8Var2 = ub8Var2.q0;
                ArrayList arrayList = ub8Var2.m0;
                if (view instanceof tb8) {
                    tb8 tb8Var = (tb8) view;
                    boolean z = ub8Var2.n0;
                    if (ub8Var2.p0 == null) {
                        om omVar = tb8Var.c;
                        c9a[] c9aVarArr = new c9a[1];
                        Point point = bm.q;
                        int min = (int) Math.min(bm.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                        if (omVar != null) {
                            omVar.f();
                            tb8Var.c();
                            Rect rect = bm.Q;
                            rect.set(omVar.getBounds());
                            if (z) {
                                i6 = (bm.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i6 = (-(tb8Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                            }
                            i5 = bm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i5 = 0;
                            i6 = 0;
                        }
                        int i9 = i5;
                        Context context3 = ub8Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i9);
                        int i10 = 5;
                        if (z) {
                            i7 = 5;
                        } else {
                            i7 = 7;
                        }
                        iwb resourceProvider2 = bc8Var2.getResourceProvider();
                        if (z) {
                            i8 = 24;
                        } else {
                            i8 = 16;
                        }
                        int i11 = i6;
                        qb8 qb8Var = new qb8(ub8Var2, bc8Var2, context3, valueOf2, i7, resourceProvider2, i8, tb8Var.a(), tb8Var, c9aVarArr);
                        qb8Var.h1 = true;
                        long j = ub8Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        qb8Var.setSelected(valueOf);
                        qb8Var.setSaveState(3);
                        qb8Var.y(omVar, tb8Var);
                        rb8 rb8Var = new rb8(ub8Var2, qb8Var);
                        ub8Var2.p0 = rb8Var;
                        c9aVarArr[0] = rb8Var;
                        if (kh6.a0) {
                            i10 = 3;
                        }
                        rb8Var.showAsDropDown(tb8Var, 0, i11, i10 | 48);
                        c9aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i12 = ub8Var2.W;
                boolean z2 = i;
                if (i4 == i12) {
                    ub8Var2.h = -1;
                    ub8Var2.n = 0L;
                    ub8Var2.r = null;
                    ub8Var2.s = null;
                    ub8Var2.J = null;
                    ub8Var2.i();
                    if (!z2) {
                        bc8Var2.h.i();
                    }
                    tb8 tb8Var2 = ub8Var2.E;
                    if (tb8Var2 != null) {
                        tb8Var2.b(true);
                    }
                    ub8Var2.j(true);
                    ub8Var2.f(true);
                    ub8 ub8Var3 = bc8Var2.n;
                    if (ub8Var3 != null && (zb8Var = ub8Var3.a) != null && (ub8Var = bc8Var2.h) != null) {
                        zb8Var.a(ub8Var.h);
                        return;
                    }
                    return;
                }
                int i13 = ub8Var2.c0;
                if (i4 >= i13 && i4 < ub8Var2.d0) {
                    int i14 = i4 - i13;
                    if (ub8Var2.L == null) {
                        if (i14 >= 0 && i14 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i14);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    ub8Var2.n = 0L;
                                    ub8Var2.h = -1;
                                    ub8Var2.J = null;
                                    ub8Var2.r = null;
                                    ub8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                ub8Var2.n = 0L;
                                ub8Var2.h = -1;
                                ub8Var2.J = null;
                                ub8Var2.r = xi7.p0(tL_starGiftUnique);
                                ub8Var2.s = null;
                            }
                            ub8Var2.j(true);
                            ub8Var2.i();
                            ub8Var2.f(true);
                            tb8 tb8Var3 = ub8Var2.E;
                            if (tb8Var3 != null) {
                                tb8Var3.b(true);
                            }
                        }
                    } else if (ub8Var2.K != null && i14 >= 0 && i14 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i14);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                ub8Var2.n = 0L;
                                ub8Var2.h = -1;
                                ub8Var2.r = null;
                                ub8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            ub8Var2.n = 0L;
                            ub8Var2.h = -1;
                            ub8Var2.r = xi7.p0(tL_starGiftUnique2);
                            ub8Var2.s = null;
                        }
                        ub8Var2.J = tL_starGiftUnique2;
                        ub8Var2.j(true);
                        ub8Var2.i();
                        ub8Var2.f(true);
                        tb8 tb8Var4 = ub8Var2.E;
                        if (tb8Var4 != null) {
                            tb8Var4.b(true);
                        }
                    }
                }
            }
        });
        kb8Var.j(new ob8(this, i));
        addView(kb8Var, k1f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new wo2(2131232252, 0), 0, 1, 33);
        if (bc8Var.a) {
            i2 = 2131752402;
        } else {
            i2 = 2131743343;
        }
        String M0 = kh6.M0(i2, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = kh6.M0(2131743342, null);
        f(false);
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        kb8Var.setItemAnimator(je3Var);
        View view = new View(getContext());
        this.x = view;
        zm0 zm0Var = new zm0(sm0Var.c(view, null, false));
        zm0Var.b(-bm.M(24.0f), true);
        zm0Var.H = 220;
        view.setBackground(zm0Var);
        addView(view, k1f.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i3 = ((e) bc8Var).currentAccount;
            iwbVar4 = ((e) bc8Var).resourceProvider;
            this.a = new zb8(i3, 0L, iwbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            zm0 zm0Var2 = new zm0(sm0Var.c(view2, null, false));
            zm0Var2.b(-bm.M(16.0f), false);
            view2.setBackground(zm0Var2);
            addView(view2, k1f.e(-1, 16, 55));
            Context context4 = getContext();
            jq5Var = ((e) bc8Var).parentLayout;
            iwbVar = ((e) bc8Var).resourceProvider;
            pb8 pb8Var = new pb8(context4, jq5Var, 3, 0L, iwbVar);
            this.w = pb8Var;
            pb8Var.setImportantForAccessibility(4);
            pb8Var.x = bc8Var;
            pb8Var.setClipToOutline(true);
            sj sjVar = qqc.a;
            pb8Var.setOutlineProvider(new oqc(0, bm.M(16.0f)));
            addView(pb8Var, k1f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        iwbVar2 = ((e) bc8Var).resourceProvider;
        ac8 ac8Var = new ac8(context5, iwbVar2);
        this.F = ac8Var;
        qm0 c = bc8Var.F.c(ac8Var, null, false);
        iwbVar3 = ((e) bc8Var).resourceProvider;
        wm0 wm0Var = new wm0(iwbVar3);
        wm0Var.e = new g10((byte) 19);
        wm0Var.d(0, 0);
        wm0Var.c(0, 0);
        wm0Var.b(0, 0);
        c.q(wm0Var);
        c.s(bm.M(18.0f));
        c.T.e = true;
        ac8Var.I = c;
        ac8Var.H = c;
        ac8Var.G = new jb8(this, (byte) 0);
        ac8Var.setVisibility(4);
        addView(ac8Var, k1f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, k1f.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub8.a():boolean");
    }

    public final boolean b() {
        kb8 kb8Var = this.b;
        if (kb8Var != null) {
            for (int i = 0; i < kb8Var.getChildCount(); i++) {
                if (kb8Var.getChildAt(i) instanceof bo4) {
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
        bc8 bc8Var = this.q0;
        if (!z) {
            TLRPC.User f = bc8Var.getUserConfig().f();
            this.h = bkc.n(f);
            this.n = bkc.o(f);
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
            TLRPC.User f2 = bc8Var.getUserConfig().f();
            this.h = bkc.f(f2);
            this.n = bkc.g(f2);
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
        kb8 kb8Var = this.b;
        if (z) {
            kb8Var.G0();
        }
        d();
        if (z && (i = this.i0) >= 0) {
            this.c.g1(i, this.q0.f);
            kb8Var.post(new jb8(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        bc8 bc8Var = this.q0;
        dq4 dq4Var = this.e;
        if (tL_starGiftUnique != null) {
            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                dq4Var.b = y7b.t1(y7b.V0(kh6.a0(null, null, 2131745809, tL_starGiftUnique.getResellAmount(jk.b).d()), true), true);
                dq4Var.c = y7b.T0(kh6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                dq4Var.b = y7b.T0(kh6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                dq4Var.c = null;
            }
        } else {
            if (!bc8Var.getUserConfig().p() && !bc8Var.a) {
                obj = this.O;
            } else if (this.r != null) {
                obj = this.Q;
            } else {
                obj = this.P;
            }
            dq4Var.b = obj;
            dq4Var.c = null;
        }
        if (bc8Var.F0() == this) {
            bc8Var.S = this;
            bc8Var.R.i((CharSequence) dq4Var.b, z, true);
            bc8Var.R.g((SpannableStringBuilder) dq4Var.c, z);
        }
    }

    public final void g() {
        l61 l61Var = this.q0.R;
        if (l61Var != null) {
            l61Var.updateColors();
        }
        pb8 pb8Var = this.w;
        if (pb8Var != null) {
            pb8Var.invalidate();
        }
        j(true);
        bm.e0(this.b, new io7(this, (byte) 9));
        ac8 ac8Var = this.F;
        if (ac8Var != null) {
            l(ac8Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.q0.f;
        float f = 0.0f;
        View view = this.x;
        ac8 ac8Var = this.F;
        if (ac8Var != null && (i = this.i0) >= 0) {
            gb5 gb5Var = this.c;
            this.G = gb5Var.m(i);
            kb8 kb8Var = this.b;
            int paddingTop = kb8Var.getPaddingTop() + i2;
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
                ac8Var.setVisibility(0);
                ac8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + kb8Var.getTop()) - ac8Var.getTop());
            } else if (K0 != -1 && K0 > this.i0) {
                this.I = true;
                this.H = false;
                ac8Var.setVisibility(0);
                ac8Var.setTranslationY((kb8Var.getTop() + paddingTop) - ac8Var.getTop());
            } else {
                this.I = false;
                this.H = false;
                ac8Var.setVisibility(0);
                ac8Var.setTranslationY((bm.M(1.0f) + getHeight()) - ac8Var.getTop());
            }
            boolean z2 = this.H;
            if (ac8Var.J != z2) {
                ac8Var.J = z2;
                ac8Var.invalidate();
            }
            if (this.I) {
                f = bm.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            kb8Var.invalidate();
            invalidate();
            return;
        }
        this.H = false;
        this.I = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (ac8Var != null) {
            ac8Var.setVisibility(4);
            boolean z3 = this.H;
            if (ac8Var.J != z3) {
                ac8Var.J = z3;
                ac8Var.invalidate();
            }
        }
    }

    public final void i() {
        pa7 messageObject;
        pb8 pb8Var = this.w;
        if (pb8Var != null) {
            vd2[] cells = pb8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                vd2 vd2Var = cells[i];
                if (vd2Var != null && (messageObject = vd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    xb8 xb8Var = this.f;
                    if (xb8Var != null) {
                        messageObject.e1 = xb8Var.getColorId();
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
        bc8 bc8Var;
        db8 db8Var;
        int i;
        xb8 xb8Var = this.f;
        if (xb8Var != null) {
            xb8Var.a(this.h, z);
        }
        zb8 zb8Var = this.a;
        if (zb8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                zb8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                zb8Var.c(ni7.a(this.r), z);
                zb8Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (gi3.z()) {
                    zb8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = xi7.s1(njc.t0).X1(0L);
                    if (X1 != null) {
                        j = gi3.f(X1.emoji_status);
                    }
                    zb8Var.e(j, gi3.z(), z);
                }
                zb8Var.b(this.h, z);
                zb8Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.n0;
        if (!z4 && (db8Var = (bc8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 == null) {
                i = ((e) bc8Var).currentAccount;
                db8Var.b(i, this.h, z);
            } else {
                db8Var.c(ni7.a(tL_emojiStatusCollectible2), z);
            }
        }
        if (!z4) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            nb8 nb8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    nb8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                nb8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            kb8 kb8Var = this.b;
            if (i4 < kb8Var.getChildCount()) {
                View childAt = kb8Var.getChildAt(i4);
                if (childAt instanceof hb8) {
                    hb8 hb8Var = (hb8) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == hb8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == hb8Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    hb8Var.b(z3, true);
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
                i4++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        j5b j5bVar;
        int i2;
        bc8 bc8Var = this.q0;
        j5b j5bVar2 = bc8Var.b;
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
        int i3 = 3;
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
            j5bVar = bc8Var.c;
        } else {
            j5bVar = j5bVar2;
        }
        if ((!z || z) && j5bVar != null) {
            ArrayList arrayList2 = j5bVar.l;
            this.l0 = i + 1;
            this.i0 = i;
            if (this.L == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) arrayList2.get(i4)).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                int i5 = this.l0;
                this.c0 = i5;
                this.l0 = arrayList.size() + i5;
                int size = arrayList.size() + this.g0;
                this.g0 = size;
                int i6 = this.l0;
                this.d0 = i6;
                if (!j5bVar2.i && j5bVar2.j) {
                    if (arrayList.isEmpty()) {
                        int i7 = this.l0;
                        this.k0 = i7;
                        this.l0 = i7 + 2;
                        this.j0 = i7 + 1;
                    }
                } else {
                    this.e0 = i6;
                    int i8 = 3 - (size % 3);
                    if (size <= 0) {
                        i3 = 9;
                    } else if (i8 > 0) {
                        i3 = i8;
                    }
                    int i9 = i6 + i3;
                    this.l0 = i9;
                    this.g0 = size + i3;
                    this.f0 = i9;
                }
                if (b()) {
                    j5bVar.a();
                }
            } else if (this.K != null) {
                i2 = ((e) bc8Var).currentAccount;
                long e = njc.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (gi3.n(tL_starGiftUnique.owner_id) != e && gi3.n(tL_starGiftUnique.host_id) != e) {
                        arrayList.add(tL_starGiftUnique);
                    }
                }
                int i11 = this.l0;
                this.c0 = i11;
                this.l0 = arrayList.size() + i11;
                int size2 = arrayList.size() + this.g0;
                this.g0 = size2;
                int i12 = this.l0;
                this.d0 = i12;
                al9 al9Var = this.K;
                if (al9Var.z || !al9Var.A) {
                    this.e0 = i12;
                    int i13 = 3 - (size2 % 3);
                    if (size2 <= 0) {
                        i3 = 9;
                    } else if (i13 > 0) {
                        i3 = i13;
                    }
                    int i14 = i12 + i3;
                    this.l0 = i14;
                    this.g0 = size2 + i3;
                    this.f0 = i14;
                }
                if (b()) {
                    this.K.r(false);
                }
            }
            int i15 = this.l0;
            i = i15 + 1;
            this.l0 = i;
            this.h0 = i15;
        }
        this.l0 = i + 1;
        this.V = i;
        ac8 ac8Var = this.F;
        if (ac8Var != null) {
            ac8Var.post(new jb8(this, (byte) 1));
        }
    }

    public final void l(ac8 ac8Var) {
        int i;
        int i2 = nwb.d6;
        bc8 bc8Var = this.q0;
        int themedColor = bc8Var.getThemedColor(i2);
        bc8Var.getThemedColor(nwb.a7);
        int themedColor2 = bc8Var.getThemedColor(nwb.z6);
        int themedColor3 = bc8Var.getThemedColor(nwb.G6);
        ac8Var.w.setColor(themedColor);
        ac8Var.y = nwb.r1(0.06f, themedColor3);
        ac8Var.E = themedColor2;
        ac8Var.F = themedColor3;
        cv cvVar = ac8Var.a;
        for (int i3 = 0; i3 < cvVar.getChildCount(); i3++) {
            View childAt = cvVar.getChildAt(i3);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (S == ac8Var.d) {
                    i = ac8Var.F;
                } else {
                    i = ac8Var.E;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        cvVar.invalidate();
        ac8Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        kb8 kb8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            pb8 pb8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + pb8Var.getMeasuredHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) pb8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
            ((ViewGroup.MarginLayoutParams) kb8Var.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - bm.M(16.0f);
            kb8Var.setPadding(kb8Var.getPaddingLeft(), bm.M(16.0f), kb8Var.getPaddingRight(), kb8Var.getPaddingBottom());
        } else {
            this.o0 = bm.M(230.0f) + bm.m;
            ((ViewGroup.MarginLayoutParams) kb8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
