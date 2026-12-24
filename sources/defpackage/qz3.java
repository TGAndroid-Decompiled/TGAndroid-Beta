package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class qz3 extends kz3 {
    public final fz3 b;
    public final pz3 c;
    public final jc5 d;
    public final mz3 e;
    public final uz3 f;
    public byte h;
    public float n;
    public boolean r;
    public final b04 s;

    public qz3(b04 b04Var, Context context) {
        super(context);
        this.s = b04Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        fz3 fz3Var = new fz3(context);
        this.b = fz3Var;
        pz3 pz3Var = new pz3(this);
        this.c = pz3Var;
        fz3Var.setAdapter(pz3Var);
        jc5 jc5Var = new jc5(this.h);
        this.d = jc5Var;
        fz3Var.setLayoutManager(jc5Var);
        fz3Var.setClipToPadding(true);
        fz3Var.setVerticalScrollBarEnabled(false);
        jc5Var.O = new es0(this, (byte) 5);
        fz3Var.setOnItemClickListener(new u(this, (byte) 23));
        fz3Var.setOnScrollListener(new zq2(this, (byte) 8));
        qe3 qe3Var = new qe3();
        qe3Var.c = (short) 220;
        qe3Var.e = (short) 220;
        qe3Var.f = (short) 160;
        qe3Var.g = (short) 160;
        qe3Var.i = a73.g;
        fz3Var.setItemAnimator(qe3Var);
        addView(fz3Var, o6f.c(-1.0f, -1));
        int i = b04.y1;
        uz3 uz3Var = new uz3(context, b04Var.H0);
        this.f = uz3Var;
        uz3Var.x = new ka2(this, (byte) 23);
        addView(uz3Var, o6f.e(-1, -2, 48));
        mz3 mz3Var = new mz3(this, context, b04Var.H0);
        this.e = mz3Var;
        addView(mz3Var, o6f.c(36.0f, -1));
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
        pz3 pz3Var = this.c;
        if (!z2) {
            pz3Var.D(null);
        }
        b04 b04Var = this.s;
        int i3 = b04Var.i1;
        uz3 uz3Var = this.f;
        if (i3 >= 0) {
            uz3Var.s = true;
            uz3Var.e.setText("");
            uz3Var.s = false;
            tz3 tz3Var = uz3Var.h;
            if (tz3Var != null) {
                tz3Var.P1(b04Var.i1);
                uz3Var.h.N1();
                if (uz3Var.h.getSelectedCategory() != null) {
                    pz3Var.I = uz3Var.h.getSelectedCategory().a;
                    nz3 nz3Var = pz3Var.N;
                    bm.r(nz3Var);
                    bm.g3(nz3Var);
                }
            }
        } else if (!TextUtils.isEmpty(b04Var.h1)) {
            uz3Var.e.setText(b04Var.h1);
            tz3 tz3Var2 = uz3Var.h;
            if (tz3Var2 != null) {
                tz3Var2.Q1(null);
                uz3Var.h.O1();
            }
            bm.r(pz3Var.N);
            bm.g3(pz3Var.N);
        } else {
            uz3Var.b();
        }
        uz3Var.a(i, b04Var.p1);
        uz6 e0 = uz6.e0(b04Var.a);
        if (i == 0) {
            i2 = 5;
        }
        e0.E(i2);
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
        fz3Var.h3 = max + fz3Var.getPaddingTop();
        fz3Var.i3 = fz3Var.getHeight() - fz3Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = b04.y1;
        b04 b04Var = this.s;
        int i4 = b04Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(bm.M(16.0f));
        this.f.setTranslationY(bm.M(52.0f));
        int M = bm.M(5.0f);
        int M2 = bm.M(102.0f);
        int M3 = bm.M(5.0f);
        int i5 = bm.n;
        if (b04Var.o1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, bm.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
