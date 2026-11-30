package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ar5 {
    public static final t43 B = new t43(0.0d, 0.5d, 0.0d, 1.0d);
    public w01 A;
    public final xc9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public xi8 g;
    public xi8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final kfa s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final xi8[] m = new xi8[3];
    public final float[] u = new float[2];
    public final xq5 y = new xq5(this, (byte) 1);

    public ar5(xc9 xc9Var) {
        this.a = xc9Var;
        Context context = xc9Var.getContext();
        ik3 ik3Var = new ik3(this, (byte) 19);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.hfa.run():void");
            }
        };
        obj.f = context;
        obj.e = ik3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        kfa.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.hfa.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(s01 s01Var, boolean z, rc9 rc9Var) {
        Object obj;
        wc9 wc9Var;
        if (this.l) {
            xc9 xc9Var = this.a;
            if (!xc9Var.getPainting().G && this.g != null) {
                if (s01Var == null) {
                    obj = xc9Var.getCurrentBrush();
                } else {
                    obj = s01Var;
                }
                if ((obj instanceof r01) || (obj instanceof t01)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof s01) {
                    xc9Var.getPainting().E = false;
                }
                kz7 painting = xc9Var.getPainting();
                painting.f.f(new hz7(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (wc9Var = xc9Var.a) != null) {
                    wc9Var.R();
                }
                cpa cpaVar = xc9Var.getPainting().g;
                xi8 xi8Var = this.g;
                float a = awe.a((float) xi8Var.a, (float) xi8Var.b, 0.0f, 0.0f);
                xi8 xi8Var2 = this.g;
                float max = Math.max(a, awe.a((float) xi8Var2.a, (float) xi8Var2.b, cpaVar.a, 0.0f));
                xi8 xi8Var3 = this.g;
                float a2 = awe.a((float) xi8Var3.a, (float) xi8Var3.b, 0.0f, cpaVar.b);
                xi8 xi8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, awe.a((float) xi8Var4.a, (float) xi8Var4.b, cpaVar.a, cpaVar.b))) / 0.84f;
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
                xi8 xi8Var5 = this.g;
                xi8 xi8Var6 = new xi8(xi8Var5.a, xi8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new uv1(this, xi8Var6, (w01) r4, max2));
                this.x.addListener(new zq5(this, xi8Var6, max2, r4, z, rc9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(t43.h);
                this.x.start();
                if (z) {
                    yw0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(h38 h38Var) {
        xc9 xc9Var = this.a;
        int currentColor = xc9Var.getCurrentColor();
        float currentWeight = xc9Var.getCurrentWeight();
        w01 currentBrush = xc9Var.getCurrentBrush();
        h38Var.c = currentColor;
        h38Var.d = currentWeight;
        h38Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        h38Var.a = this.i;
        kz7 painting = xc9Var.getPainting();
        boolean z = this.f;
        yq5 yq5Var = new yq5(this, h38Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new qz6(painting, h38Var, z, false, yq5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        xi8[] xi8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            xi8 xi8Var = xi8VarArr[0];
            xi8 xi8Var2 = xi8VarArr[1];
            xi8 xi8Var3 = xi8VarArr[2];
            if (xi8Var3 != null && xi8Var2 != null && xi8Var != null) {
                xi8 b = xi8Var2.b(xi8Var);
                xi8 b2 = xi8Var3.b(xi8Var2);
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
                    double d5 = (b2.a * d2) + (xi8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (xi8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double S1 = ((((b2.c * d2) + ((xi8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * gl.S1(f, 1.0f, bwe.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    xi8 xi8Var4 = new xi8(d5, d6, S1);
                    if (this.c) {
                        xi8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(xi8Var4);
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
                xi8[] xi8VarArr2 = new xi8[vector.size()];
                vector.toArray(xi8VarArr2);
                b(new h38(xi8VarArr2));
                System.arraycopy(xi8VarArr, 1, xi8VarArr, 0, 2);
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
        xi8[] xi8VarArr3 = new xi8[i];
        System.arraycopy(xi8VarArr, 0, xi8VarArr3, 0, i);
        b(new h38(xi8VarArr3));
    }
}
