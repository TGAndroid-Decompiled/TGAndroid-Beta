package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class js0 extends FrameLayout {
    public final pab E;
    public final v8 F;
    public final g61 G;
    public final yy5 H;
    public boolean I;
    public boolean J;
    public final gs0 K;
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
    public idb a;
    public final lna a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final bs0 f;
    public final khc h;
    public final ee3 n;
    public final ipa r;
    public final ds0 s;
    public final es0 w;
    public final is0 x;
    public final fs0 y;

    public js0(lna lnaVar, Context context) {
        super(context);
        this.a0 = lnaVar;
        this.d = Utilities.j(fma.p1, 6, 2);
        this.e = Utilities.j(fma.p1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        khc khcVar = new khc();
        this.h = khcVar;
        khcVar.O = new as0(this, (byte) 1);
        khcVar.x1(this.d);
        ee3 ee3Var = new ee3();
        this.n = ee3Var;
        ee3Var.n(280L);
        ee3Var.o(n63.h);
        ee3Var.m = false;
        bs0 bs0Var = new bs0(this, context);
        this.f = bs0Var;
        bs0Var.setScrollingTouchSlop(1);
        bs0Var.setPinnedSectionOffsetY(-ul.M(2.0f));
        bs0Var.setPadding(0, 0, 0, 0);
        bs0Var.setItemAnimator(null);
        bs0Var.setClipToPadding(false);
        bs0Var.setSectionsType(2);
        bs0Var.setLayoutManager(khcVar);
        addView(bs0Var, n0f.c(-1.0f, -1));
        bs0Var.i(new cs0(this, (byte) 0));
        bs0Var.setOnItemClickListener(new u(this, (byte) 7));
        bs0Var.setOnItemLongClickListener(new wh0(this, (byte) 10));
        ?? ce9Var = new ce9(context, null);
        this.r = ce9Var;
        ds0 ds0Var = new ds0(this, (byte) 0);
        this.s = ds0Var;
        ce9Var.setLayoutManager(ds0Var);
        ce9Var.i(new cs0(this, (byte) 1));
        ds0Var.x1(this.e);
        ce9Var.setVisibility(8);
        addView((View) ce9Var, n0f.c(-1.0f, -1));
        es0 es0Var = new es0(this, context);
        this.w = es0Var;
        bs0Var.setAdapter(es0Var);
        is0 is0Var = new is0(this, getContext());
        es0Var.f = is0Var;
        this.x = is0Var;
        ce9Var.setAdapter(is0Var);
        fs0 fs0Var = new fs0(this, context);
        this.y = fs0Var;
        fs0Var.x = false;
        pab pabVar = new pab(context, fs0Var, 1, null);
        this.E = pabVar;
        pabVar.setVisibility(8);
        pabVar.setAnimateLayoutChange(true);
        addView(pabVar, n0f.c(-1.0f, -1));
        pabVar.setOnTouchListener(new r8((byte) 18));
        pabVar.e(true, false);
        pabVar.b.setVisibility(8);
        pabVar.d.setText(fg6.M0(2131746373, null));
        pabVar.e.setText(fg6.G(qh7.s1(lnaVar.b).n4.D2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = fg6.M0(2131746377, null);
        g61 g61Var = pabVar.f;
        g61Var.i(M0, false, true);
        g61Var.setVisibility(0);
        g61Var.setOnClickListener(new zr0(this, (byte) 0));
        v8 v8Var = new v8(this, context);
        this.F = v8Var;
        int i = svb.y6;
        nvb nvbVar = lnaVar.c;
        qwb.X(v8Var, i, nvbVar);
        v8Var.setText(fg6.M0(2131746378, null));
        v8Var.setTextSize(1, 14.0f);
        v8Var.setTextAlignment(4);
        v8Var.setGravity(17);
        v8Var.setTypeface(ul.o());
        LinearLayout.LayoutParams t = n0f.t(165, -2, 17, 0, 17, 0, 12);
        gwb gwbVar = pabVar.a;
        gwbVar.addView(v8Var, t);
        g61 g61Var2 = new g61(nvbVar, context, false);
        this.G = g61Var2;
        g61Var2.setMinWidth(ul.M(200.0f));
        gwbVar.addView(g61Var2, n0f.r(-2, 44, 17));
        pabVar.addView(fs0Var, 0, n0f.c(-1.0f, -1));
        bs0Var.setEmptyView(pabVar);
        bs0Var.X1 = true;
        bs0Var.Y1 = false;
        yy5 yy5Var = new yy5(new v20(this, (byte) 1));
        this.H = yy5Var;
        yy5Var.h(bs0Var);
        gs0 gs0Var = new gs0(context, nvbVar);
        this.K = gs0Var;
        addView(gs0Var, n0f.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            ipa ipaVar = this.r;
            bs0 bs0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                fma.E(i2);
                es0 es0Var = this.w;
                int b = es0Var.b();
                ipaVar.setVisibility(8);
                int i3 = this.d;
                khc khcVar = this.h;
                khcVar.x1(i3);
                bs0Var.c0();
                bs0Var.invalidate();
                if (es0Var.b() == b) {
                    ul.X3(bs0Var);
                } else {
                    es0Var.f();
                }
                int i4 = this.T;
                if (i4 >= 0) {
                    View m = this.s.m(i4);
                    if (m != null) {
                        this.U = m.getTop();
                    }
                    khcVar.g1(this.T, (-bs0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                ipaVar.setVisibility(8);
                bs0Var.invalidate();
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
                ofFloat.addUpdateListener(new ff0(this, (byte) 1));
                ofFloat.addListener(new a8((byte) 7, this, z));
                ofFloat.setInterpolator(n63.f);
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
                ipa ipaVar = this.r;
                ipaVar.setVisibility(0);
                ipaVar.setAdapter(this.x);
                ipaVar.setPadding(ipaVar.getPaddingLeft(), 0, ipaVar.getPaddingRight(), this.K.getMeasuredHeight() + ul.M(42.0f));
                ds0 ds0Var = this.s;
                ds0Var.x1(j);
                ipaVar.c0();
                ds0Var.O = new as0(this, (byte) 0);
                ul.X3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    ds0Var.g1(i5, this.U - ipaVar.getPaddingTop());
                }
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js0.c():void");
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
        bs0 bs0Var = this.f;
        bs0Var.setPadding(bs0Var.getPaddingLeft(), bs0Var.g3, bs0Var.getPaddingRight(), this.K.getMeasuredHeight() + ul.M(42.0f));
    }

    public void setList(idb idbVar) {
        if (this.a != idbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = idbVar;
        es0 es0Var = this.w;
        es0Var.e = idbVar;
        if (es0Var != es0Var.s.x) {
            es0Var.M();
        }
        es0Var.f();
        is0 is0Var = this.x;
        is0Var.e = idbVar;
        if (is0Var != is0Var.s.x) {
            is0Var.M();
        }
        is0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, ul.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
