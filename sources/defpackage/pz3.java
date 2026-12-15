package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class pz3 extends kz3 {
    public final fz3 b;
    public final oz3 c;
    public final ac5 d;
    public final mz3 e;
    public final tz3 f;
    public byte h;
    public float n;
    public boolean r;
    public final a04 s;

    public pz3(a04 a04Var, Context context) {
        super(context);
        this.s = a04Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        fz3 fz3Var = new fz3(context);
        this.b = fz3Var;
        oz3 oz3Var = new oz3(this);
        this.c = oz3Var;
        fz3Var.setAdapter(oz3Var);
        ac5 ac5Var = new ac5(this.h);
        this.d = ac5Var;
        fz3Var.setLayoutManager(ac5Var);
        fz3Var.setClipToPadding(true);
        fz3Var.setVerticalScrollBarEnabled(false);
        ac5Var.O = new is1(this, (byte) 4);
        fz3Var.setOnItemClickListener(new u(this, (byte) 23));
        fz3Var.setOnScrollListener(new br2(this, (byte) 8));
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 220;
        ve3Var.e = (short) 220;
        ve3Var.f = (short) 160;
        ve3Var.g = (short) 160;
        ve3Var.i = f73.g;
        fz3Var.setItemAnimator(ve3Var);
        addView(fz3Var, h3f.c(-1.0f, -1));
        int i = a04.y1;
        tz3 tz3Var = new tz3(context, a04Var.H0);
        this.f = tz3Var;
        tz3Var.x = new la2(this, (byte) 23);
        addView(tz3Var, h3f.e(-1, -2, 48));
        mz3 mz3Var = new mz3(this, context, a04Var.H0);
        this.e = mz3Var;
        addView(mz3Var, h3f.c(36.0f, -1));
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
        this.b.h3 = z;
        if (i == 0) {
            b = 8;
        } else {
            b = 5;
        }
        this.h = b;
        this.d.x1(b);
        boolean z2 = this.r;
        oz3 oz3Var = this.c;
        if (!z2) {
            oz3Var.D(null);
        }
        a04 a04Var = this.s;
        int i3 = a04Var.i1;
        tz3 tz3Var = this.f;
        if (i3 >= 0) {
            tz3Var.s = true;
            tz3Var.e.setText("");
            tz3Var.s = false;
            sz3 sz3Var = tz3Var.h;
            if (sz3Var != null) {
                sz3Var.O1(a04Var.i1);
                tz3Var.h.M1();
                if (tz3Var.h.getSelectedCategory() != null) {
                    oz3Var.I = tz3Var.h.getSelectedCategory().a;
                    vy3 vy3Var = oz3Var.N;
                    bm.r(vy3Var);
                    bm.f3(vy3Var);
                }
            }
        } else if (!TextUtils.isEmpty(a04Var.h1)) {
            tz3Var.e.setText(a04Var.h1);
            sz3 sz3Var2 = tz3Var.h;
            if (sz3Var2 != null) {
                sz3Var2.P1(null);
                tz3Var.h.N1();
            }
            bm.r(oz3Var.N);
            bm.f3(oz3Var.N);
        } else {
            tz3Var.b();
        }
        tz3Var.a(i, a04Var.p1);
        py6 d0 = py6.d0(a04Var.a);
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
            fz3 fz3Var = this.b;
            if (i >= fz3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = fz3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return o40.d(102.0f, childAt.getBottom(), 0);
            }
            i++;
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(bm.M(16.0f) + max);
        this.f.setTranslationY(bm.M(52.0f) + max);
        fz3 fz3Var = this.b;
        fz3Var.i3 = max + fz3Var.getPaddingTop();
        fz3Var.j3 = fz3Var.getHeight() - fz3Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = a04.y1;
        a04 a04Var = this.s;
        int i4 = a04Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(bm.M(16.0f));
        this.f.setTranslationY(bm.M(52.0f));
        int M = bm.M(5.0f);
        int M2 = bm.M(102.0f);
        int M3 = bm.M(5.0f);
        int i5 = bm.n;
        if (a04Var.o1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, bm.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
