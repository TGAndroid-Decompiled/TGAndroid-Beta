package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class os0 extends FrameLayout {
    public final kbb E;
    public final v8 F;
    public final l61 G;
    public final c06 H;
    public boolean I;
    public boolean J;
    public final ls0 K;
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
    public eeb a;
    public final foa a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final gs0 f;
    public final eic h;
    public final je3 n;
    public final dqa r;
    public final is0 s;
    public final js0 w;
    public final ns0 x;
    public final ks0 y;

    public os0(foa foaVar, Context context) {
        super(context);
        this.a0 = foaVar;
        this.d = Utilities.j(bna.p1, 6, 2);
        this.e = Utilities.j(bna.p1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        eic eicVar = new eic();
        this.h = eicVar;
        eicVar.O = new fs0(this, (byte) 1);
        eicVar.x1(this.d);
        je3 je3Var = new je3();
        this.n = je3Var;
        je3Var.n(280L);
        je3Var.o(t63.h);
        je3Var.m = false;
        gs0 gs0Var = new gs0(this, context);
        this.f = gs0Var;
        gs0Var.setScrollingTouchSlop(1);
        gs0Var.setPinnedSectionOffsetY(-bm.M(2.0f));
        gs0Var.setPadding(0, 0, 0, 0);
        gs0Var.setItemAnimator(null);
        gs0Var.setClipToPadding(false);
        gs0Var.setSectionsType(2);
        gs0Var.setLayoutManager(eicVar);
        addView(gs0Var, k1f.c(-1.0f, -1));
        gs0Var.i(new hs0(this, (byte) 0));
        gs0Var.setOnItemClickListener(new u(this, (byte) 7));
        gs0Var.setOnItemLongClickListener(new lh0(this, (byte) 11));
        ?? hf9Var = new hf9(context, null);
        this.r = hf9Var;
        is0 is0Var = new is0(this, (byte) 0);
        this.s = is0Var;
        hf9Var.setLayoutManager(is0Var);
        hf9Var.i(new hs0(this, (byte) 1));
        is0Var.x1(this.e);
        hf9Var.setVisibility(8);
        addView((View) hf9Var, k1f.c(-1.0f, -1));
        js0 js0Var = new js0(this, context);
        this.w = js0Var;
        gs0Var.setAdapter(js0Var);
        ns0 ns0Var = new ns0(this, getContext());
        js0Var.f = ns0Var;
        this.x = ns0Var;
        hf9Var.setAdapter(ns0Var);
        ks0 ks0Var = new ks0(this, context);
        this.y = ks0Var;
        ks0Var.x = false;
        kbb kbbVar = new kbb(context, ks0Var, 1, null);
        this.E = kbbVar;
        kbbVar.setVisibility(8);
        kbbVar.setAnimateLayoutChange(true);
        addView(kbbVar, k1f.c(-1.0f, -1));
        kbbVar.setOnTouchListener(new r8((byte) 18));
        kbbVar.e(true, false);
        kbbVar.b.setVisibility(8);
        kbbVar.d.setText(kh6.M0(2131746364, null));
        kbbVar.e.setText(kh6.G(xi7.s1(foaVar.b).n4.D2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = kh6.M0(2131746368, null);
        l61 l61Var = kbbVar.f;
        l61Var.i(M0, false, true);
        l61Var.setVisibility(0);
        l61Var.setOnClickListener(new es0(this, (byte) 0));
        v8 v8Var = new v8(this, context);
        this.F = v8Var;
        int i = nwb.y6;
        iwb iwbVar = foaVar.c;
        lxb.X(v8Var, i, iwbVar);
        v8Var.setText(kh6.M0(2131746369, null));
        v8Var.setTextSize(1, 14.0f);
        v8Var.setTextAlignment(4);
        v8Var.setGravity(17);
        v8Var.setTypeface(bm.o());
        LinearLayout.LayoutParams t = k1f.t(165, -2, 17, 0, 17, 0, 12);
        bxb bxbVar = kbbVar.a;
        bxbVar.addView(v8Var, t);
        l61 l61Var2 = new l61(iwbVar, context, false);
        this.G = l61Var2;
        l61Var2.setMinWidth(bm.M(200.0f));
        bxbVar.addView(l61Var2, k1f.r(-2, 44, 17));
        kbbVar.addView(ks0Var, 0, k1f.c(-1.0f, -1));
        gs0Var.setEmptyView(kbbVar);
        gs0Var.X1 = true;
        gs0Var.Y1 = false;
        c06 c06Var = new c06(new a30(this, (byte) 1));
        this.H = c06Var;
        c06Var.h(gs0Var);
        ls0 ls0Var = new ls0(context, iwbVar);
        this.K = ls0Var;
        addView(ls0Var, k1f.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            dqa dqaVar = this.r;
            gs0 gs0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                bna.E(i2);
                js0 js0Var = this.w;
                int b = js0Var.b();
                dqaVar.setVisibility(8);
                int i3 = this.d;
                eic eicVar = this.h;
                eicVar.x1(i3);
                gs0Var.c0();
                gs0Var.invalidate();
                if (js0Var.b() == b) {
                    bm.Y3(gs0Var);
                } else {
                    js0Var.f();
                }
                int i4 = this.T;
                if (i4 >= 0) {
                    View m = this.s.m(i4);
                    if (m != null) {
                        this.U = m.getTop();
                    }
                    eicVar.g1(this.T, (-gs0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                dqaVar.setVisibility(8);
                gs0Var.invalidate();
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
                ofFloat.setInterpolator(t63.f);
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
                dqa dqaVar = this.r;
                dqaVar.setVisibility(0);
                dqaVar.setAdapter(this.x);
                dqaVar.setPadding(dqaVar.getPaddingLeft(), 0, dqaVar.getPaddingRight(), this.K.getMeasuredHeight() + bm.M(42.0f));
                is0 is0Var = this.s;
                is0Var.x1(j);
                dqaVar.c0();
                is0Var.O = new fs0(this, (byte) 0);
                bm.Y3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    is0Var.g1(i5, this.U - dqaVar.getPaddingTop());
                }
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os0.c():void");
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
        gs0 gs0Var = this.f;
        gs0Var.setPadding(gs0Var.getPaddingLeft(), gs0Var.g3, gs0Var.getPaddingRight(), this.K.getMeasuredHeight() + bm.M(42.0f));
    }

    public void setList(eeb eebVar) {
        if (this.a != eebVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = eebVar;
        js0 js0Var = this.w;
        js0Var.e = eebVar;
        if (js0Var != js0Var.s.x) {
            js0Var.M();
        }
        js0Var.f();
        ns0 ns0Var = this.x;
        ns0Var.e = eebVar;
        if (ns0Var != ns0Var.s.x) {
            ns0Var.M();
        }
        ns0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, bm.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
