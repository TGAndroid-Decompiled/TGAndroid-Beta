package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class kw5 {
    public static final f73 B = new f73(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final oj9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public pp8 g;
    public pp8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final fma s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final pp8[] m = new pp8[3];
    public final float[] u = new float[2];
    public final hw5 y = new hw5(this, (byte) 1);

    public kw5(oj9 oj9Var) {
        this.a = oj9Var;
        Context context = oj9Var.getContext();
        bi3 bi3Var = new bi3(this, (byte) 21);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.cma.run():void");
            }
        };
        obj.f = context;
        obj.e = bi3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        fma.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.cma.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(a21 a21Var, boolean z, ij9 ij9Var) {
        Object obj;
        nj9 nj9Var;
        if (this.l) {
            oj9 oj9Var = this.a;
            if (!oj9Var.getPainting().G && this.g != null) {
                if (a21Var == null) {
                    obj = oj9Var.getCurrentBrush();
                } else {
                    obj = a21Var;
                }
                if ((obj instanceof z11) || (obj instanceof b21)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof a21) {
                    oj9Var.getPainting().E = false;
                }
                b68 painting = oj9Var.getPainting();
                painting.f.f(new y58(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (nj9Var = oj9Var.a) != null) {
                    nj9Var.h0();
                }
                hwa hwaVar = oj9Var.getPainting().g;
                pp8 pp8Var = this.g;
                float a = l4f.a((float) pp8Var.a, (float) pp8Var.b, 0.0f, 0.0f);
                pp8 pp8Var2 = this.g;
                float max = Math.max(a, l4f.a((float) pp8Var2.a, (float) pp8Var2.b, hwaVar.a, 0.0f));
                pp8 pp8Var3 = this.g;
                float a2 = l4f.a((float) pp8Var3.a, (float) pp8Var3.b, 0.0f, hwaVar.b);
                pp8 pp8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, l4f.a((float) pp8Var4.a, (float) pp8Var4.b, hwaVar.a, hwaVar.b))) / 0.84f;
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
                pp8 pp8Var5 = this.g;
                pp8 pp8Var6 = new pp8(pp8Var5.a, pp8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new ax1(this, pp8Var6, (e21) r4, max2));
                this.x.addListener(new jw5(this, pp8Var6, max2, r4, z, ij9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(f73.h);
                this.x.start();
                if (z) {
                    gy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(z98 z98Var) {
        oj9 oj9Var = this.a;
        int currentColor = oj9Var.getCurrentColor();
        float currentWeight = oj9Var.getCurrentWeight();
        e21 currentBrush = oj9Var.getCurrentBrush();
        z98Var.c = currentColor;
        z98Var.d = currentWeight;
        z98Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        z98Var.a = this.i;
        b68 painting = oj9Var.getPainting();
        boolean z = this.f;
        iw5 iw5Var = new iw5(this, z98Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new r47(painting, z98Var, z, false, iw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        pp8[] pp8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            pp8 pp8Var = pp8VarArr[0];
            pp8 pp8Var2 = pp8VarArr[1];
            pp8 pp8Var3 = pp8VarArr[2];
            if (pp8Var3 != null && pp8Var2 != null && pp8Var != null) {
                pp8 b = pp8Var2.b(pp8Var);
                pp8 b2 = pp8Var3.b(pp8Var2);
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
                    double d5 = (b2.a * d2) + (pp8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (pp8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double U1 = ((((b2.c * d2) + ((pp8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.U1(f, 1.0f, m4f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    pp8 pp8Var4 = new pp8(d5, d6, U1);
                    if (this.c) {
                        pp8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(pp8Var4);
                    this.p += U1;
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
                pp8[] pp8VarArr2 = new pp8[vector.size()];
                vector.toArray(pp8VarArr2);
                b(new z98(pp8VarArr2));
                System.arraycopy(pp8VarArr, 1, pp8VarArr, 0, 2);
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
        pp8[] pp8VarArr3 = new pp8[i];
        System.arraycopy(pp8VarArr, 0, pp8VarArr3, 0, i);
        b(new z98(pp8VarArr3));
    }
}
