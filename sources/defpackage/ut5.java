package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ut5 {
    public static final j63 B = new j63(0.0d, 0.5d, 0.0d, 1.0d);
    public t11 A;
    public final yf9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public am8 g;
    public am8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final kia s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final am8[] m = new am8[3];
    public final float[] u = new float[2];
    public final rt5 y = new rt5(this, (byte) 1);

    public ut5(yf9 yf9Var) {
        this.a = yf9Var;
        Context context = yf9Var.getContext();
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.hia.run():void");
            }
        };
        obj.f = context;
        obj.e = wl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        kia.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.hia.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(p11 p11Var, boolean z, sf9 sf9Var) {
        Object obj;
        xf9 xf9Var;
        if (this.l) {
            yf9 yf9Var = this.a;
            if (!yf9Var.getPainting().G && this.g != null) {
                if (p11Var == null) {
                    obj = yf9Var.getCurrentBrush();
                } else {
                    obj = p11Var;
                }
                if ((obj instanceof o11) || (obj instanceof q11)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof p11) {
                    yf9Var.getPainting().E = false;
                }
                l28 painting = yf9Var.getPainting();
                painting.f.f(new i28(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (xf9Var = yf9Var.a) != null) {
                    xf9Var.E();
                }
                fsa fsaVar = yf9Var.getPainting().g;
                am8 am8Var = this.g;
                float a = xze.a((float) am8Var.a, (float) am8Var.b, 0.0f, 0.0f);
                am8 am8Var2 = this.g;
                float max = Math.max(a, xze.a((float) am8Var2.a, (float) am8Var2.b, fsaVar.a, 0.0f));
                am8 am8Var3 = this.g;
                float a2 = xze.a((float) am8Var3.a, (float) am8Var3.b, 0.0f, fsaVar.b);
                am8 am8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, xze.a((float) am8Var4.a, (float) am8Var4.b, fsaVar.a, fsaVar.b))) / 0.84f;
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
                am8 am8Var5 = this.g;
                am8 am8Var6 = new am8(am8Var5.a, am8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new tw1(this, am8Var6, (t11) r4, max2));
                this.x.addListener(new tt5(this, am8Var6, max2, r4, z, sf9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(j63.h);
                this.x.start();
                if (z) {
                    vx0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(i68 i68Var) {
        yf9 yf9Var = this.a;
        int currentColor = yf9Var.getCurrentColor();
        float currentWeight = yf9Var.getCurrentWeight();
        t11 currentBrush = yf9Var.getCurrentBrush();
        i68Var.c = currentColor;
        i68Var.d = currentWeight;
        i68Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        i68Var.a = this.i;
        l28 painting = yf9Var.getPainting();
        boolean z = this.f;
        st5 st5Var = new st5(this, i68Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new i27(painting, i68Var, z, false, st5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        am8[] am8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            am8 am8Var = am8VarArr[0];
            am8 am8Var2 = am8VarArr[1];
            am8 am8Var3 = am8VarArr[2];
            if (am8Var3 != null && am8Var2 != null && am8Var != null) {
                am8 b = am8Var2.b(am8Var);
                am8 b2 = am8Var3.b(am8Var2);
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
                    double d5 = (b2.a * d2) + (am8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (am8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double S1 = ((((b2.c * d2) + ((am8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * ol.S1(f, 1.0f, yze.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    am8 am8Var4 = new am8(d5, d6, S1);
                    if (this.c) {
                        am8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(am8Var4);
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
                am8[] am8VarArr2 = new am8[vector.size()];
                vector.toArray(am8VarArr2);
                b(new i68(am8VarArr2));
                System.arraycopy(am8VarArr, 1, am8VarArr, 0, 2);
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
        am8[] am8VarArr3 = new am8[i];
        System.arraycopy(am8VarArr, 0, am8VarArr3, 0, i);
        b(new i68(am8VarArr3));
    }
}
