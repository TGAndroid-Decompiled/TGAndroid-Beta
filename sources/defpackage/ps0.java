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
    public final gbb E;
    public final v8 F;
    public final l61 G;
    public final a06 H;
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
    public zdb a;
    public final zna a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final hs0 f;
    public final uhc h;
    public final he3 n;
    public final xpa r;
    public final js0 s;
    public final ks0 w;
    public final os0 x;
    public final ls0 y;

    public ps0(zna znaVar, Context context) {
        super(context);
        this.a0 = znaVar;
        this.d = Utilities.j(uma.p1, 6, 2);
        this.e = Utilities.j(uma.p1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        uhc uhcVar = new uhc();
        this.h = uhcVar;
        uhcVar.O = new gs0(this, (byte) 1);
        uhcVar.x1(this.d);
        he3 he3Var = new he3();
        this.n = he3Var;
        he3Var.n(280L);
        he3Var.o(r63.h);
        he3Var.m = false;
        hs0 hs0Var = new hs0(this, context);
        this.f = hs0Var;
        hs0Var.setScrollingTouchSlop(1);
        hs0Var.setPinnedSectionOffsetY(-am.M(2.0f));
        hs0Var.setPadding(0, 0, 0, 0);
        hs0Var.setItemAnimator(null);
        hs0Var.setClipToPadding(false);
        hs0Var.setSectionsType(2);
        hs0Var.setLayoutManager(uhcVar);
        addView(hs0Var, b1f.c(-1.0f, -1));
        hs0Var.i(new is0(this, (byte) 0));
        hs0Var.setOnItemClickListener(new u(this, (byte) 7));
        hs0Var.setOnItemLongClickListener(new mh0(this, (byte) 11));
        ?? ye9Var = new ye9(context, null);
        this.r = ye9Var;
        js0 js0Var = new js0(this, (byte) 0);
        this.s = js0Var;
        ye9Var.setLayoutManager(js0Var);
        ye9Var.i(new is0(this, (byte) 1));
        js0Var.x1(this.e);
        ye9Var.setVisibility(8);
        addView((View) ye9Var, b1f.c(-1.0f, -1));
        ks0 ks0Var = new ks0(this, context);
        this.w = ks0Var;
        hs0Var.setAdapter(ks0Var);
        os0 os0Var = new os0(this, getContext());
        ks0Var.f = os0Var;
        this.x = os0Var;
        ye9Var.setAdapter(os0Var);
        ls0 ls0Var = new ls0(this, context);
        this.y = ls0Var;
        ls0Var.x = false;
        gbb gbbVar = new gbb(context, ls0Var, 1, null);
        this.E = gbbVar;
        gbbVar.setVisibility(8);
        gbbVar.setAnimateLayoutChange(true);
        addView(gbbVar, b1f.c(-1.0f, -1));
        gbbVar.setOnTouchListener(new r8((byte) 17));
        gbbVar.e(true, false);
        gbbVar.b.setVisibility(8);
        gbbVar.d.setText(jh6.M0(2131746356, null));
        gbbVar.e.setText(jh6.G(li7.s1(znaVar.b).n4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = jh6.M0(2131746360, null);
        l61 l61Var = gbbVar.f;
        l61Var.i(M0, false, true);
        l61Var.setVisibility(0);
        l61Var.setOnClickListener(new fs0(this, (byte) 0));
        v8 v8Var = new v8(this, context);
        this.F = v8Var;
        int i = jwb.y6;
        ewb ewbVar = znaVar.c;
        hxb.X(v8Var, i, ewbVar);
        v8Var.setText(jh6.M0(2131746361, null));
        v8Var.setTextSize(1, 14.0f);
        v8Var.setTextAlignment(4);
        v8Var.setGravity(17);
        v8Var.setTypeface(am.o());
        LinearLayout.LayoutParams t = b1f.t(165, -2, 17, 0, 17, 0, 12);
        xwb xwbVar = gbbVar.a;
        xwbVar.addView(v8Var, t);
        l61 l61Var2 = new l61(ewbVar, context, false);
        this.G = l61Var2;
        l61Var2.setMinWidth(am.M(200.0f));
        xwbVar.addView(l61Var2, b1f.r(-2, 44, 17));
        gbbVar.addView(ls0Var, 0, b1f.c(-1.0f, -1));
        hs0Var.setEmptyView(gbbVar);
        hs0Var.X1 = true;
        hs0Var.Y1 = false;
        a06 a06Var = new a06(new z20(this, (byte) 1));
        this.H = a06Var;
        a06Var.h(hs0Var);
        ms0 ms0Var = new ms0(context, ewbVar);
        this.K = ms0Var;
        addView(ms0Var, b1f.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            xpa xpaVar = this.r;
            hs0 hs0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                uma.E(i2);
                ks0 ks0Var = this.w;
                int b = ks0Var.b();
                xpaVar.setVisibility(8);
                int i3 = this.d;
                uhc uhcVar = this.h;
                uhcVar.x1(i3);
                hs0Var.c0();
                hs0Var.invalidate();
                if (ks0Var.b() == b) {
                    am.Y3(hs0Var);
                } else {
                    ks0Var.f();
                }
                int i4 = this.T;
                if (i4 >= 0) {
                    View m = this.s.m(i4);
                    if (m != null) {
                        this.U = m.getTop();
                    }
                    uhcVar.g1(this.T, (-hs0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                xpaVar.setVisibility(8);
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
                ofFloat.addUpdateListener(new kf0(this, (byte) 1));
                ofFloat.addListener(new a8((byte) 7, this, z));
                ofFloat.setInterpolator(r63.f);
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
                xpa xpaVar = this.r;
                xpaVar.setVisibility(0);
                xpaVar.setAdapter(this.x);
                xpaVar.setPadding(xpaVar.getPaddingLeft(), 0, xpaVar.getPaddingRight(), this.K.getMeasuredHeight() + am.M(42.0f));
                js0 js0Var = this.s;
                js0Var.x1(j);
                xpaVar.c0();
                js0Var.O = new gs0(this, (byte) 0);
                am.Y3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    js0Var.g1(i5, this.U - xpaVar.getPaddingTop());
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
        hs0Var.setPadding(hs0Var.getPaddingLeft(), hs0Var.g3, hs0Var.getPaddingRight(), this.K.getMeasuredHeight() + am.M(42.0f));
    }

    public void setList(zdb zdbVar) {
        if (this.a != zdbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = zdbVar;
        ks0 ks0Var = this.w;
        ks0Var.e = zdbVar;
        if (ks0Var != ks0Var.s.x) {
            ks0Var.M();
        }
        ks0Var.f();
        os0 os0Var = this.x;
        os0Var.e = zdbVar;
        if (os0Var != os0Var.s.x) {
            os0Var.M();
        }
        os0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, am.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
