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
import org.telegram.ui.ActionBar.a;
public final class o98 extends FrameLayout {
    public static final int u0 = 0;
    public n98 H;
    public final v98 I;
    public View J;
    public boolean K;
    public boolean L;
    public nxc M;
    public kh9 N;
    public fwc O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final t98 a;
    public final int a0;
    public final m30 b;
    public int b0;
    public final va5 c;
    public int c0;
    public final i98 d;
    public int d0;
    public final nw3 e;
    public int e0;
    public r98 f;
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
    public twb r;
    public int r0;
    public gnc s;
    public l98 s0;
    public final w98 t0;
    public final j98 w;
    public final View x;
    public final View y;

    public o98(w98 w98Var, Context context, final int i) {
        super(context);
        int i2;
        this.t0 = w98Var;
        this.e = new nw3((byte) 26);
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
        wue resourceProvider = w98Var.getResourceProvider();
        en0 en0Var = w98Var.K;
        m30 m30Var = new m30(this, context2, resourceProvider, i);
        this.b = m30Var;
        m30Var.setClipToPadding(false);
        m30Var.setSections(true);
        ((ad3) m30Var.getItemAnimator()).m = false;
        getContext();
        va5 va5Var = new va5(3);
        this.c = va5Var;
        va5Var.O = new rv(this, (byte) 15);
        m30Var.i(new ys(this, (byte) 13));
        m30Var.setLayoutManager(va5Var);
        i98 i98Var = new i98(this, context, i);
        this.d = i98Var;
        m30Var.setAdapter(i98Var);
        m30Var.setOnItemClickListener(new fb9() {
            @Override
            public final void f(int i3, View view) {
                t98 t98Var;
                o98 o98Var;
                int i4;
                int i5;
                int i6;
                int i7;
                Long valueOf;
                o98 o98Var2 = o98.this;
                w98 w98Var2 = o98Var2.t0;
                ArrayList arrayList = o98Var2.p0;
                if (view instanceof n98) {
                    n98 n98Var = (n98) view;
                    boolean z = o98Var2.q0;
                    if (o98Var2.s0 == null) {
                        cn cnVar = n98Var.c;
                        h5a[] h5aVarArr = new h5a[1];
                        Point point = pm.q;
                        int min = (int) Math.min(pm.M(330.0f), point.y * 0.75f);
                        int min2 = (int) Math.min(pm.M(324.0f), point.x * 0.95f);
                        if (cnVar != null) {
                            cnVar.f();
                            n98Var.c();
                            Rect rect = pm.Q;
                            rect.set(cnVar.getBounds());
                            if (z) {
                                i5 = (pm.M(12.0f) + (-rect.centerY())) - min;
                            } else {
                                i5 = (-(n98Var.getHeight() - rect.centerY())) - pm.M(16.0f);
                            }
                            i4 = pm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i8 = i4;
                        Context context3 = o98Var2.getContext();
                        Integer valueOf2 = Integer.valueOf(i8);
                        int i9 = 5;
                        if (z) {
                            i6 = 5;
                        } else {
                            i6 = 7;
                        }
                        wue resourceProvider2 = w98Var2.getResourceProvider();
                        if (z) {
                            i7 = 24;
                        } else {
                            i7 = 16;
                        }
                        int i10 = i5;
                        k98 k98Var = new k98(o98Var2, w98Var2, context3, valueOf2, i6, resourceProvider2, i7, n98Var.a(), n98Var, h5aVarArr);
                        k98Var.k1 = true;
                        long j = o98Var2.n;
                        if (j == 0) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(j);
                        }
                        k98Var.setSelected(valueOf);
                        k98Var.setSaveState(3);
                        k98Var.x(cnVar, n98Var);
                        l98 l98Var = new l98(o98Var2, k98Var);
                        o98Var2.s0 = l98Var;
                        h5aVarArr[0] = l98Var;
                        if (rf6.a0) {
                            i9 = 3;
                        }
                        l98Var.showAsDropDown(n98Var, 0, i10, i9 | 48);
                        h5aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i11 = o98Var2.c0;
                boolean z2 = i;
                if (i3 == i11) {
                    o98Var2.h = -1;
                    o98Var2.n = 0L;
                    o98Var2.r = null;
                    o98Var2.s = null;
                    o98Var2.M = null;
                    o98Var2.i();
                    if (!z2) {
                        w98Var2.h.i();
                    }
                    n98 n98Var2 = o98Var2.H;
                    if (n98Var2 != null) {
                        n98Var2.b(true);
                    }
                    o98Var2.j(true);
                    o98Var2.f(true);
                    o98 o98Var3 = w98Var2.n;
                    if (o98Var3 != null && (t98Var = o98Var3.a) != null && (o98Var = w98Var2.h) != null) {
                        t98Var.a(o98Var.h);
                        return;
                    }
                    return;
                }
                int i12 = o98Var2.f0;
                if (i3 >= i12 && i3 < o98Var2.g0) {
                    int i13 = i3 - i12;
                    if (o98Var2.O == null) {
                        if (i13 >= 0 && i13 < arrayList.size()) {
                            nxc nxcVar = (nxc) arrayList.get(i13);
                            if (z2) {
                                dnc dncVar = nxcVar.peer_color;
                                if (dncVar instanceof gnc) {
                                    o98Var2.n = 0L;
                                    o98Var2.h = -1;
                                    o98Var2.M = null;
                                    o98Var2.r = null;
                                    o98Var2.s = (gnc) dncVar;
                                } else {
                                    return;
                                }
                            } else {
                                o98Var2.n = 0L;
                                o98Var2.h = -1;
                                o98Var2.M = null;
                                o98Var2.r = gg7.q0(nxcVar);
                                o98Var2.s = null;
                            }
                            o98Var2.j(true);
                            o98Var2.i();
                            o98Var2.f(true);
                            n98 n98Var3 = o98Var2.H;
                            if (n98Var3 != null) {
                                n98Var3.b(true);
                            }
                        }
                    } else if (o98Var2.N != null && i13 >= 0 && i13 < arrayList.size()) {
                        nxc nxcVar2 = (nxc) arrayList.get(i13);
                        if (z2) {
                            dnc dncVar2 = nxcVar2.peer_color;
                            if (dncVar2 instanceof gnc) {
                                o98Var2.n = 0L;
                                o98Var2.h = -1;
                                o98Var2.r = null;
                                o98Var2.s = (gnc) dncVar2;
                            } else {
                                return;
                            }
                        } else {
                            o98Var2.n = 0L;
                            o98Var2.h = -1;
                            o98Var2.r = gg7.q0(nxcVar2);
                            o98Var2.s = null;
                        }
                        o98Var2.M = nxcVar2;
                        o98Var2.j(true);
                        o98Var2.i();
                        o98Var2.f(true);
                        n98 n98Var4 = o98Var2.H;
                        if (n98Var4 != null) {
                            n98Var4.b(true);
                        }
                    }
                }
            }
        });
        m30Var.l(new da1(this, i));
        addView(m30Var, g2i.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new fn2(2131232257, 0), 0, 1, 33);
        if (w98Var.a) {
            i2 = 2131752368;
        } else {
            i2 = 2131743168;
        }
        String M0 = rf6.M0(i2, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = rf6.M0(2131743167, null);
        f(false);
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        m30Var.setItemAnimator(ad3Var);
        View view = new View(getContext());
        this.x = view;
        ln0 ln0Var = new ln0(en0Var.c(view, null, false));
        ln0Var.b(-pm.M(24.0f), true);
        ln0Var.K = 220;
        view.setBackground(ln0Var);
        addView(view, g2i.e(-1, 72, 55));
        if (i == 0) {
            this.a = new t98(w98.F0(w98Var), 0L, w98.i0(w98Var), getContext());
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            ln0 ln0Var2 = new ln0(en0Var.c(view2, null, false));
            ln0Var2.b(-pm.M(16.0f), false);
            view2.setBackground(ln0Var2);
            addView(view2, g2i.e(-1, 16, 55));
            j98 j98Var = new j98(getContext(), w98.j0(w98Var), 3, 0L, w98.k0(w98Var));
            this.w = j98Var;
            j98Var.setImportantForAccessibility(4);
            j98Var.y = w98Var;
            j98Var.setClipToOutline(true);
            jk jkVar = yqf.a;
            j98Var.setOutlineProvider(new wqf(0, pm.M(16.0f)));
            addView(j98Var, g2i.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        v98 v98Var = new v98(getContext(), w98.l0(w98Var));
        this.I = v98Var;
        cn0 c = w98Var.I.c(v98Var, null, false);
        hn0 hn0Var = new hn0(w98.m0(w98Var));
        hn0Var.e = new fz((byte) 22);
        hn0Var.f(0, 0);
        hn0Var.e(0, 0);
        hn0Var.d(0, 0);
        c.q(hn0Var);
        c.s(pm.M(18.0f));
        c.V.e = true;
        v98Var.L = c;
        v98Var.K = c;
        v98Var.J = new g98(this, (byte) 0);
        v98Var.setVisibility(4);
        addView(v98Var, g2i.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, g2i.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o98.a():boolean");
    }

    public final boolean b() {
        m30 m30Var = this.b;
        if (m30Var != null) {
            for (int i = 0; i < m30Var.getChildCount(); i++) {
                if (m30Var.getChildAt(i) instanceof zm4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c() {
        gnc gncVar;
        twb twbVar;
        twb twbVar2 = null;
        boolean z = this.q0;
        w98 w98Var = this.t0;
        if (!z) {
            s8d f = w98Var.getUserConfig().f();
            this.h = iif.n(f);
            this.n = iif.o(f);
            if (f != null) {
                rwb rwbVar = f.emoji_status;
                if (rwbVar instanceof twb) {
                    twbVar = (twb) rwbVar;
                    this.r = twbVar;
                    this.s = null;
                    twb twbVar3 = twbVar;
                    gncVar = null;
                    twbVar2 = twbVar3;
                }
            }
            twbVar = null;
            this.r = twbVar;
            this.s = null;
            twb twbVar32 = twbVar;
            gncVar = null;
            twbVar2 = twbVar32;
        } else {
            s8d f2 = w98Var.getUserConfig().f();
            this.h = iif.f(f2);
            this.n = iif.g(f2);
            this.r = null;
            if (f2 != null) {
                dnc dncVar = f2.color;
                if (dncVar instanceof gnc) {
                    gncVar = (gnc) dncVar;
                    this.s = gncVar;
                }
            }
            gncVar = null;
            this.s = gncVar;
        }
        if (twbVar2 == null && gncVar == null) {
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
        m30 m30Var = this.b;
        if (z) {
            m30Var.I0();
        }
        d();
        if (z && (i = this.l0) >= 0) {
            this.c.g1(i, this.t0.f);
            m30Var.post(new g98(this, (byte) 1));
        }
    }

    public final void f(boolean z) {
        Object obj;
        nxc nxcVar = this.M;
        w98 w98Var = this.t0;
        nw3 nw3Var = this.e;
        if (nxcVar != null) {
            wk c = roe.c(nxcVar, xk.a);
            if (nxcVar.resale_ton_only) {
                nw3Var.b = n2b.B1(n2b.e1(rf6.a0(null, null, 2131745674, roe.c(nxcVar, xk.b).d()), true), true);
                nw3Var.c = n2b.c1(rf6.H(',', "ResellGiftBuyEq", (int) c.a()));
            } else {
                nw3Var.b = n2b.c1(rf6.H(',', "ResellGiftBuy", (int) c.a()));
                nw3Var.c = null;
            }
        } else {
            if (!w98Var.getUserConfig().p() && !w98Var.a) {
                obj = this.R;
            } else if (this.r != null) {
                obj = this.T;
            } else {
                obj = this.S;
            }
            nw3Var.b = obj;
            nw3Var.c = null;
        }
        if (w98Var.N0() == this) {
            w98Var.V = this;
            w98Var.U.i((CharSequence) nw3Var.b, z, true);
            w98Var.U.g((SpannableStringBuilder) nw3Var.c, z);
        }
    }

    public final void g() {
        k61 k61Var = this.t0.U;
        if (k61Var != null) {
            k61Var.updateColors();
        }
        j98 j98Var = this.w;
        if (j98Var != null) {
            j98Var.invalidate();
        }
        j(true);
        pm.e0(this.b, new i87(this, (byte) 11));
        v98 v98Var = this.I;
        if (v98Var != null) {
            l(v98Var);
        }
    }

    public final void h() {
        int i;
        boolean z;
        int i2 = this.t0.f;
        float f = 0.0f;
        View view = this.x;
        v98 v98Var = this.I;
        if (v98Var != null && (i = this.l0) >= 0) {
            va5 va5Var = this.c;
            this.J = va5Var.m(i);
            m30 m30Var = this.b;
            int paddingTop = m30Var.getPaddingTop() + i2;
            int K0 = va5Var.K0();
            View view2 = this.J;
            if (view2 != null) {
                if (view2.getTop() <= paddingTop) {
                    z = true;
                } else {
                    z = false;
                }
                this.L = z;
                this.K = !z;
                v98Var.setVisibility(0);
                v98Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + m30Var.getTop()) - v98Var.getTop());
            } else if (K0 != -1 && K0 > this.l0) {
                this.L = true;
                this.K = false;
                v98Var.setVisibility(0);
                v98Var.setTranslationY((m30Var.getTop() + paddingTop) - v98Var.getTop());
            } else {
                this.L = false;
                this.K = false;
                v98Var.setVisibility(0);
                v98Var.setTranslationY((pm.M(1.0f) + getHeight()) - v98Var.getTop());
            }
            boolean z2 = this.K;
            if (v98Var.M != z2) {
                v98Var.M = z2;
                v98Var.invalidate();
            }
            if (this.L) {
                f = pm.M(36.0f) + i2;
            }
            view.setTranslationY(f);
            m30Var.invalidate();
            invalidate();
            return;
        }
        this.K = false;
        this.L = false;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (v98Var != null) {
            v98Var.setVisibility(4);
            boolean z3 = this.K;
            if (v98Var.M != z3) {
                v98Var.M = z3;
                v98Var.invalidate();
            }
        }
    }

    public final void i() {
        z77 messageObject;
        j98 j98Var = this.w;
        if (j98Var != null) {
            hc2[] cells = j98Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                hc2 hc2Var = cells[i];
                if (hc2Var != null && (messageObject = hc2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    r98 r98Var = this.f;
                    if (r98Var != null) {
                        messageObject.e1 = r98Var.getColorId();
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
        gnc gncVar;
        boolean z2;
        gnc gncVar2;
        boolean z3;
        w98 w98Var;
        a98 a98Var;
        r98 r98Var = this.f;
        if (r98Var != null) {
            r98Var.a(this.h, z);
        }
        t98 t98Var = this.a;
        if (t98Var != null) {
            twb twbVar = this.r;
            if (twbVar != null) {
                t98Var.e(twbVar.document_id, true, z);
                t98Var.c(wf7.a(this.r), z);
                t98Var.d(this.r.pattern_document_id, true, z);
            } else {
                long j = 0;
                if (nth.z()) {
                    t98Var.e(0L, false, z);
                } else {
                    s8d b2 = gg7.w1(zhf.w0).b2(0L);
                    if (b2 != null) {
                        j = nth.f(b2.emoji_status);
                    }
                    t98Var.e(j, nth.z(), z);
                }
                t98Var.b(this.h, z);
                t98Var.d(this.n, false, z);
            }
        }
        boolean z4 = this.q0;
        if (!z4 && (a98Var = (w98Var = this.t0).e) != null) {
            twb twbVar2 = this.r;
            if (twbVar2 != null) {
                a98Var.c(wf7.a(twbVar2), z);
            } else {
                a98Var.b(w98.y0(w98Var), this.h, z);
            }
        }
        if (!z4) {
            int i = this.c0;
            k();
            int i2 = this.c0;
            i98 i98Var = this.d;
            if (i >= 0) {
                if (i2 < 0) {
                    i98Var.q(i, 2);
                }
            } else if (i2 >= 0) {
                i98Var.p(i2, 2);
            }
        }
        int i3 = 0;
        while (true) {
            m30 m30Var = this.b;
            if (i3 < m30Var.getChildCount()) {
                View childAt = m30Var.getChildAt(i3);
                if (childAt instanceof e98) {
                    e98 e98Var = (e98) childAt;
                    twb twbVar3 = this.r;
                    if ((twbVar3 != null && twbVar3.collectible_id == e98Var.getGiftId()) || ((gncVar2 = this.s) != null && gncVar2.collectible_id == e98Var.getGiftId())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    e98Var.b(z3, true);
                } else if (childAt instanceof x15) {
                    x15 x15Var = (x15) childAt;
                    twb twbVar4 = this.r;
                    if ((twbVar4 != null && twbVar4.collectible_id == x15Var.getGiftId()) || ((gncVar = this.s) != null && gncVar.collectible_id == x15Var.getGiftId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    x15Var.f(z2, true);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        int i;
        c0b c0bVar;
        w98 w98Var = this.t0;
        c0b c0bVar2 = w98Var.b;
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
            c0bVar = w98Var.c;
        } else {
            c0bVar = c0bVar2;
        }
        if ((!z || z) && c0bVar != null) {
            ArrayList arrayList2 = c0bVar.l;
            this.o0 = i + 1;
            this.l0 = i;
            if (this.O == null) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    fwc fwcVar = ((etc) arrayList2.get(i3)).gift;
                    if (fwcVar instanceof nxc) {
                        arrayList.add((nxc) fwcVar);
                    }
                }
                int i4 = this.o0;
                this.f0 = i4;
                this.o0 = arrayList.size() + i4;
                int size = arrayList.size() + this.j0;
                this.j0 = size;
                int i5 = this.o0;
                this.g0 = i5;
                if (!c0bVar2.i && c0bVar2.j) {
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
                    c0bVar.a();
                }
            } else if (this.N != null) {
                long e = zhf.h(w98.x0(w98Var)).e();
                for (int i9 = 0; i9 < this.N.e.size(); i9++) {
                    nxc nxcVar = (nxc) this.N.e.get(i9);
                    if (nth.n(nxcVar.owner_id) != e && nth.n(nxcVar.host_id) != e) {
                        arrayList.add(nxcVar);
                    }
                }
                int i10 = this.o0;
                this.f0 = i10;
                this.o0 = arrayList.size() + i10;
                int size2 = arrayList.size() + this.j0;
                this.j0 = size2;
                int i11 = this.o0;
                this.g0 = i11;
                kh9 kh9Var = this.N;
                if (kh9Var.A || !kh9Var.B) {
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
        v98 v98Var = this.I;
        if (v98Var != null) {
            v98Var.post(new g98(this, (byte) 1));
        }
    }

    public final void l(v98 v98Var) {
        int i;
        int i2 = ave.X5;
        w98 w98Var = this.t0;
        int themedColor = w98Var.getThemedColor(i2);
        w98Var.getThemedColor(ave.U6);
        int themedColor2 = w98Var.getThemedColor(ave.t6);
        int themedColor3 = w98Var.getThemedColor(ave.A6);
        v98Var.w.setColor(themedColor);
        v98Var.y = ave.q1(0.06f, themedColor3);
        v98Var.H = themedColor2;
        v98Var.I = themedColor3;
        u98 u98Var = v98Var.a;
        for (int i3 = 0; i3 < u98Var.getChildCount(); i3++) {
            View childAt = u98Var.getChildAt(i3);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                if (U == v98Var.d) {
                    i = v98Var.I;
                } else {
                    i = v98Var.H;
                }
                textView.setTextColor(i);
                childAt.invalidate();
            }
        }
        u98Var.invalidate();
        v98Var.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        m30 m30Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            j98 j98Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + j98Var.getMeasuredHeight() + pm.m;
            ((ViewGroup.MarginLayoutParams) j98Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pm.m;
            ((ViewGroup.MarginLayoutParams) m30Var.getLayoutParams()).topMargin = this.r0 - pm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - pm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - pm.M(16.0f);
            m30Var.setPadding(m30Var.getPaddingLeft(), pm.M(16.0f), m30Var.getPaddingRight(), m30Var.getPaddingBottom());
        } else {
            this.r0 = pm.M(230.0f) + pm.m;
            ((ViewGroup.MarginLayoutParams) m30Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - pm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
