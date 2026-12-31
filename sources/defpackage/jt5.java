package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class jt5 {
    public static final t43 B = new t43(0.0d, 0.5d, 0.0d, 1.0d);
    public c21 A;
    public final cf9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public fm8 g;
    public fm8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final pga s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final fm8[] m = new fm8[3];
    public final float[] u = new float[2];
    public final gt5 y = new gt5(this, (byte) 1);

    public jt5(cf9 cf9Var) {
        this.a = cf9Var;
        Context context = cf9Var.getContext();
        ol3 ol3Var = new ol3(this, (byte) 20);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.lga.run():void");
            }
        };
        obj.f = context;
        obj.e = ol3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        pga.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.lga.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(y11 y11Var, boolean z, we9 we9Var) {
        Object obj;
        bf9 bf9Var;
        if (this.l) {
            cf9 cf9Var = this.a;
            if (!cf9Var.getPainting().G && this.g != null) {
                if (y11Var == null) {
                    obj = cf9Var.getCurrentBrush();
                } else {
                    obj = y11Var;
                }
                if ((obj instanceof x11) || (obj instanceof z11)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof y11) {
                    cf9Var.getPainting().E = false;
                }
                q38 painting = cf9Var.getPainting();
                painting.f.f(new n38(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (bf9Var = cf9Var.a) != null) {
                    bf9Var.C1();
                }
                xpa xpaVar = cf9Var.getPainting().g;
                fm8 fm8Var = this.g;
                float a = n3i.a((float) fm8Var.a, (float) fm8Var.b, 0.0f, 0.0f);
                fm8 fm8Var2 = this.g;
                float max = Math.max(a, n3i.a((float) fm8Var2.a, (float) fm8Var2.b, xpaVar.a, 0.0f));
                fm8 fm8Var3 = this.g;
                float a2 = n3i.a((float) fm8Var3.a, (float) fm8Var3.b, 0.0f, xpaVar.b);
                fm8 fm8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, n3i.a((float) fm8Var4.a, (float) fm8Var4.b, xpaVar.a, xpaVar.b))) / 0.84f;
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
                fm8 fm8Var5 = this.g;
                fm8 fm8Var6 = new fm8(fm8Var5.a, fm8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new sv1(this, fm8Var6, (c21) r4, max2));
                this.x.addListener(new it5(this, fm8Var6, max2, r4, z, we9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(t43.h);
                this.x.start();
                if (z) {
                    dy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(e78 e78Var) {
        cf9 cf9Var = this.a;
        int currentColor = cf9Var.getCurrentColor();
        float currentWeight = cf9Var.getCurrentWeight();
        c21 currentBrush = cf9Var.getCurrentBrush();
        e78Var.c = currentColor;
        e78Var.d = currentWeight;
        e78Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        e78Var.a = this.i;
        q38 painting = cf9Var.getPainting();
        boolean z = this.f;
        ht5 ht5Var = new ht5(this, e78Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new d27(painting, e78Var, z, false, ht5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        fm8[] fm8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            fm8 fm8Var = fm8VarArr[0];
            fm8 fm8Var2 = fm8VarArr[1];
            fm8 fm8Var3 = fm8VarArr[2];
            if (fm8Var3 != null && fm8Var2 != null && fm8Var != null) {
                fm8 b = fm8Var2.b(fm8Var);
                fm8 b2 = fm8Var3.b(fm8Var2);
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
                    double d5 = (b2.a * d2) + (fm8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (fm8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double V1 = ((((b2.c * d2) + ((fm8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * pm.V1(f, 1.0f, o3i.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    fm8 fm8Var4 = new fm8(d5, d6, V1);
                    if (this.c) {
                        fm8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(fm8Var4);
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
                fm8[] fm8VarArr2 = new fm8[vector.size()];
                vector.toArray(fm8VarArr2);
                b(new e78(fm8VarArr2));
                System.arraycopy(fm8VarArr, 1, fm8VarArr, 0, 2);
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
        fm8[] fm8VarArr3 = new fm8[i];
        System.arraycopy(fm8VarArr, 0, fm8VarArr3, 0, i);
        b(new e78(fm8VarArr3));
    }
}
