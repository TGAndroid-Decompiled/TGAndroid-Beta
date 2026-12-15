package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class nw5 {
    public static final f73 B = new f73(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final rj9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public sp8 g;
    public sp8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final ima s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final sp8[] m = new sp8[3];
    public final float[] u = new float[2];
    public final kw5 y = new kw5(this, (byte) 1);

    public nw5(rj9 rj9Var) {
        this.a = rj9Var;
        Context context = rj9Var.getContext();
        bi3 bi3Var = new bi3(this, (byte) 21);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.fma.run():void");
            }
        };
        obj.f = context;
        obj.e = bi3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        ima.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.fma.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(a21 a21Var, boolean z, lj9 lj9Var) {
        Object obj;
        qj9 qj9Var;
        if (this.l) {
            rj9 rj9Var = this.a;
            if (!rj9Var.getPainting().G && this.g != null) {
                if (a21Var == null) {
                    obj = rj9Var.getCurrentBrush();
                } else {
                    obj = a21Var;
                }
                if ((obj instanceof z11) || (obj instanceof b21)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof a21) {
                    rj9Var.getPainting().E = false;
                }
                e68 painting = rj9Var.getPainting();
                painting.f.f(new b68(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (qj9Var = rj9Var.a) != null) {
                    qj9Var.h0();
                }
                kwa kwaVar = rj9Var.getPainting().g;
                sp8 sp8Var = this.g;
                float a = p4f.a((float) sp8Var.a, (float) sp8Var.b, 0.0f, 0.0f);
                sp8 sp8Var2 = this.g;
                float max = Math.max(a, p4f.a((float) sp8Var2.a, (float) sp8Var2.b, kwaVar.a, 0.0f));
                sp8 sp8Var3 = this.g;
                float a2 = p4f.a((float) sp8Var3.a, (float) sp8Var3.b, 0.0f, kwaVar.b);
                sp8 sp8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, p4f.a((float) sp8Var4.a, (float) sp8Var4.b, kwaVar.a, kwaVar.b))) / 0.84f;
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
                sp8 sp8Var5 = this.g;
                sp8 sp8Var6 = new sp8(sp8Var5.a, sp8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new ax1(this, sp8Var6, (e21) r4, max2));
                this.x.addListener(new mw5(this, sp8Var6, max2, r4, z, lj9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(f73.h);
                this.x.start();
                if (z) {
                    gy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(ca8 ca8Var) {
        rj9 rj9Var = this.a;
        int currentColor = rj9Var.getCurrentColor();
        float currentWeight = rj9Var.getCurrentWeight();
        e21 currentBrush = rj9Var.getCurrentBrush();
        ca8Var.c = currentColor;
        ca8Var.d = currentWeight;
        ca8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        ca8Var.a = this.i;
        e68 painting = rj9Var.getPainting();
        boolean z = this.f;
        lw5 lw5Var = new lw5(this, ca8Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new u47(painting, ca8Var, z, false, lw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        sp8[] sp8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            sp8 sp8Var = sp8VarArr[0];
            sp8 sp8Var2 = sp8VarArr[1];
            sp8 sp8Var3 = sp8VarArr[2];
            if (sp8Var3 != null && sp8Var2 != null && sp8Var != null) {
                sp8 b = sp8Var2.b(sp8Var);
                sp8 b2 = sp8Var3.b(sp8Var2);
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
                    double d5 = (b2.a * d2) + (sp8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (sp8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double U1 = ((((b2.c * d2) + ((sp8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.U1(f, 1.0f, q4f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    sp8 sp8Var4 = new sp8(d5, d6, U1);
                    if (this.c) {
                        sp8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(sp8Var4);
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
                sp8[] sp8VarArr2 = new sp8[vector.size()];
                vector.toArray(sp8VarArr2);
                b(new ca8(sp8VarArr2));
                System.arraycopy(sp8VarArr, 1, sp8VarArr, 0, 2);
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
        sp8[] sp8VarArr3 = new sp8[i];
        System.arraycopy(sp8VarArr, 0, sp8VarArr3, 0, i);
        b(new ca8(sp8VarArr3));
    }
}
