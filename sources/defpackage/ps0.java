package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class ps0 extends FrameLayout {
    public final tcb E;
    public final w8 F;
    public final o61 G;
    public final w06 H;
    public boolean I;
    public boolean J;
    public final ms0 K;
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
    public lfb a;
    public final hpa a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final hs0 f;
    public final njc h;
    public final ve3 n;
    public final fra r;
    public final js0 s;
    public final ks0 w;
    public final os0 x;
    public final ls0 y;

    public ps0(hpa hpaVar, Context context) {
        super(context);
        this.a0 = hpaVar;
        this.d = Utilities.j(doa.q1, 6, 2);
        this.e = Utilities.j(doa.q1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        njc njcVar = new njc();
        this.h = njcVar;
        njcVar.O = new gs0(this, (byte) 1);
        njcVar.x1(this.d);
        ve3 ve3Var = new ve3();
        this.n = ve3Var;
        ve3Var.n(280L);
        ve3Var.o(f73.h);
        ve3Var.m = false;
        hs0 hs0Var = new hs0(this, context);
        this.f = hs0Var;
        hs0Var.setScrollingTouchSlop(1);
        hs0Var.setPinnedSectionOffsetY(-bm.M(2.0f));
        hs0Var.setPadding(0, 0, 0, 0);
        hs0Var.setItemAnimator(null);
        hs0Var.setClipToPadding(false);
        hs0Var.setSectionsType(2);
        hs0Var.setLayoutManager(njcVar);
        addView(hs0Var, x2f.c(-1.0f, -1));
        hs0Var.i(new is0(this, (byte) 0));
        hs0Var.setOnItemClickListener(new u(this, (byte) 7));
        hs0Var.setOnItemLongClickListener(new mh0(this, (byte) 11));
        ?? ag9Var = new ag9(context, null);
        this.r = ag9Var;
        js0 js0Var = new js0(this, (byte) 0);
        this.s = js0Var;
        ag9Var.setLayoutManager(js0Var);
        ag9Var.i(new is0(this, (byte) 1));
        js0Var.x1(this.e);
        ag9Var.setVisibility(8);
        addView((View) ag9Var, x2f.c(-1.0f, -1));
        ks0 ks0Var = new ks0(this, context);
        this.w = ks0Var;
        hs0Var.setAdapter(ks0Var);
        os0 os0Var = new os0(this, getContext());
        ks0Var.f = os0Var;
        this.x = os0Var;
        ag9Var.setAdapter(os0Var);
        ls0 ls0Var = new ls0(this, context);
        this.y = ls0Var;
        ls0Var.x = false;
        tcb tcbVar = new tcb(context, ls0Var, 1, null);
        this.E = tcbVar;
        tcbVar.setVisibility(8);
        tcbVar.setAnimateLayoutChange(true);
        addView(tcbVar, x2f.c(-1.0f, -1));
        tcbVar.setOnTouchListener(new s8((byte) 17));
        tcbVar.e(true, false);
        tcbVar.b.setVisibility(8);
        tcbVar.d.setText(fi6.M0(2131746340, null));
        tcbVar.e.setText(fi6.G(ij7.s1(hpaVar.b).n4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = fi6.M0(2131746344, null);
        o61 o61Var = tcbVar.f;
        o61Var.i(M0, false, true);
        o61Var.setVisibility(0);
        o61Var.setOnClickListener(new fs0(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.F = w8Var;
        int i = vxb.s6;
        rxb rxbVar = hpaVar.c;
        xyb.X(w8Var, i, rxbVar);
        w8Var.setText(fi6.M0(2131746345, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        LinearLayout.LayoutParams t = x2f.t(165, -2, 17, 0, 17, 0, 12);
        jyb jybVar = tcbVar.a;
        jybVar.addView(w8Var, t);
        o61 o61Var2 = new o61(rxbVar, context, false);
        this.G = o61Var2;
        o61Var2.setMinWidth(bm.M(200.0f));
        jybVar.addView(o61Var2, x2f.r(-2, 44, 17));
        tcbVar.addView(ls0Var, 0, x2f.c(-1.0f, -1));
        hs0Var.setEmptyView(tcbVar);
        hs0Var.X1 = true;
        hs0Var.Y1 = false;
        w06 w06Var = new w06(new z20(this, (byte) 1));
        this.H = w06Var;
        w06Var.h(hs0Var);
        ms0 ms0Var = new ms0(context, rxbVar);
        this.K = ms0Var;
        addView(ms0Var, x2f.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            fra fraVar = this.r;
            hs0 hs0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                doa.E(i2);
                ks0 ks0Var = this.w;
                int b = ks0Var.b();
                fraVar.setVisibility(8);
                int i3 = this.d;
                njc njcVar = this.h;
                njcVar.x1(i3);
                hs0Var.d0();
                hs0Var.invalidate();
                if (ks0Var.b() == b) {
                    bm.Y3(hs0Var);
                } else {
                    ks0Var.f();
                }
                int i4 = this.T;
                if (i4 >= 0) {
                    View m = this.s.m(i4);
                    if (m != null) {
                        this.U = m.getTop();
                    }
                    njcVar.g1(this.T, (-hs0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                fraVar.setVisibility(8);
                hs0Var.invalidate();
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
                ofFloat.addUpdateListener(new lf0(this, (byte) 1));
                ofFloat.addListener(new a8((byte) 7, this, z));
                ofFloat.setInterpolator(f73.f);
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
                fra fraVar = this.r;
                fraVar.setVisibility(0);
                fraVar.setAdapter(this.x);
                fraVar.setPadding(fraVar.getPaddingLeft(), 0, fraVar.getPaddingRight(), this.K.getMeasuredHeight() + bm.M(42.0f));
                js0 js0Var = this.s;
                js0Var.x1(j);
                fraVar.d0();
                js0Var.O = new gs0(this, (byte) 0);
                bm.Y3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    js0Var.g1(i5, this.U - fraVar.getPaddingTop());
                }
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps0.c():void");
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
        hs0 hs0Var = this.f;
        hs0Var.setPadding(hs0Var.getPaddingLeft(), hs0Var.g3, hs0Var.getPaddingRight(), this.K.getMeasuredHeight() + bm.M(42.0f));
    }

    public void setList(lfb lfbVar) {
        if (this.a != lfbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = lfbVar;
        ks0 ks0Var = this.w;
        ks0Var.e = lfbVar;
        if (ks0Var != ks0Var.s.x) {
            ks0Var.M();
        }
        ks0Var.f();
        os0 os0Var = this.x;
        os0Var.e = lfbVar;
        if (os0Var != os0Var.s.x) {
            os0Var.M();
        }
        os0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, bm.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
