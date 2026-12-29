package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class tw5 {
    public static final i63 B = new i63(0.0d, 0.5d, 0.0d, 1.0d);
    public o21 A;
    public final mk9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public zq8 g;
    public zq8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final ana s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final zq8[] m = new zq8[3];
    public final float[] u = new float[2];
    public final qw5 y = new qw5(this, (byte) 1);

    public tw5(mk9 mk9Var) {
        this.a = mk9Var;
        Context context = mk9Var.getContext();
        fn3 fn3Var = new fn3(this, (byte) 20);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.wma.run():void");
            }
        };
        obj.f = context;
        obj.e = fn3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        ana.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.wma.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(k21 k21Var, boolean z, gk9 gk9Var) {
        Object obj;
        lk9 lk9Var;
        if (this.l) {
            mk9 mk9Var = this.a;
            if (!mk9Var.getPainting().G && this.g != null) {
                if (k21Var == null) {
                    obj = mk9Var.getCurrentBrush();
                } else {
                    obj = k21Var;
                }
                if ((obj instanceof j21) || (obj instanceof l21)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof k21) {
                    mk9Var.getPainting().E = false;
                }
                a88 painting = mk9Var.getPainting();
                painting.f.f(new x78(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (lk9Var = mk9Var.a) != null) {
                    lk9Var.N0();
                }
                owa owaVar = mk9Var.getPainting().g;
                zq8 zq8Var = this.g;
                float a = lvh.a((float) zq8Var.a, (float) zq8Var.b, 0.0f, 0.0f);
                zq8 zq8Var2 = this.g;
                float max = Math.max(a, lvh.a((float) zq8Var2.a, (float) zq8Var2.b, owaVar.a, 0.0f));
                zq8 zq8Var3 = this.g;
                float a2 = lvh.a((float) zq8Var3.a, (float) zq8Var3.b, 0.0f, owaVar.b);
                zq8 zq8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, lvh.a((float) zq8Var4.a, (float) zq8Var4.b, owaVar.a, owaVar.b))) / 0.84f;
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
                zq8 zq8Var5 = this.g;
                zq8 zq8Var6 = new zq8(zq8Var5.a, zq8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new uw1(this, zq8Var6, (o21) r4, max2));
                this.x.addListener(new sw5(this, zq8Var6, max2, r4, z, gk9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(i63.h);
                this.x.start();
                if (z) {
                    oy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(ub8 ub8Var) {
        mk9 mk9Var = this.a;
        int currentColor = mk9Var.getCurrentColor();
        float currentWeight = mk9Var.getCurrentWeight();
        o21 currentBrush = mk9Var.getCurrentBrush();
        ub8Var.c = currentColor;
        ub8Var.d = currentWeight;
        ub8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        ub8Var.a = this.i;
        a88 painting = mk9Var.getPainting();
        boolean z = this.f;
        rw5 rw5Var = new rw5(this, ub8Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new a67(painting, ub8Var, z, false, rw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        zq8[] zq8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            zq8 zq8Var = zq8VarArr[0];
            zq8 zq8Var2 = zq8VarArr[1];
            zq8 zq8Var3 = zq8VarArr[2];
            if (zq8Var3 != null && zq8Var2 != null && zq8Var != null) {
                zq8 b = zq8Var2.b(zq8Var);
                zq8 b2 = zq8Var3.b(zq8Var2);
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
                    double d5 = (b2.a * d2) + (zq8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (zq8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double V1 = ((((b2.c * d2) + ((zq8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * nm.V1(f, 1.0f, mvh.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    zq8 zq8Var4 = new zq8(d5, d6, V1);
                    if (this.c) {
                        zq8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(zq8Var4);
                    this.p += V1;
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
                zq8[] zq8VarArr2 = new zq8[vector.size()];
                vector.toArray(zq8VarArr2);
                b(new ub8(zq8VarArr2));
                System.arraycopy(zq8VarArr, 1, zq8VarArr, 0, 2);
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
        zq8[] zq8VarArr3 = new zq8[i];
        System.arraycopy(zq8VarArr, 0, zq8VarArr3, 0, i);
        b(new ub8(zq8VarArr3));
    }
}
