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
    public final xcb E;
    public final w8 F;
    public final o61 G;
    public final z06 H;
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
    public pfb a;
    public final lpa a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final hs0 f;
    public final wjc h;
    public final ve3 n;
    public final kra r;
    public final js0 s;
    public final ks0 w;
    public final os0 x;
    public final ls0 y;

    public ps0(lpa lpaVar, Context context) {
        super(context);
        this.a0 = lpaVar;
        this.d = Utilities.j(hoa.q1, 6, 2);
        this.e = Utilities.j(hoa.q1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        wjc wjcVar = new wjc();
        this.h = wjcVar;
        wjcVar.O = new gs0(this, (byte) 1);
        wjcVar.x1(this.d);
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
        hs0Var.setLayoutManager(wjcVar);
        addView(hs0Var, j3f.c(-1.0f, -1));
        hs0Var.i(new is0(this, (byte) 0));
        hs0Var.setOnItemClickListener(new u(this, (byte) 7));
        hs0Var.setOnItemLongClickListener(new mh0(this, (byte) 11));
        ?? eg9Var = new eg9(context, null);
        this.r = eg9Var;
        js0 js0Var = new js0(this, (byte) 0);
        this.s = js0Var;
        eg9Var.setLayoutManager(js0Var);
        eg9Var.i(new is0(this, (byte) 1));
        js0Var.x1(this.e);
        eg9Var.setVisibility(8);
        addView((View) eg9Var, j3f.c(-1.0f, -1));
        ks0 ks0Var = new ks0(this, context);
        this.w = ks0Var;
        hs0Var.setAdapter(ks0Var);
        os0 os0Var = new os0(this, getContext());
        ks0Var.f = os0Var;
        this.x = os0Var;
        eg9Var.setAdapter(os0Var);
        ls0 ls0Var = new ls0(this, context);
        this.y = ls0Var;
        ls0Var.x = false;
        xcb xcbVar = new xcb(context, ls0Var, 1, null);
        this.E = xcbVar;
        xcbVar.setVisibility(8);
        xcbVar.setAnimateLayoutChange(true);
        addView(xcbVar, j3f.c(-1.0f, -1));
        xcbVar.setOnTouchListener(new s8((byte) 17));
        xcbVar.e(true, false);
        xcbVar.b.setVisibility(8);
        xcbVar.d.setText(ii6.M0(2131746340, null));
        xcbVar.e.setText(ii6.G(mj7.s1(lpaVar.b).n4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = ii6.M0(2131746344, null);
        o61 o61Var = xcbVar.f;
        o61Var.i(M0, false, true);
        o61Var.setVisibility(0);
        o61Var.setOnClickListener(new fs0(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.F = w8Var;
        int i = eyb.s6;
        ayb aybVar = lpaVar.c;
        gzb.X(w8Var, i, aybVar);
        w8Var.setText(ii6.M0(2131746345, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        LinearLayout.LayoutParams t = j3f.t(165, -2, 17, 0, 17, 0, 12);
        syb sybVar = xcbVar.a;
        sybVar.addView(w8Var, t);
        o61 o61Var2 = new o61(aybVar, context, false);
        this.G = o61Var2;
        o61Var2.setMinWidth(bm.M(200.0f));
        sybVar.addView(o61Var2, j3f.r(-2, 44, 17));
        xcbVar.addView(ls0Var, 0, j3f.c(-1.0f, -1));
        hs0Var.setEmptyView(xcbVar);
        hs0Var.X1 = true;
        hs0Var.Y1 = false;
        z06 z06Var = new z06(new z20(this, (byte) 1));
        this.H = z06Var;
        z06Var.h(hs0Var);
        ms0 ms0Var = new ms0(context, aybVar);
        this.K = ms0Var;
        addView(ms0Var, j3f.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            kra kraVar = this.r;
            hs0 hs0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                hoa.E(i2);
                ks0 ks0Var = this.w;
                int b = ks0Var.b();
                kraVar.setVisibility(8);
                int i3 = this.d;
                wjc wjcVar = this.h;
                wjcVar.x1(i3);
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
                    wjcVar.g1(this.T, (-hs0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                kraVar.setVisibility(8);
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
                kra kraVar = this.r;
                kraVar.setVisibility(0);
                kraVar.setAdapter(this.x);
                kraVar.setPadding(kraVar.getPaddingLeft(), 0, kraVar.getPaddingRight(), this.K.getMeasuredHeight() + bm.M(42.0f));
                js0 js0Var = this.s;
                js0Var.x1(j);
                kraVar.d0();
                js0Var.O = new gs0(this, (byte) 0);
                bm.Y3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    js0Var.g1(i5, this.U - kraVar.getPaddingTop());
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

    public void setList(pfb pfbVar) {
        if (this.a != pfbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = pfbVar;
        ks0 ks0Var = this.w;
        ks0Var.e = pfbVar;
        if (ks0Var != ks0Var.s.x) {
            ks0Var.M();
        }
        ks0Var.f();
        os0 os0Var = this.x;
        os0Var.e = pfbVar;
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
