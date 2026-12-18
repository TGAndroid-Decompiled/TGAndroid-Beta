package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class k24 extends f24 {
    public final z14 b;
    public final j24 c;
    public final tg5 d;
    public final h24 e;
    public final o24 f;
    public byte h;
    public float n;
    public boolean r;
    public final v24 s;

    public k24(v24 v24Var, Context context) {
        super(context);
        this.s = v24Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        z14 z14Var = new z14(context);
        this.b = z14Var;
        j24 j24Var = new j24(this);
        this.c = j24Var;
        z14Var.setAdapter(j24Var);
        tg5 tg5Var = new tg5(this.h);
        this.d = tg5Var;
        z14Var.setLayoutManager(tg5Var);
        z14Var.setClipToPadding(true);
        z14Var.setVerticalScrollBarEnabled(false);
        tg5Var.O = new ws0(this, (byte) 5);
        z14Var.setOnItemClickListener(new t(this, (byte) 23));
        z14Var.setOnScrollListener(new gs2(this, (byte) 8));
        pg3 pg3Var = new pg3();
        pg3Var.c = (short) 220;
        pg3Var.e = (short) 220;
        pg3Var.f = (short) 160;
        pg3Var.g = (short) 160;
        pg3Var.i = i83.g;
        z14Var.setItemAnimator(pg3Var);
        addView(z14Var, zdf.c(-1.0f, -1));
        int i = v24.B1;
        o24 o24Var = new o24(context, v24Var.K0);
        this.f = o24Var;
        o24Var.x = new ob2(this, (byte) 23);
        addView(o24Var, zdf.e(-1, -2, 48));
        h24 h24Var = new h24(this, context, v24Var.K0);
        this.e = h24Var;
        addView(h24Var, zdf.c(36.0f, -1));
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
        this.b.k3 = z;
        if (i == 0) {
            b = 8;
        } else {
            b = 5;
        }
        this.h = b;
        this.d.x1(b);
        boolean z2 = this.r;
        j24 j24Var = this.c;
        if (!z2) {
            j24Var.D(null);
        }
        v24 v24Var = this.s;
        int i3 = v24Var.l1;
        o24 o24Var = this.f;
        if (i3 >= 0) {
            o24Var.s = true;
            o24Var.e.setText("");
            o24Var.s = false;
            n24 n24Var = o24Var.h;
            if (n24Var != null) {
                n24Var.O1(v24Var.l1);
                o24Var.h.M1();
                if (o24Var.h.getSelectedCategory() != null) {
                    j24Var.L = o24Var.h.getSelectedCategory().a;
                    b24 b24Var = j24Var.Q;
                    cm.r(b24Var);
                    cm.f3(b24Var);
                }
            }
        } else if (!TextUtils.isEmpty(v24Var.k1)) {
            o24Var.e.setText(v24Var.k1);
            n24 n24Var2 = o24Var.h;
            if (n24Var2 != null) {
                n24Var2.P1(null);
                o24Var.h.N1();
            }
            cm.r(j24Var.Q);
            cm.f3(j24Var.Q);
        } else {
            o24Var.b();
        }
        o24Var.a(i, v24Var.s1);
        l47 d0 = l47.d0(v24Var.a);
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
            z14 z14Var = this.b;
            if (i >= z14Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = z14Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return y40.d(102.0f, childAt.getBottom(), 0);
            }
            i++;
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(cm.M(16.0f) + max);
        this.f.setTranslationY(cm.M(52.0f) + max);
        z14 z14Var = this.b;
        z14Var.l3 = max + z14Var.getPaddingTop();
        z14Var.m3 = z14Var.getHeight() - z14Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = v24.B1;
        v24 v24Var = this.s;
        int i4 = v24Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(cm.M(16.0f));
        this.f.setTranslationY(cm.M(52.0f));
        int M = cm.M(5.0f);
        int M2 = cm.M(102.0f);
        int M3 = cm.M(5.0f);
        int i5 = cm.n;
        if (v24Var.r1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, cm.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
