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
    public final zcb E;
    public final w8 F;
    public final o61 G;
    public final b16 H;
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
    public rfb a;
    public final npa a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final hs0 f;
    public final yjc h;
    public final ve3 n;
    public final mra r;
    public final js0 s;
    public final ks0 w;
    public final os0 x;
    public final ls0 y;

    public ps0(npa npaVar, Context context) {
        super(context);
        this.a0 = npaVar;
        this.d = Utilities.j(joa.q1, 6, 2);
        this.e = Utilities.j(joa.q1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        yjc yjcVar = new yjc();
        this.h = yjcVar;
        yjcVar.O = new gs0(this, (byte) 1);
        yjcVar.x1(this.d);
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
        hs0Var.setLayoutManager(yjcVar);
        addView(hs0Var, l3f.c(-1.0f, -1));
        hs0Var.i(new is0(this, (byte) 0));
        hs0Var.setOnItemClickListener(new u(this, (byte) 7));
        hs0Var.setOnItemLongClickListener(new mh0(this, (byte) 11));
        ?? gg9Var = new gg9(context, null);
        this.r = gg9Var;
        js0 js0Var = new js0(this, (byte) 0);
        this.s = js0Var;
        gg9Var.setLayoutManager(js0Var);
        gg9Var.i(new is0(this, (byte) 1));
        js0Var.x1(this.e);
        gg9Var.setVisibility(8);
        addView((View) gg9Var, l3f.c(-1.0f, -1));
        ks0 ks0Var = new ks0(this, context);
        this.w = ks0Var;
        hs0Var.setAdapter(ks0Var);
        os0 os0Var = new os0(this, getContext());
        ks0Var.f = os0Var;
        this.x = os0Var;
        gg9Var.setAdapter(os0Var);
        ls0 ls0Var = new ls0(this, context);
        this.y = ls0Var;
        ls0Var.x = false;
        zcb zcbVar = new zcb(context, ls0Var, 1, null);
        this.E = zcbVar;
        zcbVar.setVisibility(8);
        zcbVar.setAnimateLayoutChange(true);
        addView(zcbVar, l3f.c(-1.0f, -1));
        zcbVar.setOnTouchListener(new s8((byte) 17));
        zcbVar.e(true, false);
        zcbVar.b.setVisibility(8);
        zcbVar.d.setText(ki6.M0(2131746340, null));
        zcbVar.e.setText(ki6.G(oj7.s1(npaVar.b).n4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = ki6.M0(2131746344, null);
        o61 o61Var = zcbVar.f;
        o61Var.i(M0, false, true);
        o61Var.setVisibility(0);
        o61Var.setOnClickListener(new fs0(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.F = w8Var;
        int i = gyb.s6;
        cyb cybVar = npaVar.c;
        izb.X(w8Var, i, cybVar);
        w8Var.setText(ki6.M0(2131746345, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        LinearLayout.LayoutParams t = l3f.t(165, -2, 17, 0, 17, 0, 12);
        uyb uybVar = zcbVar.a;
        uybVar.addView(w8Var, t);
        o61 o61Var2 = new o61(cybVar, context, false);
        this.G = o61Var2;
        o61Var2.setMinWidth(bm.M(200.0f));
        uybVar.addView(o61Var2, l3f.r(-2, 44, 17));
        zcbVar.addView(ls0Var, 0, l3f.c(-1.0f, -1));
        hs0Var.setEmptyView(zcbVar);
        hs0Var.X1 = true;
        hs0Var.Y1 = false;
        b16 b16Var = new b16(new z20(this, (byte) 1));
        this.H = b16Var;
        b16Var.h(hs0Var);
        ms0 ms0Var = new ms0(context, cybVar);
        this.K = ms0Var;
        addView(ms0Var, l3f.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            mra mraVar = this.r;
            hs0 hs0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                joa.E(i2);
                ks0 ks0Var = this.w;
                int b = ks0Var.b();
                mraVar.setVisibility(8);
                int i3 = this.d;
                yjc yjcVar = this.h;
                yjcVar.x1(i3);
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
                    yjcVar.g1(this.T, (-hs0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                mraVar.setVisibility(8);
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
                mra mraVar = this.r;
                mraVar.setVisibility(0);
                mraVar.setAdapter(this.x);
                mraVar.setPadding(mraVar.getPaddingLeft(), 0, mraVar.getPaddingRight(), this.K.getMeasuredHeight() + bm.M(42.0f));
                js0 js0Var = this.s;
                js0Var.x1(j);
                mraVar.d0();
                js0Var.O = new gs0(this, (byte) 0);
                bm.Y3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    js0Var.g1(i5, this.U - mraVar.getPaddingTop());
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

    public void setList(rfb rfbVar) {
        if (this.a != rfbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = rfbVar;
        ks0 ks0Var = this.w;
        ks0Var.e = rfbVar;
        if (ks0Var != ks0Var.s.x) {
            ks0Var.M();
        }
        ks0Var.f();
        os0 os0Var = this.x;
        os0Var.e = rfbVar;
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
