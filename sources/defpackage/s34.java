package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class s34 extends n34 {
    public final h34 b;
    public final r34 c;
    public final ai5 d;
    public final p34 e;
    public final w34 f;
    public byte h;
    public float n;
    public boolean r;
    public final d44 s;

    public s34(d44 d44Var, Context context) {
        super(context);
        this.s = d44Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        h34 h34Var = new h34(context);
        this.b = h34Var;
        r34 r34Var = new r34(this);
        this.c = r34Var;
        h34Var.setAdapter(r34Var);
        ai5 ai5Var = new ai5(this.h);
        this.d = ai5Var;
        h34Var.setLayoutManager(ai5Var);
        h34Var.setClipToPadding(true);
        h34Var.setVerticalScrollBarEnabled(false);
        ai5Var.O = new wt0(this, (byte) 5);
        h34Var.setOnItemClickListener(new t(this, (byte) 24));
        h34Var.setOnScrollListener(new bt2(this, (byte) 9));
        th3 th3Var = new th3();
        th3Var.c = (short) 220;
        th3Var.e = (short) 220;
        th3Var.f = (short) 160;
        th3Var.g = (short) 160;
        th3Var.i = m93.g;
        h34Var.setItemAnimator(th3Var);
        addView(h34Var, mgf.c(-1.0f, -1));
        int i = d44.B1;
        w34 w34Var = new w34(context, d44Var.K0);
        this.f = w34Var;
        w34Var.x = new pc2(this, (byte) 23);
        addView(w34Var, mgf.e(-1, -2, 48));
        p34 p34Var = new p34(this, context, d44Var.K0);
        this.e = p34Var;
        addView(p34Var, mgf.c(36.0f, -1));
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
        this.b.j3 = z;
        if (i == 0) {
            b = 8;
        } else {
            b = 5;
        }
        this.h = b;
        this.d.x1(b);
        boolean z2 = this.r;
        r34 r34Var = this.c;
        if (!z2) {
            r34Var.D(null);
        }
        d44 d44Var = this.s;
        int i3 = d44Var.l1;
        w34 w34Var = this.f;
        if (i3 >= 0) {
            w34Var.s = true;
            w34Var.e.setText("");
            w34Var.s = false;
            v34 v34Var = w34Var.h;
            if (v34Var != null) {
                v34Var.P1(d44Var.l1);
                w34Var.h.N1();
                if (w34Var.h.getSelectedCategory() != null) {
                    r34Var.L = w34Var.h.getSelectedCategory().a;
                    j24 j24Var = r34Var.Q;
                    cn.r(j24Var);
                    cn.g3(j24Var);
                }
            }
        } else if (!TextUtils.isEmpty(d44Var.k1)) {
            w34Var.e.setText(d44Var.k1);
            v34 v34Var2 = w34Var.h;
            if (v34Var2 != null) {
                v34Var2.Q1(null);
                w34Var.h.O1();
            }
            cn.r(r34Var.Q);
            cn.g3(r34Var.Q);
        } else {
            w34Var.b();
        }
        w34Var.a(i, d44Var.s1);
        x57 e0 = x57.e0(d44Var.a);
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
            h34 h34Var = this.b;
            if (i >= h34Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = h34Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return y50.d(102.0f, childAt.getBottom(), 0);
            }
            i++;
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(cn.M(16.0f) + max);
        this.f.setTranslationY(cn.M(52.0f) + max);
        h34 h34Var = this.b;
        h34Var.k3 = max + h34Var.getPaddingTop();
        h34Var.l3 = h34Var.getHeight() - h34Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = d44.B1;
        d44 d44Var = this.s;
        int i4 = d44Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(cn.M(16.0f));
        this.f.setTranslationY(cn.M(52.0f));
        int M = cn.M(5.0f);
        int M2 = cn.M(102.0f);
        int M3 = cn.M(5.0f);
        int i5 = cn.n;
        if (d44Var.r1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, cn.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
