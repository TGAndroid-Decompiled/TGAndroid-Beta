package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class iw5 {
    public static final f73 B = new f73(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final lj9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public mp8 g;
    public mp8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final cma s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final mp8[] m = new mp8[3];
    public final float[] u = new float[2];
    public final fw5 y = new fw5(this, (byte) 1);

    public iw5(lj9 lj9Var) {
        this.a = lj9Var;
        Context context = lj9Var.getContext();
        sm3 sm3Var = new sm3(this, (byte) 20);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.run():void");
            }
        };
        obj.f = context;
        obj.e = sm3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        cma.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(a21 a21Var, boolean z, fj9 fj9Var) {
        Object obj;
        kj9 kj9Var;
        if (this.l) {
            lj9 lj9Var = this.a;
            if (!lj9Var.getPainting().G && this.g != null) {
                if (a21Var == null) {
                    obj = lj9Var.getCurrentBrush();
                } else {
                    obj = a21Var;
                }
                if ((obj instanceof z11) || (obj instanceof b21)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof a21) {
                    lj9Var.getPainting().E = false;
                }
                y58 painting = lj9Var.getPainting();
                painting.f.f(new v58(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (kj9Var = lj9Var.a) != null) {
                    kj9Var.h0();
                }
                ewa ewaVar = lj9Var.getPainting().g;
                mp8 mp8Var = this.g;
                float a = b4f.a((float) mp8Var.a, (float) mp8Var.b, 0.0f, 0.0f);
                mp8 mp8Var2 = this.g;
                float max = Math.max(a, b4f.a((float) mp8Var2.a, (float) mp8Var2.b, ewaVar.a, 0.0f));
                mp8 mp8Var3 = this.g;
                float a2 = b4f.a((float) mp8Var3.a, (float) mp8Var3.b, 0.0f, ewaVar.b);
                mp8 mp8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, b4f.a((float) mp8Var4.a, (float) mp8Var4.b, ewaVar.a, ewaVar.b))) / 0.84f;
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
                mp8 mp8Var5 = this.g;
                mp8 mp8Var6 = new mp8(mp8Var5.a, mp8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new zw1(this, mp8Var6, (e21) r4, max2));
                this.x.addListener(new hw5(this, mp8Var6, max2, r4, z, fj9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(f73.h);
                this.x.start();
                if (z) {
                    gy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(w98 w98Var) {
        lj9 lj9Var = this.a;
        int currentColor = lj9Var.getCurrentColor();
        float currentWeight = lj9Var.getCurrentWeight();
        e21 currentBrush = lj9Var.getCurrentBrush();
        w98Var.c = currentColor;
        w98Var.d = currentWeight;
        w98Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        w98Var.a = this.i;
        y58 painting = lj9Var.getPainting();
        boolean z = this.f;
        gw5 gw5Var = new gw5(this, w98Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new o47(painting, w98Var, z, false, gw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        mp8[] mp8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            mp8 mp8Var = mp8VarArr[0];
            mp8 mp8Var2 = mp8VarArr[1];
            mp8 mp8Var3 = mp8VarArr[2];
            if (mp8Var3 != null && mp8Var2 != null && mp8Var != null) {
                mp8 b = mp8Var2.b(mp8Var);
                mp8 b2 = mp8Var3.b(mp8Var2);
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
                    double d5 = (b2.a * d2) + (mp8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (mp8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double U1 = ((((b2.c * d2) + ((mp8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.U1(f, 1.0f, c4f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    mp8 mp8Var4 = new mp8(d5, d6, U1);
                    if (this.c) {
                        mp8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(mp8Var4);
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
                mp8[] mp8VarArr2 = new mp8[vector.size()];
                vector.toArray(mp8VarArr2);
                b(new w98(mp8VarArr2));
                System.arraycopy(mp8VarArr, 1, mp8VarArr, 0, 2);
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
        mp8[] mp8VarArr3 = new mp8[i];
        System.arraycopy(mp8VarArr, 0, mp8VarArr3, 0, i);
        b(new w98(mp8VarArr3));
    }
}
