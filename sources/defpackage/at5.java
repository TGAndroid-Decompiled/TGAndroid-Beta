package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class at5 {
    public static final q53 B = new q53(0.0d, 0.5d, 0.0d, 1.0d);
    public h11 A;
    public final ff9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public hl8 g;
    public hl8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final rha s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final hl8[] m = new hl8[3];
    public final float[] u = new float[2];
    public final xs5 y = new xs5(this, (byte) 1);

    public at5(ff9 ff9Var) {
        this.a = ff9Var;
        Context context = ff9Var.getContext();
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.run():void");
            }
        };
        obj.f = context;
        obj.e = dl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        rha.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(d11 d11Var, boolean z, ze9 ze9Var) {
        Object obj;
        ef9 ef9Var;
        if (this.l) {
            ff9 ff9Var = this.a;
            if (!ff9Var.getPainting().G && this.g != null) {
                if (d11Var == null) {
                    obj = ff9Var.getCurrentBrush();
                } else {
                    obj = d11Var;
                }
                if ((obj instanceof c11) || (obj instanceof e11)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof d11) {
                    ff9Var.getPainting().E = false;
                }
                s18 painting = ff9Var.getPainting();
                painting.f.f(new p18(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (ef9Var = ff9Var.a) != null) {
                    ef9Var.w();
                }
                mra mraVar = ff9Var.getPainting().g;
                hl8 hl8Var = this.g;
                float a = wye.a((float) hl8Var.a, (float) hl8Var.b, 0.0f, 0.0f);
                hl8 hl8Var2 = this.g;
                float max = Math.max(a, wye.a((float) hl8Var2.a, (float) hl8Var2.b, mraVar.a, 0.0f));
                hl8 hl8Var3 = this.g;
                float a2 = wye.a((float) hl8Var3.a, (float) hl8Var3.b, 0.0f, mraVar.b);
                hl8 hl8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, wye.a((float) hl8Var4.a, (float) hl8Var4.b, mraVar.a, mraVar.b))) / 0.84f;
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
                hl8 hl8Var5 = this.g;
                hl8 hl8Var6 = new hl8(hl8Var5.a, hl8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new gw1(this, hl8Var6, (h11) r4, max2));
                this.x.addListener(new zs5(this, hl8Var6, max2, r4, z, ze9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(q53.h);
                this.x.start();
                if (z) {
                    jx0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(p58 p58Var) {
        ff9 ff9Var = this.a;
        int currentColor = ff9Var.getCurrentColor();
        float currentWeight = ff9Var.getCurrentWeight();
        h11 currentBrush = ff9Var.getCurrentBrush();
        p58Var.c = currentColor;
        p58Var.d = currentWeight;
        p58Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        p58Var.a = this.i;
        s18 painting = ff9Var.getPainting();
        boolean z = this.f;
        ys5 ys5Var = new ys5(this, p58Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new p17(painting, p58Var, z, false, ys5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        hl8[] hl8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            hl8 hl8Var = hl8VarArr[0];
            hl8 hl8Var2 = hl8VarArr[1];
            hl8 hl8Var3 = hl8VarArr[2];
            if (hl8Var3 != null && hl8Var2 != null && hl8Var != null) {
                hl8 b = hl8Var2.b(hl8Var);
                hl8 b2 = hl8Var3.b(hl8Var2);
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
                    double d5 = (b2.a * d2) + (hl8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (hl8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double S1 = ((((b2.c * d2) + ((hl8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * gl.S1(f, 1.0f, xye.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    hl8 hl8Var4 = new hl8(d5, d6, S1);
                    if (this.c) {
                        hl8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(hl8Var4);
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
                hl8[] hl8VarArr2 = new hl8[vector.size()];
                vector.toArray(hl8VarArr2);
                b(new p58(hl8VarArr2));
                System.arraycopy(hl8VarArr, 1, hl8VarArr, 0, 2);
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
        hl8[] hl8VarArr3 = new hl8[i];
        System.arraycopy(hl8VarArr, 0, hl8VarArr3, 0, i);
        b(new p58(hl8VarArr3));
    }
}
