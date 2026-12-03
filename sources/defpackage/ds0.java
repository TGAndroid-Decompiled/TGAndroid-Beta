package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class ds0 extends FrameLayout {
    public final s8b E;
    public final t8 F;
    public final a61 G;
    public final hy5 H;
    public boolean I;
    public boolean J;
    public final as0 K;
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
    public jbb a;
    public final pla a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final vr0 f;
    public final nfc h;
    public final yd3 n;
    public final mna r;
    public final xr0 s;
    public final yr0 w;
    public final cs0 x;
    public final zr0 y;

    public ds0(pla plaVar, Context context) {
        super(context);
        this.a0 = plaVar;
        this.d = Utilities.j(lka.p1, 6, 2);
        this.e = Utilities.j(lka.p1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        nfc nfcVar = new nfc();
        this.h = nfcVar;
        nfcVar.O = new ur0(this, (byte) 1);
        nfcVar.x1(this.d);
        yd3 yd3Var = new yd3();
        this.n = yd3Var;
        yd3Var.n(280L);
        yd3Var.o(j63.h);
        yd3Var.m = false;
        vr0 vr0Var = new vr0(this, context);
        this.f = vr0Var;
        vr0Var.setScrollingTouchSlop(1);
        vr0Var.setPinnedSectionOffsetY(-ol.M(2.0f));
        vr0Var.setPadding(0, 0, 0, 0);
        vr0Var.setItemAnimator(null);
        vr0Var.setClipToPadding(false);
        vr0Var.setSectionsType(2);
        vr0Var.setLayoutManager(nfcVar);
        addView(vr0Var, sye.c(-1.0f, -1));
        vr0Var.i(new wr0(this, (byte) 0));
        vr0Var.setOnItemClickListener(new u(this, (byte) 7));
        vr0Var.setOnItemLongClickListener(new ah0(this, (byte) 11));
        ?? lc9Var = new lc9(context, null);
        this.r = lc9Var;
        xr0 xr0Var = new xr0(this, (byte) 0);
        this.s = xr0Var;
        lc9Var.setLayoutManager(xr0Var);
        lc9Var.i(new wr0(this, (byte) 1));
        xr0Var.x1(this.e);
        lc9Var.setVisibility(8);
        addView((View) lc9Var, sye.c(-1.0f, -1));
        yr0 yr0Var = new yr0(this, context);
        this.w = yr0Var;
        vr0Var.setAdapter(yr0Var);
        cs0 cs0Var = new cs0(this, getContext());
        yr0Var.f = cs0Var;
        this.x = cs0Var;
        lc9Var.setAdapter(cs0Var);
        zr0 zr0Var = new zr0(this, context);
        this.y = zr0Var;
        zr0Var.x = false;
        s8b s8bVar = new s8b(context, zr0Var, 1, null);
        this.E = s8bVar;
        s8bVar.setVisibility(8);
        s8bVar.setAnimateLayoutChange(true);
        addView(s8bVar, sye.c(-1.0f, -1));
        s8bVar.setOnTouchListener(new p8((byte) 18));
        s8bVar.e(true, false);
        s8bVar.b.setVisibility(8);
        s8bVar.d.setText(of6.M0(2131746412, null));
        s8bVar.e.setText(of6.G(yg7.s1(plaVar.b).l4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = of6.M0(2131746416, null);
        a61 a61Var = s8bVar.f;
        a61Var.i(M0, false, true);
        a61Var.setVisibility(0);
        a61Var.setOnClickListener(new tr0(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = wtb.y6;
        rtb rtbVar = plaVar.c;
        uub.X(t8Var, i, rtbVar);
        t8Var.setText(of6.M0(2131746417, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(ol.o());
        LinearLayout.LayoutParams t = sye.t(165, -2, 17, 0, 17, 0, 12);
        kub kubVar = s8bVar.a;
        kubVar.addView(t8Var, t);
        a61 a61Var2 = new a61(rtbVar, context, false);
        this.G = a61Var2;
        a61Var2.setMinWidth(ol.M(200.0f));
        kubVar.addView(a61Var2, sye.r(-2, 44, 17));
        s8bVar.addView(zr0Var, 0, sye.c(-1.0f, -1));
        vr0Var.setEmptyView(s8bVar);
        vr0Var.X1 = true;
        vr0Var.Y1 = false;
        hy5 hy5Var = new hy5(new p20(this, (byte) 1));
        this.H = hy5Var;
        hy5Var.h(vr0Var);
        as0 as0Var = new as0(context, rtbVar);
        this.K = as0Var;
        addView(as0Var, sye.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            mna mnaVar = this.r;
            vr0 vr0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                lka.E(i2);
                yr0 yr0Var = this.w;
                int b = yr0Var.b();
                mnaVar.setVisibility(8);
                int i3 = this.d;
                nfc nfcVar = this.h;
                nfcVar.x1(i3);
                vr0Var.c0();
                vr0Var.invalidate();
                if (yr0Var.b() == b) {
                    ol.W3(vr0Var);
                } else {
                    yr0Var.f();
                }
                int i4 = this.T;
                if (i4 >= 0) {
                    View m = this.s.m(i4);
                    if (m != null) {
                        this.U = m.getTop();
                    }
                    nfcVar.g1(this.T, (-vr0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                mnaVar.setVisibility(8);
                vr0Var.invalidate();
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
                ofFloat.addUpdateListener(new ze0(this, (byte) 1));
                ofFloat.addListener(new y7((byte) 7, this, z));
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
                mna mnaVar = this.r;
                mnaVar.setVisibility(0);
                mnaVar.setAdapter(this.x);
                mnaVar.setPadding(mnaVar.getPaddingLeft(), 0, mnaVar.getPaddingRight(), this.K.getMeasuredHeight() + ol.M(42.0f));
                xr0 xr0Var = this.s;
                xr0Var.x1(j);
                mnaVar.c0();
                xr0Var.O = new ur0(this, (byte) 0);
                ol.W3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    xr0Var.g1(i5, this.U - mnaVar.getPaddingTop());
                }
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds0.c():void");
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
        vr0 vr0Var = this.f;
        vr0Var.setPadding(vr0Var.getPaddingLeft(), vr0Var.f3, vr0Var.getPaddingRight(), this.K.getMeasuredHeight() + ol.M(42.0f));
    }

    public void setList(jbb jbbVar) {
        if (this.a != jbbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = jbbVar;
        yr0 yr0Var = this.w;
        yr0Var.e = jbbVar;
        if (yr0Var != yr0Var.s.x) {
            yr0Var.M();
        }
        yr0Var.f();
        cs0 cs0Var = this.x;
        cs0Var.e = jbbVar;
        if (cs0Var != cs0Var.s.x) {
            cs0Var.M();
        }
        cs0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, ol.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
