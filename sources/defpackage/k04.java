package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class k04 extends f04 {
    public final a04 b;
    public final j04 c;
    public final nd5 d;
    public final h04 e;
    public final o04 f;
    public byte h;
    public float n;
    public boolean r;
    public final v04 s;

    public k04(v04 v04Var, Context context) {
        super(context);
        this.s = v04Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        a04 a04Var = new a04(context);
        this.b = a04Var;
        j04 j04Var = new j04(this);
        this.c = j04Var;
        a04Var.setAdapter(j04Var);
        nd5 nd5Var = new nd5(this.h);
        this.d = nd5Var;
        a04Var.setLayoutManager(nd5Var);
        a04Var.setClipToPadding(true);
        a04Var.setVerticalScrollBarEnabled(false);
        nd5Var.O = new ts0(this, (byte) 5);
        a04Var.setOnItemClickListener(new t(this, (byte) 24));
        a04Var.setOnScrollListener(new eq2(this, (byte) 9));
        qe3 qe3Var = new qe3();
        qe3Var.c = (short) 220;
        qe3Var.e = (short) 220;
        qe3Var.f = (short) 160;
        qe3Var.g = (short) 160;
        qe3Var.i = h63.g;
        a04Var.setItemAnimator(qe3Var);
        addView(a04Var, nqh.c(-1.0f, -1));
        int i = v04.B1;
        o04 o04Var = new o04(context, v04Var.K0);
        this.f = o04Var;
        o04Var.x = new fa2(this, (byte) 23);
        addView(o04Var, nqh.e(-1, -2, 48));
        h04 h04Var = new h04(this, context, v04Var.K0);
        this.e = h04Var;
        addView(h04Var, nqh.c(36.0f, -1));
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
        j04 j04Var = this.c;
        if (!z2) {
            j04Var.D(null);
        }
        v04 v04Var = this.s;
        int i3 = v04Var.l1;
        o04 o04Var = this.f;
        if (i3 >= 0) {
            o04Var.s = true;
            o04Var.e.setText("");
            o04Var.s = false;
            n04 n04Var = o04Var.h;
            if (n04Var != null) {
                n04Var.Q1(v04Var.l1);
                o04Var.h.O1();
                if (o04Var.h.getSelectedCategory() != null) {
                    j04Var.L = o04Var.h.getSelectedCategory().a;
                    wy3 wy3Var = j04Var.Q;
                    nm.r(wy3Var);
                    nm.h3(wy3Var);
                }
            }
        } else if (!TextUtils.isEmpty(v04Var.k1)) {
            o04Var.e.setText(v04Var.k1);
            n04 n04Var2 = o04Var.h;
            if (n04Var2 != null) {
                n04Var2.R1(null);
                o04Var.h.P1();
            }
            nm.r(j04Var.Q);
            nm.h3(j04Var.Q);
        } else {
            o04Var.b();
        }
        o04Var.a(i, v04Var.s1);
        sy6 e0 = sy6.e0(v04Var.a);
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
            a04 a04Var = this.b;
            if (i >= a04Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = a04Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return h50.d(102.0f, childAt.getBottom(), 0);
            }
            i++;
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(nm.M(16.0f) + max);
        this.f.setTranslationY(nm.M(52.0f) + max);
        a04 a04Var = this.b;
        a04Var.k3 = max + a04Var.getPaddingTop();
        a04Var.l3 = a04Var.getHeight() - a04Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = v04.B1;
        v04 v04Var = this.s;
        int i4 = v04Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(nm.M(16.0f));
        this.f.setTranslationY(nm.M(52.0f));
        int M = nm.M(5.0f);
        int M2 = nm.M(102.0f);
        int M3 = nm.M(5.0f);
        int i5 = nm.n;
        if (v04Var.r1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, nm.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
