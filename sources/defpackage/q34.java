package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class q34 extends l34 {
    public final f34 b;
    public final p34 c;
    public final wh5 d;
    public final n34 e;
    public final u34 f;
    public byte h;
    public float n;
    public boolean r;
    public final b44 s;

    public q34(b44 b44Var, Context context) {
        super(context);
        this.s = b44Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        f34 f34Var = new f34(context);
        this.b = f34Var;
        p34 p34Var = new p34(this);
        this.c = p34Var;
        f34Var.setAdapter(p34Var);
        wh5 wh5Var = new wh5(this.h);
        this.d = wh5Var;
        f34Var.setLayoutManager(wh5Var);
        f34Var.setClipToPadding(true);
        f34Var.setVerticalScrollBarEnabled(false);
        wh5Var.O = new vt0(this, (byte) 5);
        f34Var.setOnItemClickListener(new t(this, (byte) 24));
        f34Var.setOnScrollListener(new zs2(this, (byte) 9));
        rh3 rh3Var = new rh3();
        rh3Var.c = (short) 220;
        rh3Var.e = (short) 220;
        rh3Var.f = (short) 160;
        rh3Var.g = (short) 160;
        rh3Var.i = k93.g;
        f34Var.setItemAnimator(rh3Var);
        addView(f34Var, eff.c(-1.0f, -1));
        int i = b44.B1;
        u34 u34Var = new u34(context, b44Var.K0);
        this.f = u34Var;
        u34Var.x = new nc2(this, (byte) 23);
        addView(u34Var, eff.e(-1, -2, 48));
        n34 n34Var = new n34(this, context, b44Var.K0);
        this.e = n34Var;
        addView(n34Var, eff.c(36.0f, -1));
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
        p34 p34Var = this.c;
        if (!z2) {
            p34Var.D(null);
        }
        b44 b44Var = this.s;
        int i3 = b44Var.l1;
        u34 u34Var = this.f;
        if (i3 >= 0) {
            u34Var.s = true;
            u34Var.e.setText("");
            u34Var.s = false;
            t34 t34Var = u34Var.h;
            if (t34Var != null) {
                t34Var.Q1(b44Var.l1);
                u34Var.h.O1();
                if (u34Var.h.getSelectedCategory() != null) {
                    p34Var.L = u34Var.h.getSelectedCategory().a;
                    b24 b24Var = p34Var.Q;
                    cn.r(b24Var);
                    cn.g3(b24Var);
                }
            }
        } else if (!TextUtils.isEmpty(b44Var.k1)) {
            u34Var.e.setText(b44Var.k1);
            t34 t34Var2 = u34Var.h;
            if (t34Var2 != null) {
                t34Var2.R1(null);
                u34Var.h.P1();
            }
            cn.r(p34Var.Q);
            cn.g3(p34Var.Q);
        } else {
            u34Var.b();
        }
        u34Var.a(i, b44Var.s1);
        i57 e0 = i57.e0(b44Var.a);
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
            f34 f34Var = this.b;
            if (i >= f34Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = f34Var.getChildAt(i).getTag();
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
        f34 f34Var = this.b;
        f34Var.k3 = max + f34Var.getPaddingTop();
        f34Var.l3 = f34Var.getHeight() - f34Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = b44.B1;
        b44 b44Var = this.s;
        int i4 = b44Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(cn.M(16.0f));
        this.f.setTranslationY(cn.M(52.0f));
        int M = cn.M(5.0f);
        int M2 = cn.M(102.0f);
        int M3 = cn.M(5.0f);
        int i5 = cn.n;
        if (b44Var.r1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, cn.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
