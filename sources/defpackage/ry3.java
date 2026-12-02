package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class ry3 extends my3 {
    public final hy3 b;
    public final qy3 c;
    public final m95 d;
    public final oy3 e;
    public final vy3 f;
    public byte h;
    public float n;
    public boolean r;
    public final cz3 s;

    public ry3(cz3 cz3Var, Context context) {
        super(context);
        this.s = cz3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        hy3 hy3Var = new hy3(context);
        this.b = hy3Var;
        qy3 qy3Var = new qy3(this);
        this.c = qy3Var;
        hy3Var.setAdapter(qy3Var);
        m95 m95Var = new m95(this.h);
        this.d = m95Var;
        hy3Var.setLayoutManager(m95Var);
        hy3Var.setClipToPadding(true);
        hy3Var.setVerticalScrollBarEnabled(false);
        m95Var.O = new as1(this, (byte) 4);
        hy3Var.setOnItemClickListener(new u(this, (byte) 23));
        hy3Var.setOnScrollListener(new gq2(this, (byte) 8));
        yd3 yd3Var = new yd3();
        yd3Var.c = (short) 220;
        yd3Var.e = (short) 220;
        yd3Var.f = (short) 160;
        yd3Var.g = (short) 160;
        yd3Var.i = j63.g;
        hy3Var.setItemAnimator(yd3Var);
        addView(hy3Var, tye.c(-1.0f, -1));
        int i = cz3.y1;
        vy3 vy3Var = new vy3(context, cz3Var.H0);
        this.f = vy3Var;
        vy3Var.x = new ba2(this, (byte) 23);
        addView(vy3Var, tye.e(-1, -2, 48));
        oy3 oy3Var = new oy3(this, context, cz3Var.H0);
        this.e = oy3Var;
        addView(oy3Var, tye.c(36.0f, -1));
    }

    @Override
    public final void a(int i) {
        boolean z;
        byte b;
        this.a = i;
        int i2 = 0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.b.g3 = z;
        if (i == 0) {
            b = 8;
        } else {
            b = 5;
        }
        this.h = b;
        this.d.x1(b);
        boolean z2 = this.r;
        qy3 qy3Var = this.c;
        if (!z2) {
            qy3Var.D(null);
        }
        cz3 cz3Var = this.s;
        int i3 = cz3Var.i1;
        vy3 vy3Var = this.f;
        if (i3 >= 0) {
            vy3Var.s = true;
            vy3Var.e.setText("");
            vy3Var.s = false;
            uy3 uy3Var = vy3Var.h;
            if (uy3Var != null) {
                uy3Var.O1(cz3Var.i1);
                vy3Var.h.M1();
                if (vy3Var.h.getSelectedCategory() != null) {
                    qy3Var.I = vy3Var.h.getSelectedCategory().a;
                    xx3 xx3Var = qy3Var.N;
                    ol.r(xx3Var);
                    ol.d3(xx3Var);
                }
            }
        } else if (!TextUtils.isEmpty(cz3Var.h1)) {
            vy3Var.e.setText(cz3Var.h1);
            uy3 uy3Var2 = vy3Var.h;
            if (uy3Var2 != null) {
                uy3Var2.P1(null);
                vy3Var.h.N1();
            }
            ol.r(qy3Var.N);
            ol.d3(qy3Var.N);
        } else {
            vy3Var.b();
        }
        vy3Var.a(i, cz3Var.p1);
        hw6 d0 = hw6.d0(cz3Var.a);
        if (i == 0) {
            i2 = 5;
        }
        d0.D(i2);
    }

    @Override
    public final float b() {
        View childAt;
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            hy3 hy3Var = this.b;
            if (i >= hy3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = hy3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return z00.d(102.0f, childAt.getBottom(), 0);
            }
            i++;
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(ol.M(16.0f) + max);
        this.f.setTranslationY(ol.M(52.0f) + max);
        hy3 hy3Var = this.b;
        hy3Var.h3 = max + hy3Var.getPaddingTop();
        hy3Var.i3 = hy3Var.getHeight() - hy3Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = cz3.y1;
        cz3 cz3Var = this.s;
        int i4 = cz3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(ol.M(16.0f));
        this.f.setTranslationY(ol.M(52.0f));
        int M = ol.M(5.0f);
        int M2 = ol.M(102.0f);
        int M3 = ol.M(5.0f);
        int i5 = ol.n;
        if (cz3Var.o1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, ol.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
