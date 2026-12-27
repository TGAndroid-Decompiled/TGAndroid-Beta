package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class h26 {
    public static final d93 B = new d93(0.0d, 0.5d, 0.0d, 1.0d);
    public p31 A;
    public final zr9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public rx8 g;
    public rx8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final ova s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final rx8[] m = new rx8[3];
    public final float[] u = new float[2];
    public final e26 y = new e26(this, (byte) 1);

    public h26(zr9 zr9Var) {
        this.a = zr9Var;
        Context context = zr9Var.getContext();
        eq3 eq3Var = new eq3(this, (byte) 20);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.lva.run():void");
            }
        };
        obj.f = context;
        obj.e = eq3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        ova.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.lva.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(l31 l31Var, boolean z, tr9 tr9Var) {
        Object obj;
        yr9 yr9Var;
        if (this.l) {
            zr9 zr9Var = this.a;
            if (!zr9Var.getPainting().G && this.g != null) {
                if (l31Var == null) {
                    obj = zr9Var.getCurrentBrush();
                } else {
                    obj = l31Var;
                }
                if ((obj instanceof k31) || (obj instanceof m31)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof l31) {
                    zr9Var.getPainting().E = false;
                }
                ce8 painting = zr9Var.getPainting();
                painting.f.f(new zd8(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (yr9Var = zr9Var.a) != null) {
                    yr9Var.L0();
                }
                v5b v5bVar = zr9Var.getPainting().g;
                rx8 rx8Var = this.g;
                float a = w0h.a((float) rx8Var.a, (float) rx8Var.b, 0.0f, 0.0f);
                rx8 rx8Var2 = this.g;
                float max = Math.max(a, w0h.a((float) rx8Var2.a, (float) rx8Var2.b, v5bVar.a, 0.0f));
                rx8 rx8Var3 = this.g;
                float a2 = w0h.a((float) rx8Var3.a, (float) rx8Var3.b, 0.0f, v5bVar.b);
                rx8 rx8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, w0h.a((float) rx8Var4.a, (float) rx8Var4.b, v5bVar.a, v5bVar.b))) / 0.84f;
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
                rx8 rx8Var5 = this.g;
                rx8 rx8Var6 = new rx8(rx8Var5.a, rx8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new oy1(this, rx8Var6, (p31) r4, max2));
                this.x.addListener(new g26(this, rx8Var6, max2, r4, z, tr9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(d93.h);
                this.x.start();
                if (z) {
                    oz0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(ai8 ai8Var) {
        zr9 zr9Var = this.a;
        int currentColor = zr9Var.getCurrentColor();
        float currentWeight = zr9Var.getCurrentWeight();
        p31 currentBrush = zr9Var.getCurrentBrush();
        ai8Var.c = currentColor;
        ai8Var.d = currentWeight;
        ai8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        ai8Var.a = this.i;
        ce8 painting = zr9Var.getPainting();
        boolean z = this.f;
        f26 f26Var = new f26(this, ai8Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new ob7(painting, ai8Var, z, false, f26Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        rx8[] rx8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            rx8 rx8Var = rx8VarArr[0];
            rx8 rx8Var2 = rx8VarArr[1];
            rx8 rx8Var3 = rx8VarArr[2];
            if (rx8Var3 != null && rx8Var2 != null && rx8Var != null) {
                rx8 b = rx8Var2.b(rx8Var);
                rx8 b2 = rx8Var3.b(rx8Var2);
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
                    double d5 = (b2.a * d2) + (rx8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (rx8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double V1 = ((((b2.c * d2) + ((rx8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * an.V1(f, 1.0f, x0h.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    rx8 rx8Var4 = new rx8(d5, d6, V1);
                    if (this.c) {
                        rx8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(rx8Var4);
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
                rx8[] rx8VarArr2 = new rx8[vector.size()];
                vector.toArray(rx8VarArr2);
                b(new ai8(rx8VarArr2));
                System.arraycopy(rx8VarArr, 1, rx8VarArr, 0, 2);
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
        rx8[] rx8VarArr3 = new rx8[i];
        System.arraycopy(rx8VarArr, 0, rx8VarArr3, 0, i);
        b(new ai8(rx8VarArr3));
    }
}
