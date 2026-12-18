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
public final class jj8 extends FrameLayout {
    public static final int u0 = 0;
    public ij8 H;
    public final pj8 I;
    public View J;
    public boolean K;
    public boolean L;
    public TL_stars.TL_starGiftUnique M;
    public ys9 N;
    public TL_stars.StarGift O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final oj8 a;
    public final int a0;
    public final aj8 b;
    public int b0;
    public final tg5 c;
    public int c0;
    public final cj8 d;
    public int d0;
    public final bb4 e;
    public int e0;
    public mj8 f;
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
    public gj8 s0;
    public final qj8 t0;
    public final ej8 w;
    public final View x;
    public final View y;

    public jj8(qj8 qj8Var, Context context, final int i) {
        super(context);
        int i2;
        this.t0 = qj8Var;
        this.e = new bb4((byte) 19, false);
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
        f6c resourceProvider = qj8Var.getResourceProvider();
        jn0 jn0Var = qj8Var.K;
        aj8 aj8Var = new aj8(this, context2, resourceProvider, i);
        this.b = aj8Var;
        aj8Var.setClipToPadding(false);
        aj8Var.setSections(true);
        ((pg3) aj8Var.getItemAnimator()).m = false;
        getContext();
        tg5 tg5Var = new tg5(3);
        this.c = tg5Var;
        tg5Var.O = new ws0(this, (byte) 12);
        aj8Var.i(new ls(this, (byte) 10));
        aj8Var.setLayoutManager(tg5Var);
        cj8 cj8Var = new cj8(this, context, i);
        this.d = cj8Var;
        aj8Var.setAdapter(cj8Var);
        aj8Var.setOnItemClickListener(new pm9() {
            @Override
            public final void d(int i3, View view) {
                oj8 oj8Var;
                jj8 jj8Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                jj8 jj8Var2 = jj8.this;
                qj8 qj8Var2 = jj8Var2.t0;
                ArrayList arrayList = jj8Var2.p0;
                if (view instanceof ij8) {
                    ij8 ij8Var = (ij8) view;
                    boolean z = jj8Var2.q0;
                    if (jj8Var2.s0 == null) {
                        pm pmVar = ij8Var.c;
                        zha[] zhaVarArr = new zha[1];
                        Point point = cm.q;
                        int min = (int) Math.min(cm.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(cm.M(324.0f), point.x * 0.95f);
                        if (pmVar != null) {
                            pmVar.f();
                            ij8Var.c();
                            Rect rect = cm.Q;
                            rect.set(pmVar.getBounds());
                            if (z) {
                                i5 = (cm.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(ij8Var.getHeight() - rect.centerY())) - cm.M(16.0f);
                            }
                            i4 = cm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = jj8Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        f6c resourceProvider2 = qj8Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        fj8 fj8Var = new fj8(jj8Var2, qj8Var2, context3, valueOf2, i6, resourceProvider2, i7, ij8Var.a(), ij8Var, zhaVarArr);
                        fj8Var.k1 = true;
                        long j = jj8Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        fj8Var.setSelected(valueOf);
                        fj8Var.setSaveState(3);
                        fj8Var.x(pmVar, ij8Var);
                        gj8 gj8Var = new gj8(jj8Var2, fj8Var);
                        jj8Var2.s0 = gj8Var;
                        zhaVarArr[0] = gj8Var;
                        if (on6.a0) {
                            i9 = 3;
                        }
                        gj8Var.showAsDropDown(ij8Var, 0, i10, i9 | 48);
                        zhaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = jj8Var2.c0;
                boolean z2 = i;
                if (i3 == i11) {
                    jj8Var2.h = -1;
                    jj8Var2.n = 0L;
                    jj8Var2.r = null;
                    jj8Var2.s = null;
                    jj8Var2.M = null;
                    jj8Var2.i();
                    if (!z2) {
                        qj8Var2.h.i();
                    }
                    ij8 ij8Var2 = jj8Var2.H;
                    if (ij8Var2 != null) {
                        ij8Var2.b(true);
                    }
                    jj8Var2.j(true);
                    jj8Var2.f(true);
                    jj8 jj8Var3 = qj8Var2.n;
                    if (jj8Var3 != null && (oj8Var = jj8Var3.a) != null && (jj8Var = qj8Var2.h) != null) {
                        oj8Var.a(jj8Var.h);
                        return;
                    }
                    return;
                }
                int i12 = jj8Var2.f0;
                if (i3 >= i12 && i3 < jj8Var2.g0) {
                    int i13 = i3 - i12;
                    if (jj8Var2.O == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                            if (z2) {
                                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                                    jj8Var2.n = 0L;
                                    jj8Var2.h = -1;
                                    jj8Var2.M = null;
                                    jj8Var2.r = null;
                                    jj8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                                } else {
                                    return;
                                }
                            } else {
                                jj8Var2.n = 0L;
                                jj8Var2.h = -1;
                                jj8Var2.M = null;
                                jj8Var2.r = ep7.p0(tL_starGiftUnique);
                                jj8Var2.s = null;
                            }
                            jj8Var2.j(true);
                            jj8Var2.i();
                            jj8Var2.f(true);
                            ij8 ij8Var3 = jj8Var2.H;
                            if (ij8Var3 != null) {
                                ij8Var3.b(true);
                            }
                        }
                    } else if (jj8Var2.N != null && i13 >= 0 && i13 < arrayList.size()) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i13);
                        if (z2) {
                            TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                            if (peerColor2 instanceof TLRPC.TL_peerColorCollectible) {
                                jj8Var2.n = 0L;
                                jj8Var2.h = -1;
                                jj8Var2.r = null;
                                jj8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                            } else {
                                return;
                            }
                        } else {
                            jj8Var2.n = 0L;
                            jj8Var2.h = -1;
                            jj8Var2.r = ep7.p0(tL_starGiftUnique2);
                            jj8Var2.s = null;
                        }
                        jj8Var2.M = tL_starGiftUnique2;
                        jj8Var2.j(true);
                        jj8Var2.i();
                        jj8Var2.f(true);
                        ij8 ij8Var4 = jj8Var2.H;
                        if (ij8Var4 != null) {
                            ij8Var4.b(true);
                        }
                    }
                }
            }
        });
        aj8Var.l(new dj8(this, i));
        addView(aj8Var, zdf.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new mq2(2131232256, 0), 0, 1, 33);
        if (qj8Var.a) {
            i2 = 2131752403;
        } else {
            i2 = 2131743277;
        }
        String M0 = on6.M0(i2, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = on6.M0(2131743276, null);
        f(false);
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        aj8Var.setItemAnimator(pg3Var);
        View view = new View(getContext());
        this.x = view;
        rn0 rn0Var = new rn0(jn0Var.c(view, null, false));
        rn0Var.b(-cm.M(24.0f), true);
        rn0Var.K = 220;
        view.setBackground(rn0Var);
        addView(view, zdf.e(-1, 72, 55));
        if (i == 0) {
            this.a = new oj8(qj8.G0(qj8Var), 0L, qj8.i0(qj8Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            rn0 rn0Var2 = new rn0(jn0Var.c(view2, null, false));
            rn0Var2.b(-cm.M(16.0f), false);
            view2.setBackground(rn0Var2);
            addView(view2, zdf.e(-1, 16, 55));
            ej8 ej8Var = new ej8(getContext(), qj8.j0(qj8Var), 3, 0L, qj8.k0(qj8Var));
            this.w = ej8Var;
            ej8Var.setImportantForAccessibility(4);
            ej8Var.y = qj8Var;
            ej8Var.setClipToOutline(true);
            tj tjVar = t2d.a;
            ej8Var.setOutlineProvider(new r2d(0, cm.M(16.0f)));
            addView(ej8Var, zdf.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        pj8 pj8Var = new pj8(getContext(), qj8.l0(qj8Var));
        this.I = pj8Var;
        hn0 c = qj8Var.I.c(pj8Var, null, false);
        nn0 nn0Var = new nn0(qj8.m0(qj8Var));
        nn0Var.e = new xz((byte) 21);
        nn0Var.d(0, 0);
        nn0Var.c(0, 0);
        nn0Var.b(0, 0);
        c.q(nn0Var);
        c.s(cm.M(18.0f));
        c.W.e = true;
        pj8Var.L = c;
        pj8Var.K = c;
        pj8Var.J = new zi8(this, (byte) 0);
        pj8Var.setVisibility(4);
        addView(pj8Var, zdf.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, zdf.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj8.a():boolean");
    }

    public final boolean b() {
        aj8 aj8Var = this.b;
        if (aj8Var != null) {
            for (int i = 0; i < aj8Var.getChildCount(); i++) {
                if (aj8Var.getChildAt(i) instanceof js4) {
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
        qj8 qj8Var = this.t0;
        if (!z) {
            TLRPC.User f = qj8Var.getUserConfig().f();
            this.h = muc.n(f);
            this.n = muc.o(f);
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
            TLRPC.User f2 = qj8Var.getUserConfig().f();
            this.h = muc.f(f2);
            this.n = muc.g(f2);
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
        aj8 aj8Var = this.b;
        if (z) {
            aj8Var.I0();
        }
        d();
        if (z && (i = this.l0) >= 0) {
            this.c.g1(i, this.t0.f);
            aj8Var.post(new zi8(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.M;
        qj8 qj8Var = this.t0;
        bb4 bb4Var = this.e;
        if (tL_starGiftUnique != null) {
            jk resellAmount = tL_starGiftUnique.getResellAmount(kk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                bb4Var.b = fhb.B1(fhb.d1(on6.a0(null, null, 2131745749, tL_starGiftUnique.getResellAmount(kk.b).d()), true), true);
                bb4Var.c = fhb.b1(on6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                bb4Var.b = fhb.b1(on6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                bb4Var.c = null;
            }
        } else {
            if (!qj8Var.getUserConfig().p() && !qj8Var.a) {
                obj = this.R;
            } else if (this.r != null) {
                obj = this.T;
            } else {
                obj = this.S;
            }
            bb4Var.b = obj;
            bb4Var.c = null;
        }
        if (qj8Var.N0() == this) {
            qj8Var.V = this;
            qj8Var.U.i((CharSequence) bb4Var.b, z, true);
            qj8Var.U.g((SpannableStringBuilder) bb4Var.c, z);
        }
    }

    public final void g() {
        f71 f71Var = this.t0.U;
        if (f71Var != null) {
            f71Var.updateColors();
        }
        ej8 ej8Var = this.w;
        if (ej8Var != null) {
            ej8Var.invalidate();
        }
        j(true);
        cm.e0(this.b, new hi7(this, (byte) 10));
        pj8 pj8Var = this.I;
        if (pj8Var != null) {
            l(pj8Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.t0.f;
        float f = 0.0f;
        View view = this.x;
        pj8 pj8Var = this.I;
        if (pj8Var != null && (i = this.l0) >= 0) {
            tg5 tg5Var = this.c;
            this.J = tg5Var.m(i);
            aj8 aj8Var = this.b;
            int paddingTop = aj8Var.getPaddingTop() + i2;
            int K0 = tg5Var.K0();
            View view2 = this.J;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.L = z;
                this.K = !z;
                pj8Var.setVisibility(0);
                pj8Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + aj8Var.getTop()) - pj8Var.getTop());
            } else if (K0 != -1 && K0 > this.l0) {
                this.L = true;
                this.K = false;
                pj8Var.setVisibility(0);
                pj8Var.setTranslationY((aj8Var.getTop() + paddingTop) - pj8Var.getTop());
            } else {
                this.L = false;
                this.K = false;
                pj8Var.setVisibility(0);
                pj8Var.setTranslationY((cm.M(1.0f) + getHeight()) - pj8Var.getTop());
            }
            boolean z2 = this.K;
            if (pj8Var.M != z2) {
                pj8Var.M = z2;
                pj8Var.invalidate();
            }
            if (this.L) {
                f = cm.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            aj8Var.invalidate();
            invalidate();
            return;
        }
        this.K = false;
        this.L = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (pj8Var != null) {
            pj8Var.setVisibility(4);
            boolean z3 = this.K;
            if (pj8Var.M != z3) {
                pj8Var.M = z3;
                pj8Var.invalidate();
            }
        }
    }

    public final void i() {
        ug7 messageObject;
        ej8 ej8Var = this.w;
        if (ej8Var != null) {
            bf2[] cells = ej8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                bf2 bf2Var = cells[i];
                if (bf2Var != null && (messageObject = bf2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    mj8 mj8Var = this.f;
                    if (mj8Var != null) {
                        messageObject.e1 = mj8Var.getColorId();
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
        qj8 qj8Var;
        ti8 ti8Var;
        mj8 mj8Var = this.f;
        if (mj8Var != null) {
            mj8Var.a(this.h, z);
        }
        oj8 oj8Var = this.a;
        if (oj8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                oj8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                oj8Var.c(uo7.a(this.r), z);
                oj8Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (gl3.z()) {
                    oj8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = ep7.s1(ztc.w0).X1(0L);
                    if (X1 != null) {
                        j = gl3.f(X1.emoji_status);
                    }
                    oj8Var.e(j, gl3.z(), z);
                }
                oj8Var.b(this.h, z);
                oj8Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.q0;
        if (!z4 && (ti8Var = (qj8Var = this.t0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                ti8Var.c(uo7.a(tL_emojiStatusCollectible2), z);
            } else {
                ti8Var.b(qj8.y0(qj8Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.c0;
            k();
            int i2 = this.c0;
            cj8 cj8Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    cj8Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                cj8Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            aj8 aj8Var = this.b;
            if (i3 < aj8Var.getChildCount()) {
                View childAt = aj8Var.getChildAt(i3);
                if (childAt instanceof xi8) {
                    xi8 xi8Var = (xi8) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                    if ((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == xi8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == xi8Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    xi8Var.b(z3, true);
                } else if (childAt instanceof o75) {
                    o75 o75Var = (o75) childAt;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                    if ((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == o75Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == o75Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    o75Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        reb rebVar;
        qj8 qj8Var = this.t0;
        reb rebVar2 = qj8Var.b;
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
            rebVar = qj8Var.c;
        } else {
            rebVar = rebVar2;
        }
        if ((!z || z) && rebVar != null) {
            ArrayList arrayList2 = rebVar.l;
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
                if (!rebVar2.i && rebVar2.j) {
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
                    rebVar.a();
                }
            } else if (this.N != null) {
                long e = ztc.h(qj8.x0(qj8Var)).e();
                for (int i9 = 0; i9 < this.N.e.size(); i9++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.N.e.get(i9);
                    if (gl3.n(tL_starGiftUnique.owner_id) != e && gl3.n(tL_starGiftUnique.host_id) != e) {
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
                ys9 ys9Var = this.N;
                if (ys9Var.z || !ys9Var.A) {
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
        pj8 pj8Var = this.I;
        if (pj8Var != null) {
            pj8Var.post(new zi8(this, (byte) 1));
        }
    }

    public final void l(pj8 pj8Var) {
        int i;
        int i2 = j6c.X5;
        qj8 qj8Var = this.t0;
        int themedColor = qj8Var.getThemedColor(i2);
        qj8Var.getThemedColor(j6c.U6);
        int themedColor2 = qj8Var.getThemedColor(j6c.t6);
        int themedColor3 = qj8Var.getThemedColor(j6c.A6);
        pj8Var.w.setColor(themedColor);
        pj8Var.y = j6c.p1(0.06f, themedColor3);
        pj8Var.H = themedColor2;
        pj8Var.I = themedColor3;
        ev evVar = pj8Var.a;
        for (int i3 = 0; i3 < evVar.getChildCount(); i3++) {
            View childAt = evVar.getChildAt(i3);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (U == pj8Var.d) {
                    i = pj8Var.I;
                } else {
                    i = pj8Var.H;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        evVar.invalidate();
        pj8Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        aj8 aj8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            ej8 ej8Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + ej8Var.getMeasuredHeight() + cm.m;
            ((ViewGroup.MarginLayoutParams) ej8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cm.m;
            ((ViewGroup.MarginLayoutParams) aj8Var.getLayoutParams()).topMargin = this.r0 - cm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - cm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - cm.M(16.0f);
            aj8Var.setPadding(aj8Var.getPaddingLeft(), cm.M(16.0f), aj8Var.getPaddingRight(), aj8Var.getPaddingBottom());
        } else {
            this.r0 = cm.M(230.0f) + cm.m;
            ((ViewGroup.MarginLayoutParams) aj8Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - cm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
