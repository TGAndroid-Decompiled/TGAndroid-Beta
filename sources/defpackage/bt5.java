package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class bt5 {
    public static final q53 B = new q53(0.0d, 0.5d, 0.0d, 1.0d);
    public h11 A;
    public final if9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public kl8 g;
    public kl8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final uha s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final kl8[] m = new kl8[3];
    public final float[] u = new float[2];
    public final ys5 y = new ys5(this, (byte) 1);

    public bt5(if9 if9Var) {
        this.a = if9Var;
        Context context = if9Var.getContext();
        dl3 dl3Var = new dl3(this, (byte) 19);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.rha.run():void");
            }
        };
        obj.f = context;
        obj.e = dl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        uha.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.rha.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(d11 d11Var, boolean z, cf9 cf9Var) {
        Object obj;
        hf9 hf9Var;
        if (this.l) {
            if9 if9Var = this.a;
            if (!if9Var.getPainting().G && this.g != null) {
                if (d11Var == null) {
                    obj = if9Var.getCurrentBrush();
                } else {
                    obj = d11Var;
                }
                if ((obj instanceof c11) || (obj instanceof e11)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof d11) {
                    if9Var.getPainting().E = false;
                }
                v18 painting = if9Var.getPainting();
                painting.f.f(new s18(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (hf9Var = if9Var.a) != null) {
                    hf9Var.w();
                }
                pra praVar = if9Var.getPainting().g;
                kl8 kl8Var = this.g;
                float a = zye.a((float) kl8Var.a, (float) kl8Var.b, 0.0f, 0.0f);
                kl8 kl8Var2 = this.g;
                float max = Math.max(a, zye.a((float) kl8Var2.a, (float) kl8Var2.b, praVar.a, 0.0f));
                kl8 kl8Var3 = this.g;
                float a2 = zye.a((float) kl8Var3.a, (float) kl8Var3.b, 0.0f, praVar.b);
                kl8 kl8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, zye.a((float) kl8Var4.a, (float) kl8Var4.b, praVar.a, praVar.b))) / 0.84f;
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
                kl8 kl8Var5 = this.g;
                kl8 kl8Var6 = new kl8(kl8Var5.a, kl8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new gw1(this, kl8Var6, (h11) r4, max2));
                this.x.addListener(new at5(this, kl8Var6, max2, r4, z, cf9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(q53.h);
                this.x.start();
                if (z) {
                    jx0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(r58 r58Var) {
        if9 if9Var = this.a;
        int currentColor = if9Var.getCurrentColor();
        float currentWeight = if9Var.getCurrentWeight();
        h11 currentBrush = if9Var.getCurrentBrush();
        r58Var.c = currentColor;
        r58Var.d = currentWeight;
        r58Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        r58Var.a = this.i;
        v18 painting = if9Var.getPainting();
        boolean z = this.f;
        zs5 zs5Var = new zs5(this, r58Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new q17(painting, r58Var, z, false, zs5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        kl8[] kl8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            kl8 kl8Var = kl8VarArr[0];
            kl8 kl8Var2 = kl8VarArr[1];
            kl8 kl8Var3 = kl8VarArr[2];
            if (kl8Var3 != null && kl8Var2 != null && kl8Var != null) {
                kl8 b = kl8Var2.b(kl8Var);
                kl8 b2 = kl8Var3.b(kl8Var2);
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
                    double d5 = (b2.a * d2) + (kl8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (kl8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double S1 = ((((b2.c * d2) + ((kl8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * gl.S1(f, 1.0f, aze.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    kl8 kl8Var4 = new kl8(d5, d6, S1);
                    if (this.c) {
                        kl8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(kl8Var4);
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
                kl8[] kl8VarArr2 = new kl8[vector.size()];
                vector.toArray(kl8VarArr2);
                b(new r58(kl8VarArr2));
                System.arraycopy(kl8VarArr, 1, kl8VarArr, 0, 2);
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
        kl8[] kl8VarArr3 = new kl8[i];
        System.arraycopy(kl8VarArr, 0, kl8VarArr3, 0, i);
        b(new r58(kl8VarArr3));
    }
}
