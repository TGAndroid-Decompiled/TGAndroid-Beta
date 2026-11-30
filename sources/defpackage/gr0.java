package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class gr0 extends FrameLayout {
    public final u6b E;
    public final t8 F;
    public final d51 G;
    public final pw5 H;
    public boolean I;
    public boolean J;
    public final dr0 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public float Q;
    public float R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public final Rect W;
    public m9b a;
    public final vja a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final yq0 f;
    public final mdc h;
    public final lc3 n;
    public final sla r;
    public final ar0 s;
    public final br0 w;
    public final fr0 x;
    public final cr0 y;

    public gr0(vja vjaVar, Context context) {
        super(context);
        this.a0 = vjaVar;
        this.d = Utilities.j(qia.q1, 6, 2);
        this.e = Utilities.j(qia.q1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        mdc mdcVar = new mdc();
        this.h = mdcVar;
        mdcVar.O = new xq0(this, (byte) 1);
        mdcVar.x1(this.d);
        lc3 lc3Var = new lc3();
        this.n = lc3Var;
        lc3Var.n(280L);
        lc3Var.o(v43.h);
        lc3Var.m = false;
        yq0 yq0Var = new yq0(this, context);
        this.f = yq0Var;
        yq0Var.setScrollingTouchSlop(1);
        yq0Var.setPinnedSectionOffsetY(-hl.M(2.0f));
        yq0Var.setPadding(0, 0, 0, 0);
        yq0Var.setItemAnimator(null);
        yq0Var.setClipToPadding(false);
        yq0Var.setSectionsType(2);
        yq0Var.setLayoutManager(mdcVar);
        addView(yq0Var, rwe.c(-1.0f, -1));
        yq0Var.i(new zq0(this, (byte) 0));
        yq0Var.setOnItemClickListener(new u(this, (byte) 7));
        yq0Var.setOnItemLongClickListener(new tg0(this, (byte) 10));
        ?? ra9Var = new ra9(context, null);
        this.r = ra9Var;
        ar0 ar0Var = new ar0(this, (byte) 0);
        this.s = ar0Var;
        ra9Var.setLayoutManager(ar0Var);
        ra9Var.i(new zq0(this, (byte) 1));
        ar0Var.x1(this.e);
        ra9Var.setVisibility(8);
        addView((View) ra9Var, rwe.c(-1.0f, -1));
        br0 br0Var = new br0(this, context);
        this.w = br0Var;
        yq0Var.setAdapter(br0Var);
        fr0 fr0Var = new fr0(this, getContext());
        br0Var.f = fr0Var;
        this.x = fr0Var;
        ra9Var.setAdapter(fr0Var);
        cr0 cr0Var = new cr0(this, context);
        this.y = cr0Var;
        cr0Var.x = false;
        u6b u6bVar = new u6b(context, cr0Var, 1, null);
        this.E = u6bVar;
        u6bVar.setVisibility(8);
        u6bVar.setAnimateLayoutChange(true);
        addView(u6bVar, rwe.c(-1.0f, -1));
        u6bVar.setOnTouchListener(new p8((byte) 18));
        u6bVar.e(true, false);
        u6bVar.b.setVisibility(8);
        u6bVar.d.setText(xd6.M0(2131746417, null));
        u6bVar.e.setText(xd6.G(ef7.s1(vjaVar.b).l4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = xd6.M0(2131746421, null);
        d51 d51Var = u6bVar.f;
        d51Var.i(M0, false, true);
        d51Var.setVisibility(0);
        d51Var.setOnClickListener(new wq0(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = xrb.y6;
        trb trbVar = vjaVar.c;
        vsb.X(t8Var, i, trbVar);
        t8Var.setText(xd6.M0(2131746422, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(hl.o());
        LinearLayout.LayoutParams t = rwe.t(165, -2, 17, 0, 17, 0, 12);
        lsb lsbVar = u6bVar.a;
        lsbVar.addView(t8Var, t);
        d51 d51Var2 = new d51(trbVar, context, false);
        this.G = d51Var2;
        d51Var2.setMinWidth(hl.M(200.0f));
        lsbVar.addView(d51Var2, rwe.r(-2, 44, 17));
        u6bVar.addView(cr0Var, 0, rwe.c(-1.0f, -1));
        yq0Var.setEmptyView(u6bVar);
        yq0Var.X1 = true;
        yq0Var.Y1 = false;
        pw5 pw5Var = new pw5(new r10(this, (byte) 1));
        this.H = pw5Var;
        pw5Var.h(yq0Var);
        dr0 dr0Var = new dr0(context, trbVar);
        this.K = dr0Var;
        addView(dr0Var, rwe.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            sla slaVar = this.r;
            yq0 yq0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                qia.E(i2);
                br0 br0Var = this.w;
                int b = br0Var.b();
                slaVar.setVisibility(8);
                int i3 = this.d;
                mdc mdcVar = this.h;
                mdcVar.x1(i3);
                yq0Var.c0();
                yq0Var.invalidate();
                if (br0Var.b() == b) {
                    hl.W3(yq0Var);
                } else {
                    br0Var.f();
                }
                int i4 = this.T;
                if (i4 >= 0) {
                    View m = this.s.m(i4);
                    if (m != null) {
                        this.U = m.getTop();
                    }
                    mdcVar.g1(this.T, (-yq0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                slaVar.setVisibility(8);
                yq0Var.invalidate();
            } else {
                if (f > 0.2f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
                ofFloat.addUpdateListener(new ce0(this, (byte) 1));
                ofFloat.addListener(new y7((byte) 7, this, z));
                ofFloat.setInterpolator(v43.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
            }
        }
    }

    public final void b(boolean z) {
        int i;
        int i2;
        if (!this.b && !this.a0.H.F1) {
            int i3 = this.d;
            if (!z) {
                i = 1;
            } else {
                i = -1;
            }
            int i4 = i3 + i;
            if (i4 > 6) {
                if (!z) {
                    i4 = 9;
                } else {
                    i4 = 6;
                }
            }
            if (this.I) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            int j = Utilities.j(i4, 6, i2);
            this.e = j;
            if (j != this.d && !this.I) {
                sla slaVar = this.r;
                slaVar.setVisibility(0);
                slaVar.setAdapter(this.x);
                slaVar.setPadding(slaVar.getPaddingLeft(), 0, slaVar.getPaddingRight(), this.K.getMeasuredHeight() + hl.M(42.0f));
                ar0 ar0Var = this.s;
                ar0Var.x1(j);
                slaVar.c0();
                ar0Var.O = new xq0(this, (byte) 0);
                hl.W3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    ar0Var.g1(i5, this.U - slaVar.getPaddingTop());
                }
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr0.c():void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        yq0 yq0Var = this.f;
        yq0Var.setPadding(yq0Var.getPaddingLeft(), yq0Var.f3, yq0Var.getPaddingRight(), this.K.getMeasuredHeight() + hl.M(42.0f));
    }

    public void setList(m9b m9bVar) {
        if (this.a != m9bVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = m9bVar;
        br0 br0Var = this.w;
        br0Var.e = m9bVar;
        if (br0Var != br0Var.s.x) {
            br0Var.M();
        }
        br0Var.f();
        fr0 fr0Var = this.x;
        fr0Var.e = m9bVar;
        if (fr0Var != fr0Var.s.x) {
            fr0Var.M();
        }
        fr0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, hl.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
