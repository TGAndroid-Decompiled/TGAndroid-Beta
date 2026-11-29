package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class gs0 extends FrameLayout {
    public final v5b E;
    public final t8 F;
    public final c61 G;
    public final hw5 H;
    public boolean I;
    public boolean J;
    public final ds0 K;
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
    public m8b a;
    public final wia a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final yr0 f;
    public final qcc h;
    public final hd3 n;
    public final tka r;
    public final as0 s;
    public final bs0 w;
    public final fs0 x;
    public final cs0 y;

    public gs0(wia wiaVar, Context context) {
        super(context);
        this.a0 = wiaVar;
        this.d = Utilities.j(rha.q1, 6, 2);
        this.e = Utilities.j(rha.q1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        qcc qccVar = new qcc();
        this.h = qccVar;
        qccVar.O = new xr0(this, (byte) 1);
        qccVar.x1(this.d);
        hd3 hd3Var = new hd3();
        this.n = hd3Var;
        hd3Var.n(280L);
        hd3Var.o(r53.h);
        hd3Var.m = false;
        yr0 yr0Var = new yr0(this, context);
        this.f = yr0Var;
        yr0Var.setScrollingTouchSlop(1);
        yr0Var.setPinnedSectionOffsetY(-hm.L(2.0f));
        yr0Var.setPadding(0, 0, 0, 0);
        yr0Var.setItemAnimator(null);
        yr0Var.setClipToPadding(false);
        yr0Var.setSectionsType(2);
        yr0Var.setLayoutManager(qccVar);
        addView(yr0Var, dve.c(-1.0f, -1));
        yr0Var.i(new zr0(this, (byte) 0));
        yr0Var.setOnItemClickListener(new u(this, (byte) 8));
        yr0Var.setOnItemLongClickListener(new zg0(this, (byte) 12));
        ?? u99Var = new u99(context, null);
        this.r = u99Var;
        as0 as0Var = new as0(this, (byte) 0);
        this.s = as0Var;
        u99Var.setLayoutManager(as0Var);
        u99Var.i(new zr0(this, (byte) 1));
        as0Var.x1(this.e);
        u99Var.setVisibility(8);
        addView((View) u99Var, dve.c(-1.0f, -1));
        bs0 bs0Var = new bs0(this, context);
        this.w = bs0Var;
        yr0Var.setAdapter(bs0Var);
        fs0 fs0Var = new fs0(this, getContext());
        bs0Var.f = fs0Var;
        this.x = fs0Var;
        u99Var.setAdapter(fs0Var);
        cs0 cs0Var = new cs0(this, context);
        this.y = cs0Var;
        cs0Var.x = false;
        v5b v5bVar = new v5b(context, cs0Var, 1, null);
        this.E = v5bVar;
        v5bVar.setVisibility(8);
        v5bVar.setAnimateLayoutChange(true);
        addView(v5bVar, dve.c(-1.0f, -1));
        v5bVar.setOnTouchListener(new p8((byte) 18));
        v5bVar.e(true, false);
        v5bVar.b.setVisibility(8);
        v5bVar.d.setText(nd6.M0(2131746393, null));
        v5bVar.e.setText(nd6.G(ye7.t1(wiaVar.b).m4.A2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = nd6.M0(2131746397, null);
        c61 c61Var = v5bVar.f;
        c61Var.i(M0, false, true);
        c61Var.setVisibility(0);
        c61Var.setOnClickListener(new wr0(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = brb.y6;
        wqb wqbVar = wiaVar.c;
        asb.X(t8Var, i, wqbVar);
        t8Var.setText(nd6.M0(2131746398, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(hm.o());
        LinearLayout.LayoutParams t = dve.t(165, -2, 17, 0, 17, 0, 12);
        qrb qrbVar = v5bVar.a;
        qrbVar.addView(t8Var, t);
        c61 c61Var2 = new c61(wqbVar, context, false);
        this.G = c61Var2;
        c61Var2.setMinWidth(hm.L(200.0f));
        qrbVar.addView(c61Var2, dve.r(-2, 44, 17));
        v5bVar.addView(cs0Var, 0, dve.c(-1.0f, -1));
        yr0Var.setEmptyView(v5bVar);
        yr0Var.X1 = true;
        yr0Var.Y1 = false;
        hw5 hw5Var = new hw5(new r20(this, (byte) 1));
        this.H = hw5Var;
        hw5Var.h(yr0Var);
        ds0 ds0Var = new ds0(context, wqbVar);
        this.K = ds0Var;
        addView(ds0Var, dve.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            tka tkaVar = this.r;
            yr0 yr0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                rha.E(i2);
                bs0 bs0Var = this.w;
                int b = bs0Var.b();
                tkaVar.setVisibility(8);
                int i3 = this.d;
                qcc qccVar = this.h;
                qccVar.x1(i3);
                yr0Var.c0();
                yr0Var.invalidate();
                if (bs0Var.b() == b) {
                    hm.V3(yr0Var);
                } else {
                    bs0Var.f();
                }
                int i4 = this.T;
                if (i4 >= 0) {
                    View m = this.s.m(i4);
                    if (m != null) {
                        this.U = m.getTop();
                    }
                    qccVar.g1(this.T, (-yr0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                tkaVar.setVisibility(8);
                yr0Var.invalidate();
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
                ofFloat.addUpdateListener(new cf0(this, (byte) 1));
                ofFloat.addListener(new y7((byte) 7, this, z));
                ofFloat.setInterpolator(r53.f);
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
                tka tkaVar = this.r;
                tkaVar.setVisibility(0);
                tkaVar.setAdapter(this.x);
                tkaVar.setPadding(tkaVar.getPaddingLeft(), 0, tkaVar.getPaddingRight(), this.K.getMeasuredHeight() + hm.L(42.0f));
                as0 as0Var = this.s;
                as0Var.x1(j);
                tkaVar.c0();
                as0Var.O = new xr0(this, (byte) 0);
                hm.V3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    as0Var.g1(i5, this.U - tkaVar.getPaddingTop());
                }
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs0.c():void");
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
        yr0 yr0Var = this.f;
        yr0Var.setPadding(yr0Var.getPaddingLeft(), yr0Var.f3, yr0Var.getPaddingRight(), this.K.getMeasuredHeight() + hm.L(42.0f));
    }

    public void setList(m8b m8bVar) {
        if (this.a != m8bVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = m8bVar;
        bs0 bs0Var = this.w;
        bs0Var.e = m8bVar;
        if (bs0Var != bs0Var.s.x) {
            bs0Var.M();
        }
        bs0Var.f();
        fs0 fs0Var = this.x;
        fs0Var.e = m8bVar;
        if (fs0Var != fs0Var.s.x) {
            fs0Var.M();
        }
        fs0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, hm.L(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
