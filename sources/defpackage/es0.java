package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class es0 extends FrameLayout {
    public final t8b E;
    public final t8 F;
    public final b61 G;
    public final jy5 H;
    public boolean I;
    public boolean J;
    public final bs0 K;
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
    public kbb a;
    public final rla a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final wr0 f;
    public final ofc h;
    public final zd3 n;
    public final ona r;
    public final yr0 s;
    public final zr0 w;
    public final ds0 x;
    public final as0 y;

    public es0(rla rlaVar, Context context) {
        super(context);
        this.a0 = rlaVar;
        this.d = Utilities.j(mka.p1, 6, 2);
        this.e = Utilities.j(mka.p1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        ofc ofcVar = new ofc();
        this.h = ofcVar;
        ofcVar.O = new vr0(this, (byte) 1);
        ofcVar.x1(this.d);
        zd3 zd3Var = new zd3();
        this.n = zd3Var;
        zd3Var.n(280L);
        zd3Var.o(k63.h);
        zd3Var.m = false;
        wr0 wr0Var = new wr0(this, context);
        this.f = wr0Var;
        wr0Var.setScrollingTouchSlop(1);
        wr0Var.setPinnedSectionOffsetY(-pl.M(2.0f));
        wr0Var.setPadding(0, 0, 0, 0);
        wr0Var.setItemAnimator(null);
        wr0Var.setClipToPadding(false);
        wr0Var.setSectionsType(2);
        wr0Var.setLayoutManager(ofcVar);
        addView(wr0Var, sye.c(-1.0f, -1));
        wr0Var.i(new xr0(this, (byte) 0));
        wr0Var.setOnItemClickListener(new u(this, (byte) 7));
        wr0Var.setOnItemLongClickListener(new bh0(this, (byte) 11));
        ?? mc9Var = new mc9(context, null);
        this.r = mc9Var;
        yr0 yr0Var = new yr0(this, (byte) 0);
        this.s = yr0Var;
        mc9Var.setLayoutManager(yr0Var);
        mc9Var.i(new xr0(this, (byte) 1));
        yr0Var.x1(this.e);
        mc9Var.setVisibility(8);
        addView((View) mc9Var, sye.c(-1.0f, -1));
        zr0 zr0Var = new zr0(this, context);
        this.w = zr0Var;
        wr0Var.setAdapter(zr0Var);
        ds0 ds0Var = new ds0(this, getContext());
        zr0Var.f = ds0Var;
        this.x = ds0Var;
        mc9Var.setAdapter(ds0Var);
        as0 as0Var = new as0(this, context);
        this.y = as0Var;
        as0Var.x = false;
        t8b t8bVar = new t8b(context, as0Var, 1, null);
        this.E = t8bVar;
        t8bVar.setVisibility(8);
        t8bVar.setAnimateLayoutChange(true);
        addView(t8bVar, sye.c(-1.0f, -1));
        t8bVar.setOnTouchListener(new p8((byte) 18));
        t8bVar.e(true, false);
        t8bVar.b.setVisibility(8);
        t8bVar.d.setText(qf6.M0(2131746412, null));
        t8bVar.e.setText(qf6.G(ah7.s1(rlaVar.b).n4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = qf6.M0(2131746416, null);
        b61 b61Var = t8bVar.f;
        b61Var.i(M0, false, true);
        b61Var.setVisibility(0);
        b61Var.setOnClickListener(new ur0(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = wtb.y6;
        stb stbVar = rlaVar.c;
        uub.X(t8Var, i, stbVar);
        t8Var.setText(qf6.M0(2131746417, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(pl.o());
        LinearLayout.LayoutParams t = sye.t(165, -2, 17, 0, 17, 0, 12);
        kub kubVar = t8bVar.a;
        kubVar.addView(t8Var, t);
        b61 b61Var2 = new b61(stbVar, context, false);
        this.G = b61Var2;
        b61Var2.setMinWidth(pl.M(200.0f));
        kubVar.addView(b61Var2, sye.r(-2, 44, 17));
        t8bVar.addView(as0Var, 0, sye.c(-1.0f, -1));
        wr0Var.setEmptyView(t8bVar);
        wr0Var.X1 = true;
        wr0Var.Y1 = false;
        jy5 jy5Var = new jy5(new q20(this, (byte) 1));
        this.H = jy5Var;
        jy5Var.h(wr0Var);
        bs0 bs0Var = new bs0(context, stbVar);
        this.K = bs0Var;
        addView(bs0Var, sye.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            ona onaVar = this.r;
            wr0 wr0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                mka.E(i2);
                zr0 zr0Var = this.w;
                int b = zr0Var.b();
                onaVar.setVisibility(8);
                int i3 = this.d;
                ofc ofcVar = this.h;
                ofcVar.x1(i3);
                wr0Var.c0();
                wr0Var.invalidate();
                if (zr0Var.b() == b) {
                    pl.X3(wr0Var);
                } else {
                    zr0Var.f();
                }
                int i4 = this.T;
                if (i4 >= 0) {
                    View m = this.s.m(i4);
                    if (m != null) {
                        this.U = m.getTop();
                    }
                    ofcVar.g1(this.T, (-wr0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                onaVar.setVisibility(8);
                wr0Var.invalidate();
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
                ofFloat.addUpdateListener(new af0(this, (byte) 1));
                ofFloat.addListener(new y7((byte) 7, this, z));
                ofFloat.setInterpolator(k63.f);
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
                ona onaVar = this.r;
                onaVar.setVisibility(0);
                onaVar.setAdapter(this.x);
                onaVar.setPadding(onaVar.getPaddingLeft(), 0, onaVar.getPaddingRight(), this.K.getMeasuredHeight() + pl.M(42.0f));
                yr0 yr0Var = this.s;
                yr0Var.x1(j);
                onaVar.c0();
                yr0Var.O = new vr0(this, (byte) 0);
                pl.X3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    yr0Var.g1(i5, this.U - onaVar.getPaddingTop());
                }
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es0.c():void");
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
        wr0 wr0Var = this.f;
        wr0Var.setPadding(wr0Var.getPaddingLeft(), wr0Var.f3, wr0Var.getPaddingRight(), this.K.getMeasuredHeight() + pl.M(42.0f));
    }

    public void setList(kbb kbbVar) {
        if (this.a != kbbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = kbbVar;
        zr0 zr0Var = this.w;
        zr0Var.e = kbbVar;
        if (zr0Var != zr0Var.s.x) {
            zr0Var.M();
        }
        zr0Var.f();
        ds0 ds0Var = this.x;
        ds0Var.e = kbbVar;
        if (ds0Var != ds0Var.s.x) {
            ds0Var.M();
        }
        ds0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, pl.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
