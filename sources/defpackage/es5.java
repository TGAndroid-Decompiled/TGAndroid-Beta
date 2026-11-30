package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class es5 {
    public static final v43 B = new v43(0.0d, 0.5d, 0.0d, 1.0d);
    public w01 A;
    public final ee9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public fk8 g;
    public fk8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final qga s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final fk8[] m = new fk8[3];
    public final float[] u = new float[2];
    public final bs5 y = new bs5(this, (byte) 1);

    public es5(ee9 ee9Var) {
        this.a = ee9Var;
        Context context = ee9Var.getContext();
        lk3 lk3Var = new lk3(this, (byte) 19);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.nga.run():void");
            }
        };
        obj.f = context;
        obj.e = lk3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        qga.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.nga.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(s01 s01Var, boolean z, yd9 yd9Var) {
        Object obj;
        de9 de9Var;
        if (this.l) {
            ee9 ee9Var = this.a;
            if (!ee9Var.getPainting().G && this.g != null) {
                if (s01Var == null) {
                    obj = ee9Var.getCurrentBrush();
                } else {
                    obj = s01Var;
                }
                if ((obj instanceof r01) || (obj instanceof t01)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof s01) {
                    ee9Var.getPainting().E = false;
                }
                r08 painting = ee9Var.getPainting();
                painting.f.f(new o08(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (de9Var = ee9Var.a) != null) {
                    de9Var.B();
                }
                jqa jqaVar = ee9Var.getPainting().g;
                fk8 fk8Var = this.g;
                float a = vxe.a((float) fk8Var.a, (float) fk8Var.b, 0.0f, 0.0f);
                fk8 fk8Var2 = this.g;
                float max = Math.max(a, vxe.a((float) fk8Var2.a, (float) fk8Var2.b, jqaVar.a, 0.0f));
                fk8 fk8Var3 = this.g;
                float a2 = vxe.a((float) fk8Var3.a, (float) fk8Var3.b, 0.0f, jqaVar.b);
                fk8 fk8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, vxe.a((float) fk8Var4.a, (float) fk8Var4.b, jqaVar.a, jqaVar.b))) / 0.84f;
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
                fk8 fk8Var5 = this.g;
                fk8 fk8Var6 = new fk8(fk8Var5.a, fk8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new uv1(this, fk8Var6, (w01) r4, max2));
                this.x.addListener(new ds5(this, fk8Var6, max2, r4, z, yd9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(v43.h);
                this.x.start();
                if (z) {
                    yw0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(o48 o48Var) {
        ee9 ee9Var = this.a;
        int currentColor = ee9Var.getCurrentColor();
        float currentWeight = ee9Var.getCurrentWeight();
        w01 currentBrush = ee9Var.getCurrentBrush();
        o48Var.c = currentColor;
        o48Var.d = currentWeight;
        o48Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        o48Var.a = this.i;
        r08 painting = ee9Var.getPainting();
        boolean z = this.f;
        cs5 cs5Var = new cs5(this, o48Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new r07(painting, o48Var, z, false, cs5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        fk8[] fk8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            fk8 fk8Var = fk8VarArr[0];
            fk8 fk8Var2 = fk8VarArr[1];
            fk8 fk8Var3 = fk8VarArr[2];
            if (fk8Var3 != null && fk8Var2 != null && fk8Var != null) {
                fk8 b = fk8Var2.b(fk8Var);
                fk8 b2 = fk8Var3.b(fk8Var2);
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
                    double d5 = (b2.a * d2) + (fk8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (fk8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double S1 = ((((b2.c * d2) + ((fk8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * hl.S1(f, 1.0f, xxe.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    fk8 fk8Var4 = new fk8(d5, d6, S1);
                    if (this.c) {
                        fk8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(fk8Var4);
                    this.p += S1;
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
                fk8[] fk8VarArr2 = new fk8[vector.size()];
                vector.toArray(fk8VarArr2);
                b(new o48(fk8VarArr2));
                System.arraycopy(fk8VarArr, 1, fk8VarArr, 0, 2);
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
        fk8[] fk8VarArr3 = new fk8[i];
        System.arraycopy(fk8VarArr, 0, fk8VarArr3, 0, i);
        b(new o48(fk8VarArr3));
    }
}
