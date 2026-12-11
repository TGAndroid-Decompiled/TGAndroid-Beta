package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class nv5 {
    public static final r63 B = new r63(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final ji9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public mo8 g;
    public mo8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final ska s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final mo8[] m = new mo8[3];
    public final float[] u = new float[2];
    public final kv5 y = new kv5(this, (byte) 1);

    public nv5(ji9 ji9Var) {
        this.a = ji9Var;
        Context context = ji9Var.getContext();
        fm3 fm3Var = new fm3(this, (byte) 19);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pka.run():void");
            }
        };
        obj.f = context;
        obj.e = fm3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        ska.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pka.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(a21 a21Var, boolean z, di9 di9Var) {
        Object obj;
        ii9 ii9Var;
        if (this.l) {
            ji9 ji9Var = this.a;
            if (!ji9Var.getPainting().G && this.g != null) {
                if (a21Var == null) {
                    obj = ji9Var.getCurrentBrush();
                } else {
                    obj = a21Var;
                }
                if ((obj instanceof z11) || (obj instanceof b21)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof a21) {
                    ji9Var.getPainting().E = false;
                }
                x48 painting = ji9Var.getPainting();
                painting.f.f(new t48(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (ii9Var = ji9Var.a) != null) {
                    ii9Var.L();
                }
                wua wuaVar = ji9Var.getPainting().g;
                mo8 mo8Var = this.g;
                float a = e2f.a((float) mo8Var.a, (float) mo8Var.b, 0.0f, 0.0f);
                mo8 mo8Var2 = this.g;
                float max = Math.max(a, e2f.a((float) mo8Var2.a, (float) mo8Var2.b, wuaVar.a, 0.0f));
                mo8 mo8Var3 = this.g;
                float a2 = e2f.a((float) mo8Var3.a, (float) mo8Var3.b, 0.0f, wuaVar.b);
                mo8 mo8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, e2f.a((float) mo8Var4.a, (float) mo8Var4.b, wuaVar.a, wuaVar.b))) / 0.84f;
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
                mo8 mo8Var5 = this.g;
                mo8 mo8Var6 = new mo8(mo8Var5.a, mo8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new zw1(this, mo8Var6, (e21) r4, max2));
                this.x.addListener(new mv5(this, mo8Var6, max2, r4, z, di9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(r63.h);
                this.x.start();
                if (z) {
                    gy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(u88 u88Var) {
        ji9 ji9Var = this.a;
        int currentColor = ji9Var.getCurrentColor();
        float currentWeight = ji9Var.getCurrentWeight();
        e21 currentBrush = ji9Var.getCurrentBrush();
        u88Var.c = currentColor;
        u88Var.d = currentWeight;
        u88Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        u88Var.a = this.i;
        x48 painting = ji9Var.getPainting();
        boolean z = this.f;
        lv5 lv5Var = new lv5(this, u88Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new s37(painting, u88Var, z, false, lv5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        mo8[] mo8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            mo8 mo8Var = mo8VarArr[0];
            mo8 mo8Var2 = mo8VarArr[1];
            mo8 mo8Var3 = mo8VarArr[2];
            if (mo8Var3 != null && mo8Var2 != null && mo8Var != null) {
                mo8 b = mo8Var2.b(mo8Var);
                mo8 b2 = mo8Var3.b(mo8Var2);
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
                    double d5 = (b2.a * d2) + (mo8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (mo8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double U1 = ((((b2.c * d2) + ((mo8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * am.U1(f, 1.0f, i2f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    mo8 mo8Var4 = new mo8(d5, d6, U1);
                    if (this.c) {
                        mo8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(mo8Var4);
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
                mo8[] mo8VarArr2 = new mo8[vector.size()];
                vector.toArray(mo8VarArr2);
                b(new u88(mo8VarArr2));
                System.arraycopy(mo8VarArr, 1, mo8VarArr, 0, 2);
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
        mo8[] mo8VarArr3 = new mo8[i];
        System.arraycopy(mo8VarArr, 0, mo8VarArr3, 0, i);
        b(new u88(mo8VarArr3));
    }
}
