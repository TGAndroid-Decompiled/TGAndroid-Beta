package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class ax3 extends uw3 {
    public final pw3 b;
    public final zw3 c;
    public final u75 d;
    public final ww3 e;
    public final ex3 f;
    public byte h;
    public float n;
    public boolean r;
    public final lx3 s;

    public ax3(lx3 lx3Var, Context context) {
        super(context);
        this.s = lx3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        pw3 pw3Var = new pw3(context);
        this.b = pw3Var;
        zw3 zw3Var = new zw3(this);
        this.c = zw3Var;
        pw3Var.setAdapter(zw3Var);
        u75 u75Var = new u75(this.h);
        this.d = u75Var;
        pw3Var.setLayoutManager(u75Var);
        pw3Var.setClipToPadding(true);
        pw3Var.setVerticalScrollBarEnabled(false);
        u75Var.O = new cr1(this, (byte) 4);
        pw3Var.setOnItemClickListener(new u(this, (byte) 23));
        pw3Var.setOnScrollListener(new dp2(this, (byte) 7));
        lc3 lc3Var = new lc3();
        lc3Var.c = (short) 220;
        lc3Var.e = (short) 220;
        lc3Var.f = (short) 160;
        lc3Var.g = (short) 160;
        lc3Var.i = v43.g;
        pw3Var.setItemAnimator(lc3Var);
        addView(pw3Var, rwe.c(-1.0f, -1));
        int i = lx3.C1;
        ex3 ex3Var = new ex3(context, lx3Var.J0);
        this.f = ex3Var;
        ex3Var.x = new u82(this, (byte) 23);
        addView(ex3Var, rwe.e(-1, -2, 48));
        ww3 ww3Var = new ww3(this, context, lx3Var.J0);
        this.e = ww3Var;
        addView(ww3Var, rwe.c(36.0f, -1));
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
        zw3 zw3Var = this.c;
        if (!z2) {
            zw3Var.D(null);
        }
        lx3 lx3Var = this.s;
        int i3 = lx3Var.m1;
        ex3 ex3Var = this.f;
        if (i3 >= 0) {
            ex3Var.s = true;
            ex3Var.e.setText("");
            ex3Var.s = false;
            dx3 dx3Var = ex3Var.h;
            if (dx3Var != null) {
                dx3Var.K1(lx3Var.m1);
                ex3Var.h.I1();
                if (ex3Var.h.getSelectedCategory() != null) {
                    zw3Var.I = ex3Var.h.getSelectedCategory().a;
                    xw3 xw3Var = zw3Var.N;
                    hl.r(xw3Var);
                    hl.d3(xw3Var);
                }
            }
        } else if (!TextUtils.isEmpty(lx3Var.l1)) {
            ex3Var.e.setText(lx3Var.l1);
            dx3 dx3Var2 = ex3Var.h;
            if (dx3Var2 != null) {
                dx3Var2.L1(null);
                ex3Var.h.J1();
            }
            hl.r(zw3Var.N);
            hl.d3(zw3Var.N);
        } else {
            ex3Var.b();
        }
        ex3Var.a(i, lx3Var.t1);
        qu6 d0 = qu6.d0(lx3Var.a);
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
            pw3 pw3Var = this.b;
            if (i >= pw3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = pw3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return b00.d(102.0f, childAt.getBottom(), 0);
            }
            i++;
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(hl.M(16.0f) + max);
        this.f.setTranslationY(hl.M(52.0f) + max);
        pw3 pw3Var = this.b;
        pw3Var.h3 = max + pw3Var.getPaddingTop();
        pw3Var.i3 = pw3Var.getHeight() - pw3Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = lx3.C1;
        lx3 lx3Var = this.s;
        int i4 = lx3Var.u0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(hl.M(16.0f));
        this.f.setTranslationY(hl.M(52.0f));
        int M = hl.M(5.0f);
        int M2 = hl.M(102.0f);
        int M3 = hl.M(5.0f);
        int i5 = hl.n;
        if (lx3Var.s1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, hl.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
