package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class du5 {
    public static final j63 B = new j63(0.0d, 0.5d, 0.0d, 1.0d);
    public u11 A;
    public final eh9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public in8 g;
    public in8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final sja s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final in8[] m = new in8[3];
    public final float[] u = new float[2];
    public final au5 y = new au5(this, (byte) 1);

    public du5(eh9 eh9Var) {
        this.a = eh9Var;
        Context context = eh9Var.getContext();
        wl3 wl3Var = new wl3(this, (byte) 19);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pja.run():void");
            }
        };
        obj.f = context;
        obj.e = wl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        sja.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pja.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(q11 q11Var, boolean z, yg9 yg9Var) {
        Object obj;
        dh9 dh9Var;
        if (this.l) {
            eh9 eh9Var = this.a;
            if (!eh9Var.getPainting().G && this.g != null) {
                if (q11Var == null) {
                    obj = eh9Var.getCurrentBrush();
                } else {
                    obj = q11Var;
                }
                if ((obj instanceof p11) || (obj instanceof r11)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof q11) {
                    eh9Var.getPainting().E = false;
                }
                u38 painting = eh9Var.getPainting();
                painting.f.f(new q38(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (dh9Var = eh9Var.a) != null) {
                    dh9Var.Q();
                }
                sta staVar = eh9Var.getPainting().g;
                in8 in8Var = this.g;
                float a = o1f.a((float) in8Var.a, (float) in8Var.b, 0.0f, 0.0f);
                in8 in8Var2 = this.g;
                float max = Math.max(a, o1f.a((float) in8Var2.a, (float) in8Var2.b, staVar.a, 0.0f));
                in8 in8Var3 = this.g;
                float a2 = o1f.a((float) in8Var3.a, (float) in8Var3.b, 0.0f, staVar.b);
                in8 in8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, o1f.a((float) in8Var4.a, (float) in8Var4.b, staVar.a, staVar.b))) / 0.84f;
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
                in8 in8Var5 = this.g;
                in8 in8Var6 = new in8(in8Var5.a, in8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new tw1(this, in8Var6, (u11) r4, max2));
                this.x.addListener(new cu5(this, in8Var6, max2, r4, z, yg9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(j63.h);
                this.x.start();
                if (z) {
                    wx0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(s78 s78Var) {
        eh9 eh9Var = this.a;
        int currentColor = eh9Var.getCurrentColor();
        float currentWeight = eh9Var.getCurrentWeight();
        u11 currentBrush = eh9Var.getCurrentBrush();
        s78Var.c = currentColor;
        s78Var.d = currentWeight;
        s78Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        s78Var.a = this.i;
        u38 painting = eh9Var.getPainting();
        boolean z = this.f;
        bu5 bu5Var = new bu5(this, s78Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new u27(painting, s78Var, z, false, bu5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        in8[] in8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            in8 in8Var = in8VarArr[0];
            in8 in8Var2 = in8VarArr[1];
            in8 in8Var3 = in8VarArr[2];
            if (in8Var3 != null && in8Var2 != null && in8Var != null) {
                in8 b = in8Var2.b(in8Var);
                in8 b2 = in8Var3.b(in8Var2);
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
                    double d5 = (b2.a * d2) + (in8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (in8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double T1 = ((((b2.c * d2) + ((in8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * pl.T1(f, 1.0f, p1f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    in8 in8Var4 = new in8(d5, d6, T1);
                    if (this.c) {
                        in8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(in8Var4);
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
                in8[] in8VarArr2 = new in8[vector.size()];
                vector.toArray(in8VarArr2);
                b(new s78(in8VarArr2));
                System.arraycopy(in8VarArr, 1, in8VarArr, 0, 2);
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
        in8[] in8VarArr3 = new in8[i];
        System.arraycopy(in8VarArr, 0, in8VarArr3, 0, i);
        b(new s78(in8VarArr3));
    }
}
