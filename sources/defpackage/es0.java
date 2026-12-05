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
    public final gab E;
    public final u8 F;
    public final b61 G;
    public final ty5 H;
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
    public zcb a;
    public final zma a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final wr0 f;
    public final dhc h;
    public final yd3 n;
    public final woa r;
    public final yr0 s;
    public final zr0 w;
    public final ds0 x;
    public final as0 y;

    public es0(zma zmaVar, Context context) {
        super(context);
        this.a0 = zmaVar;
        this.d = Utilities.j(tla.p1, 6, 2);
        this.e = Utilities.j(tla.p1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        dhc dhcVar = new dhc();
        this.h = dhcVar;
        dhcVar.O = new vr0(this, (byte) 1);
        dhcVar.x1(this.d);
        yd3 yd3Var = new yd3();
        this.n = yd3Var;
        yd3Var.n(280L);
        yd3Var.o(j63.h);
        yd3Var.m = false;
        wr0 wr0Var = new wr0(this, context);
        this.f = wr0Var;
        wr0Var.setScrollingTouchSlop(1);
        wr0Var.setPinnedSectionOffsetY(-pl.M(2.0f));
        wr0Var.setPadding(0, 0, 0, 0);
        wr0Var.setItemAnimator(null);
        wr0Var.setClipToPadding(false);
        wr0Var.setSectionsType(2);
        wr0Var.setLayoutManager(dhcVar);
        addView(wr0Var, j0f.c(-1.0f, -1));
        wr0Var.i(new xr0(this, (byte) 0));
        wr0Var.setOnItemClickListener(new u(this, (byte) 7));
        wr0Var.setOnItemLongClickListener(new bh0(this, (byte) 11));
        ?? td9Var = new td9(context, null);
        this.r = td9Var;
        yr0 yr0Var = new yr0(this, (byte) 0);
        this.s = yr0Var;
        td9Var.setLayoutManager(yr0Var);
        td9Var.i(new xr0(this, (byte) 1));
        yr0Var.x1(this.e);
        td9Var.setVisibility(8);
        addView((View) td9Var, j0f.c(-1.0f, -1));
        zr0 zr0Var = new zr0(this, context);
        this.w = zr0Var;
        wr0Var.setAdapter(zr0Var);
        ds0 ds0Var = new ds0(this, getContext());
        zr0Var.f = ds0Var;
        this.x = ds0Var;
        td9Var.setAdapter(ds0Var);
        as0 as0Var = new as0(this, context);
        this.y = as0Var;
        as0Var.x = false;
        gab gabVar = new gab(context, as0Var, 1, null);
        this.E = gabVar;
        gabVar.setVisibility(8);
        gabVar.setAnimateLayoutChange(true);
        addView(gabVar, j0f.c(-1.0f, -1));
        gabVar.setOnTouchListener(new q8((byte) 18));
        gabVar.e(true, false);
        gabVar.b.setVisibility(8);
        gabVar.d.setText(ag6.M0(2131746372, null));
        gabVar.e.setText(ag6.G(kh7.s1(zmaVar.b).n4.D2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = ag6.M0(2131746376, null);
        b61 b61Var = gabVar.f;
        b61Var.i(M0, false, true);
        b61Var.setVisibility(0);
        b61Var.setOnClickListener(new ur0(this, (byte) 0));
        u8 u8Var = new u8(this, context);
        this.F = u8Var;
        int i = lvb.y6;
        hvb hvbVar = zmaVar.c;
        jwb.X(u8Var, i, hvbVar);
        u8Var.setText(ag6.M0(2131746377, null));
        u8Var.setTextSize(1, 14.0f);
        u8Var.setTextAlignment(4);
        u8Var.setGravity(17);
        u8Var.setTypeface(pl.o());
        LinearLayout.LayoutParams t = j0f.t(165, -2, 17, 0, 17, 0, 12);
        zvb zvbVar = gabVar.a;
        zvbVar.addView(u8Var, t);
        b61 b61Var2 = new b61(hvbVar, context, false);
        this.G = b61Var2;
        b61Var2.setMinWidth(pl.M(200.0f));
        zvbVar.addView(b61Var2, j0f.r(-2, 44, 17));
        gabVar.addView(as0Var, 0, j0f.c(-1.0f, -1));
        wr0Var.setEmptyView(gabVar);
        wr0Var.X1 = true;
        wr0Var.Y1 = false;
        ty5 ty5Var = new ty5(new q20(this, (byte) 1));
        this.H = ty5Var;
        ty5Var.h(wr0Var);
        bs0 bs0Var = new bs0(context, hvbVar);
        this.K = bs0Var;
        addView(bs0Var, j0f.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            woa woaVar = this.r;
            wr0 wr0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                tla.E(i2);
                zr0 zr0Var = this.w;
                int b = zr0Var.b();
                woaVar.setVisibility(8);
                int i3 = this.d;
                dhc dhcVar = this.h;
                dhcVar.x1(i3);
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
                    dhcVar.g1(this.T, (-wr0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                woaVar.setVisibility(8);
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
                ofFloat.addListener(new z7((byte) 7, this, z));
                ofFloat.setInterpolator(j63.f);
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
                woa woaVar = this.r;
                woaVar.setVisibility(0);
                woaVar.setAdapter(this.x);
                woaVar.setPadding(woaVar.getPaddingLeft(), 0, woaVar.getPaddingRight(), this.K.getMeasuredHeight() + pl.M(42.0f));
                yr0 yr0Var = this.s;
                yr0Var.x1(j);
                woaVar.c0();
                yr0Var.O = new vr0(this, (byte) 0);
                pl.X3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    yr0Var.g1(i5, this.U - woaVar.getPaddingTop());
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

    public void setList(zcb zcbVar) {
        if (this.a != zcbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = zcbVar;
        zr0 zr0Var = this.w;
        zr0Var.e = zcbVar;
        if (zr0Var != zr0Var.s.x) {
            zr0Var.M();
        }
        zr0Var.f();
        ds0 ds0Var = this.x;
        ds0Var.e = zcbVar;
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
