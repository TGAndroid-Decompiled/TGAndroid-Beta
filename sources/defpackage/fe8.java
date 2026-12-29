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
public final class fe8 extends FrameLayout {
    public static final int u0 = 0;
    public ee8 H;
    public final me8 I;
    public View J;
    public boolean K;
    public boolean L;
    public TL_stars.TL_starGiftUnique M;
    public xm9 N;
    public TL_stars.StarGift O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final ke8 a;
    public final int a0;
    public final wd8 b;
    public int b0;
    public final pd5 c;
    public int c0;
    public final yd8 d;
    public int d0;
    public final kf4 e;
    public int e0;
    public ie8 f;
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
    public ce8 s0;
    public final ne8 t0;
    public final ae8 w;
    public final View x;
    public final View y;

    public fe8(ne8 ne8Var, Context context, final int i) {
        super(context);
        int i2;
        this.t0 = ne8Var;
        this.e = new kf4((byte) 23);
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
        ule resourceProvider = ne8Var.getResourceProvider();
        kn0 kn0Var = ne8Var.K;
        wd8 wd8Var = new wd8(this, context2, resourceProvider, i);
        this.b = wd8Var;
        wd8Var.setClipToPadding(false);
        wd8Var.setSections(true);
        ((re3) wd8Var.getItemAnimator()).m = false;
        getContext();
        pd5 pd5Var = new pd5(3);
        this.c = pd5Var;
        pd5Var.O = new ts0(this, (byte) 13);
        wd8Var.i(new ws(this, (byte) 12));
        wd8Var.setLayoutManager(pd5Var);
        yd8 yd8Var = new yd8(this, context, i);
        this.d = yd8Var;
        wd8Var.setAdapter(yd8Var);
        wd8Var.setOnItemClickListener(new qg9() {
            @Override
            public final void f(int i3, View view) {
                ke8 ke8Var;
                fe8 fe8Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                fe8 fe8Var2 = fe8.this;
                ne8 ne8Var2 = fe8Var2.t0;
                ArrayList arrayList = fe8Var2.p0;
                if (view instanceof ee8) {
                    ee8 ee8Var = (ee8) view;
                    boolean z = fe8Var2.q0;
                    if (fe8Var2.s0 == null) {
                        an anVar = ee8Var.c;
                        hba[] hbaVarArr = new hba[1];
                        Point point = nm.q;
                        int min = (int) Math.min(nm.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(nm.M(324.0f), point.x * 0.95f);
                        if (anVar != null) {
                            anVar.f();
                            ee8Var.c();
                            Rect rect = nm.Q;
                            rect.set(anVar.getBounds());
                            if (z) {
                                i5 = (nm.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(ee8Var.getHeight() - rect.centerY())) - nm.M(16.0f);
                            }
                            i4 = nm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = fe8Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        ule resourceProvider2 = ne8Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        be8 be8Var = new be8(fe8Var2, ne8Var2, context3, valueOf2, i6, resourceProvider2, i7, ee8Var.a(), ee8Var, hbaVarArr);
                        be8Var.k1 = true;
                        long j = fe8Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        be8Var.setSelected(valueOf);
                        be8Var.setSaveState(3);
                        be8Var.x(anVar, ee8Var);
                        ce8 ce8Var = new ce8(fe8Var2, be8Var);
                        fe8Var2.s0 = ce8Var;
                        hbaVarArr[0] = ce8Var;
                        if (fj6.a0) {
                            i9 = 3;
                        }
                        ce8Var.showAsDropDown(ee8Var, 0, i10, i9 | 48);
                        hbaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = fe8Var2.c0;
                boolean z2 = i;
                if (i3 == i11) {
                    fe8Var2.h = -1;
                    fe8Var2.n = 0L;
                    fe8Var2.r = null;
                    fe8Var2.s = null;
                    fe8Var2.M = null;
                    fe8Var2.i();
                    if (!z2) {
                        ne8Var2.h.i();
                    }
                    ee8 ee8Var2 = fe8Var2.H;
                    if (ee8Var2 != null) {
                        ee8Var2.b(true);
                    }
                    fe8Var2.j(true);
                    fe8Var2.f(true);
                    fe8 fe8Var3 = ne8Var2.n;
                    if (fe8Var3 != null && (ke8Var = fe8Var3.a) != null && (fe8Var = ne8Var2.h) != null) {
                        ke8Var.a(fe8Var.h);
                        return;
                    }
                    return;
                }
                int i12 = fe8Var2.f0;
                if (i3 >= i12 && i3 < fe8Var2.g0) {
                    int i13 = i3 - i12;
                    if (fe8Var2.O == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    fe8Var2.n = 0L;
                                    fe8Var2.h = -1;
                                    fe8Var2.M = null;
                                    fe8Var2.r = null;
                                    fe8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                fe8Var2.n = 0L;
                                fe8Var2.h = -1;
                                fe8Var2.M = null;
                                fe8Var2.r = mk7.q0(tL_starGiftUnique);
                                fe8Var2.s = null;
                            }
                            fe8Var2.j(true);
                            fe8Var2.i();
                            fe8Var2.f(true);
                            ee8 ee8Var3 = fe8Var2.H;
                            if (ee8Var3 != null) {
                                ee8Var3.b(true);
                            }
                        }
                    } else if (fe8Var2.N != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                fe8Var2.n = 0L;
                                fe8Var2.h = -1;
                                fe8Var2.r = null;
                                fe8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            fe8Var2.n = 0L;
                            fe8Var2.h = -1;
                            fe8Var2.r = mk7.q0(tL_starGiftUnique2);
                            fe8Var2.s = null;
                        }
                        fe8Var2.M = tL_starGiftUnique2;
                        fe8Var2.j(true);
                        fe8Var2.i();
                        fe8Var2.f(true);
                        ee8 ee8Var4 = fe8Var2.H;
                        if (ee8Var4 != null) {
                            ee8Var4.b(true);
                        }
                    }
                }
            }
        });
        wd8Var.l(new zd8(this, i));
        addView(wd8Var, euh.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new to2(2131232257, 0), 0, 1, 33);
        if (ne8Var.a) {
            i2 = 2131752368;
        } else {
            i2 = 2131743170;
        }
        String M0 = fj6.M0(i2, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = fj6.M0(2131743169, null);
        f(false);
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        wd8Var.setItemAnimator(re3Var);
        View view = new View(getContext());
        this.x = view;
        rn0 rn0Var = new rn0(kn0Var.c(view, null, false));
        rn0Var.b(-nm.M(24.0f), true);
        rn0Var.K = 220;
        view.setBackground(rn0Var);
        addView(view, euh.e(-1, 72, 55));
        if (i == 0) {
            this.a = new ke8(ne8.G0(ne8Var), 0L, ne8.j0(ne8Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            rn0 rn0Var2 = new rn0(kn0Var.c(view2, null, false));
            rn0Var2.b(-nm.M(16.0f), false);
            view2.setBackground(rn0Var2);
            addView(view2, euh.e(-1, 16, 55));
            ae8 ae8Var = new ae8(getContext(), ne8.k0(ne8Var), 3, 0L, ne8.l0(ne8Var));
            this.w = ae8Var;
            ae8Var.setImportantForAccessibility(4);
            ae8Var.y = ne8Var;
            ae8Var.setClipToOutline(true);
            hk hkVar = uif.a;
            ae8Var.setOutlineProvider(new sif(0, nm.M(16.0f)));
            addView(ae8Var, euh.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        me8 me8Var = new me8(getContext(), ne8.m0(ne8Var));
        this.I = me8Var;
        in0 c = ne8Var.I.c(me8Var, null, false);
        nn0 nn0Var = new nn0(ne8.n0(ne8Var));
        nn0Var.e = new jz((byte) 22);
        nn0Var.f(0, 0);
        nn0Var.e(0, 0);
        nn0Var.d(0, 0);
        c.q(nn0Var);
        c.s(nm.M(18.0f));
        c.V.e = true;
        me8Var.L = c;
        me8Var.K = c;
        me8Var.J = new vd8(this, (byte) 0);
        me8Var.setVisibility(4);
        addView(me8Var, euh.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, euh.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe8.a():boolean");
    }

    public final boolean b() {
        wd8 wd8Var = this.b;
        if (wd8Var != null) {
            for (int i = 0; i < wd8Var.getChildCount(); i++) {
                if (wd8Var.getChildAt(i) instanceof lp4) {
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
        ne8 ne8Var = this.t0;
        if (!z) {
            k2d f = ne8Var.getUserConfig().f();
            this.h = faf.n(f);
            this.n = faf.o(f);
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
            k2d f2 = ne8Var.getUserConfig().f();
            this.h = faf.f(f2);
            this.n = faf.g(f2);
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
        wd8 wd8Var = this.b;
        if (z) {
            wd8Var.I0();
        }
        d();
        if (z && (i = this.l0) >= 0) {
            this.c.g1(i, this.t0.f);
            wd8Var.post(new vd8(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.M;
        ne8 ne8Var = this.t0;
        kf4 kf4Var = this.e;
        if (tL_starGiftUnique != null) {
            uk resellAmount = tL_starGiftUnique.getResellAmount(vk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                kf4Var.b = l9b.B1(l9b.d1(fj6.a0(null, null, 2131745674, tL_starGiftUnique.getResellAmount(vk.b).d()), true), true);
                kf4Var.c = l9b.b1(fj6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                kf4Var.b = l9b.b1(fj6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                kf4Var.c = null;
            }
        } else {
            if (!ne8Var.getUserConfig().p() && !ne8Var.a) {
                obj = this.R;
            } else if (this.r != null) {
                obj = this.T;
            } else {
                obj = this.S;
            }
            kf4Var.b = obj;
            kf4Var.c = null;
        }
        if (ne8Var.N0() == this) {
            ne8Var.V = this;
            ne8Var.U.i((CharSequence) kf4Var.b, z, true);
            ne8Var.U.g((SpannableStringBuilder) kf4Var.c, z);
        }
    }

    public final void g() {
        w61 w61Var = this.t0.U;
        if (w61Var != null) {
            w61Var.updateColors();
        }
        ae8 ae8Var = this.w;
        if (ae8Var != null) {
            ae8Var.invalidate();
        }
        j(true);
        nm.e0(this.b, new mc7(this, (byte) 11));
        me8 me8Var = this.I;
        if (me8Var != null) {
            l(me8Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.t0.f;
        float f = 0.0f;
        View view = this.x;
        me8 me8Var = this.I;
        if (me8Var != null && (i = this.l0) >= 0) {
            pd5 pd5Var = this.c;
            this.J = pd5Var.m(i);
            wd8 wd8Var = this.b;
            int paddingTop = wd8Var.getPaddingTop() + i2;
            int K0 = pd5Var.K0();
            View view2 = this.J;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.L = z;
                this.K = !z;
                me8Var.setVisibility(0);
                me8Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + wd8Var.getTop()) - me8Var.getTop());
            } else if (K0 != -1 && K0 > this.l0) {
                this.L = true;
                this.K = false;
                me8Var.setVisibility(0);
                me8Var.setTranslationY((wd8Var.getTop() + paddingTop) - me8Var.getTop());
            } else {
                this.L = false;
                this.K = false;
                me8Var.setVisibility(0);
                me8Var.setTranslationY((nm.M(1.0f) + getHeight()) - me8Var.getTop());
            }
            boolean z2 = this.K;
            if (me8Var.M != z2) {
                me8Var.M = z2;
                me8Var.invalidate();
            }
            if (this.L) {
                f = nm.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            wd8Var.invalidate();
            invalidate();
            return;
        }
        this.K = false;
        this.L = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (me8Var != null) {
            me8Var.setVisibility(4);
            boolean z3 = this.K;
            if (me8Var.M != z3) {
                me8Var.M = z3;
                me8Var.invalidate();
            }
        }
    }

    public final void i() {
        dc7 messageObject;
        ae8 ae8Var = this.w;
        if (ae8Var != null) {
            pd2[] cells = ae8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                pd2 pd2Var = cells[i];
                if (pd2Var != null && (messageObject = pd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    ie8 ie8Var = this.f;
                    if (ie8Var != null) {
                        messageObject.e1 = ie8Var.getColorId();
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
        ne8 ne8Var;
        pd8 pd8Var;
        ie8 ie8Var = this.f;
        if (ie8Var != null) {
            ie8Var.a(this.h, z);
        }
        ke8 ke8Var = this.a;
        if (ke8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                ke8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                ke8Var.c(ck7.a(this.r), z);
                ke8Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (gj3.z()) {
                    ke8Var.e(0L, false, z);
                } else {
                    k2d b2 = mk7.w1(t9f.w0).b2(0L);
                    if (b2 != null) {
                        j = gj3.f(b2.emoji_status);
                    }
                    ke8Var.e(j, gj3.z(), z);
                }
                ke8Var.b(this.h, z);
                ke8Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.q0;
        if (!z4 && (pd8Var = (ne8Var = this.t0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                pd8Var.c(ck7.a(tL_emojiStatusCollectible2), z);
            } else {
                pd8Var.b(ne8.z0(ne8Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.c0;
            k();
            int i2 = this.c0;
            yd8 yd8Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    yd8Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                yd8Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            wd8 wd8Var = this.b;
            if (i3 < wd8Var.getChildCount()) {
                View childAt = wd8Var.getChildAt(i3);
                if (childAt instanceof td8) {
                    td8 td8Var = (td8) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == td8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == td8Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    td8Var.b(z3, true);
                } else if (childAt instanceof q45) {
                    q45 q45Var = (q45) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == q45Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == q45Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    q45Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        y6b y6bVar;
        ne8 ne8Var = this.t0;
        y6b y6bVar2 = ne8Var.b;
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
            y6bVar = ne8Var.c;
        } else {
            y6bVar = y6bVar2;
        }
        if ((!z || z) && y6bVar != null) {
            ArrayList arrayList2 = y6bVar.l;
            this.o0 = i + 1;
            this.l0 = i;
            if (this.O == null) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    TL_stars.StarGift starGift = ((voc) arrayList2.get(i3)).gift;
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
                if (!y6bVar2.i && y6bVar2.j) {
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
                    y6bVar.a();
                }
            } else if (this.N != null) {
                long e = t9f.h(ne8.y0(ne8Var)).e();
                for (int i9 = 0; i9 < this.N.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.N.e.get(i9);
                    if (gj3.n(tL_starGiftUnique.owner_id) != e && gj3.n(tL_starGiftUnique.host_id) != e) {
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
                xm9 xm9Var = this.N;
                if (xm9Var.A || !xm9Var.B) {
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
                    this.N.r(false);
                }
            }
            int i14 = this.o0;
            i = i14 + 1;
            this.o0 = i;
            this.k0 = i14;
        }
        this.o0 = i + 1;
        this.b0 = i;
        me8 me8Var = this.I;
        if (me8Var != null) {
            me8Var.post(new vd8(this, (byte) 1));
        }
    }

    public final void l(me8 me8Var) {
        int i;
        int i2 = yle.X5;
        ne8 ne8Var = this.t0;
        int themedColor = ne8Var.getThemedColor(i2);
        ne8Var.getThemedColor(yle.U6);
        int themedColor2 = ne8Var.getThemedColor(yle.t6);
        int themedColor3 = ne8Var.getThemedColor(yle.A6);
        me8Var.w.setColor(themedColor);
        me8Var.y = yle.q1(0.06f, themedColor3);
        me8Var.H = themedColor2;
        me8Var.I = themedColor3;
        le8 le8Var = me8Var.a;
        for (int i3 = 0; i3 < le8Var.getChildCount(); i3++) {
            View childAt = le8Var.getChildAt(i3);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (U == me8Var.d) {
                    i = me8Var.I;
                } else {
                    i = me8Var.H;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        le8Var.invalidate();
        me8Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        wd8 wd8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            ae8 ae8Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + ae8Var.getMeasuredHeight() + nm.m;
            ((ViewGroup.MarginLayoutParams) ae8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + nm.m;
            ((ViewGroup.MarginLayoutParams) wd8Var.getLayoutParams()).topMargin = this.r0 - nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - nm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - nm.M(16.0f);
            wd8Var.setPadding(wd8Var.getPaddingLeft(), nm.M(16.0f), wd8Var.getPaddingRight(), wd8Var.getPaddingBottom());
        } else {
            this.r0 = nm.M(230.0f) + nm.m;
            ((ViewGroup.MarginLayoutParams) wd8Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - nm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
