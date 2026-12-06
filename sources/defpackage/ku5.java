package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ku5 {
    public static final n63 B = new n63(0.0d, 0.5d, 0.0d, 1.0d);
    public z11 A;
    public final ph9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public pn8 g;
    public pn8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final dka s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final pn8[] m = new pn8[3];
    public final float[] u = new float[2];
    public final hu5 y = new hu5(this, (byte) 1);

    public ku5(ph9 ph9Var) {
        this.a = ph9Var;
        Context context = ph9Var.getContext();
        cm3 cm3Var = new cm3(this, (byte) 19);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.aka.run():void");
            }
        };
        obj.f = context;
        obj.e = cm3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        dka.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.aka.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(v11 v11Var, boolean z, jh9 jh9Var) {
        Object obj;
        oh9 oh9Var;
        if (this.l) {
            ph9 ph9Var = this.a;
            if (!ph9Var.getPainting().G && this.g != null) {
                if (v11Var == null) {
                    obj = ph9Var.getCurrentBrush();
                } else {
                    obj = v11Var;
                }
                if ((obj instanceof u11) || (obj instanceof w11)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof v11) {
                    ph9Var.getPainting().E = false;
                }
                a48 painting = ph9Var.getPainting();
                painting.f.f(new x38(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (oh9Var = ph9Var.a) != null) {
                    oh9Var.K();
                }
                fua fuaVar = ph9Var.getPainting().g;
                pn8 pn8Var = this.g;
                float a = s1f.a((float) pn8Var.a, (float) pn8Var.b, 0.0f, 0.0f);
                pn8 pn8Var2 = this.g;
                float max = Math.max(a, s1f.a((float) pn8Var2.a, (float) pn8Var2.b, fuaVar.a, 0.0f));
                pn8 pn8Var3 = this.g;
                float a2 = s1f.a((float) pn8Var3.a, (float) pn8Var3.b, 0.0f, fuaVar.b);
                pn8 pn8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, s1f.a((float) pn8Var4.a, (float) pn8Var4.b, fuaVar.a, fuaVar.b))) / 0.84f;
                ValueAnimator valueAnimator = this.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.r = null;
                }
                ValueAnimator valueAnimator2 = this.x;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                    this.x = null;
                }
                pn8 pn8Var5 = this.g;
                pn8 pn8Var6 = new pn8(pn8Var5.a, pn8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new yw1(this, pn8Var6, (z11) r4, max2));
                this.x.addListener(new ju5(this, pn8Var6, max2, r4, z, jh9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(n63.h);
                this.x.start();
                if (z) {
                    by0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(z78 z78Var) {
        ph9 ph9Var = this.a;
        int currentColor = ph9Var.getCurrentColor();
        float currentWeight = ph9Var.getCurrentWeight();
        z11 currentBrush = ph9Var.getCurrentBrush();
        z78Var.c = currentColor;
        z78Var.d = currentWeight;
        z78Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        z78Var.a = this.i;
        a48 painting = ph9Var.getPainting();
        boolean z = this.f;
        iu5 iu5Var = new iu5(this, z78Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new a37(painting, z78Var, z, false, iu5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        pn8[] pn8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            pn8 pn8Var = pn8VarArr[0];
            pn8 pn8Var2 = pn8VarArr[1];
            pn8 pn8Var3 = pn8VarArr[2];
            if (pn8Var3 != null && pn8Var2 != null && pn8Var != null) {
                pn8 b = pn8Var2.b(pn8Var);
                pn8 b2 = pn8Var3.b(pn8Var2);
                float f2 = 1.0f;
                int min = (int) Math.min(48.0d, Math.max(Math.floor(b.a(b2) / 1.0f), 24.0d));
                float f3 = 1.0f / min;
                int i2 = 0;
                float f4 = 0.0f;
                while (i2 < min) {
                    float f5 = f2 - f4;
                    double d = f5;
                    float f6 = f3;
                    double pow = Math.pow(d, 2.0d);
                    int i3 = i2;
                    double d2 = f4 * f4;
                    double d3 = f5 * f5;
                    double d4 = f4;
                    double d5 = (b2.a * d2) + (pn8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (pn8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double T1 = ((((b2.c * d2) + ((pn8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * ul.T1(f, 1.0f, t1f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    pn8 pn8Var4 = new pn8(d5, d6, T1);
                    if (this.c) {
                        pn8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(pn8Var4);
                    this.p += T1;
                    this.q += 1.0d;
                    f4 += f6;
                    f2 = 1.0f;
                    f3 = f6;
                    i2 = i3 + 1;
                }
                if (z) {
                    b2.d = true;
                }
                vector.add(b2);
                pn8[] pn8VarArr2 = new pn8[vector.size()];
                vector.toArray(pn8VarArr2);
                b(new z78(pn8VarArr2));
                System.arraycopy(pn8VarArr, 1, pn8VarArr, 0, 2);
                if (z) {
                    this.n = 0;
                    return;
                } else {
                    this.n = 2;
                    return;
                }
            }
            return;
        }
        pn8[] pn8VarArr3 = new pn8[i];
        System.arraycopy(pn8VarArr, 0, pn8VarArr3, 0, i);
        b(new z78(pn8VarArr3));
    }
}
