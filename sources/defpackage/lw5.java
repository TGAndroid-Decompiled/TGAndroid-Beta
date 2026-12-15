package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class lw5 {
    public static final f73 B = new f73(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final pj9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public qp8 g;
    public qp8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final gma s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final qp8[] m = new qp8[3];
    public final float[] u = new float[2];
    public final iw5 y = new iw5(this, (byte) 1);

    public lw5(pj9 pj9Var) {
        this.a = pj9Var;
        Context context = pj9Var.getContext();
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.dma.run():void");
            }
        };
        obj.f = context;
        obj.e = bi3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        gma.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.dma.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(a21 a21Var, boolean z, jj9 jj9Var) {
        Object obj;
        oj9 oj9Var;
        if (this.l) {
            pj9 pj9Var = this.a;
            if (!pj9Var.getPainting().G && this.g != null) {
                if (a21Var == null) {
                    obj = pj9Var.getCurrentBrush();
                } else {
                    obj = a21Var;
                }
                if ((obj instanceof z11) || (obj instanceof b21)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof a21) {
                    pj9Var.getPainting().E = false;
                }
                c68 painting = pj9Var.getPainting();
                painting.f.f(new z58(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (oj9Var = pj9Var.a) != null) {
                    oj9Var.h0();
                }
                iwa iwaVar = pj9Var.getPainting().g;
                qp8 qp8Var = this.g;
                float a = n4f.a((float) qp8Var.a, (float) qp8Var.b, 0.0f, 0.0f);
                qp8 qp8Var2 = this.g;
                float max = Math.max(a, n4f.a((float) qp8Var2.a, (float) qp8Var2.b, iwaVar.a, 0.0f));
                qp8 qp8Var3 = this.g;
                float a2 = n4f.a((float) qp8Var3.a, (float) qp8Var3.b, 0.0f, iwaVar.b);
                qp8 qp8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, n4f.a((float) qp8Var4.a, (float) qp8Var4.b, iwaVar.a, iwaVar.b))) / 0.84f;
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
                qp8 qp8Var5 = this.g;
                qp8 qp8Var6 = new qp8(qp8Var5.a, qp8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new ax1(this, qp8Var6, (e21) r4, max2));
                this.x.addListener(new kw5(this, qp8Var6, max2, r4, z, jj9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(f73.h);
                this.x.start();
                if (z) {
                    gy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(aa8 aa8Var) {
        pj9 pj9Var = this.a;
        int currentColor = pj9Var.getCurrentColor();
        float currentWeight = pj9Var.getCurrentWeight();
        e21 currentBrush = pj9Var.getCurrentBrush();
        aa8Var.c = currentColor;
        aa8Var.d = currentWeight;
        aa8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        aa8Var.a = this.i;
        c68 painting = pj9Var.getPainting();
        boolean z = this.f;
        jw5 jw5Var = new jw5(this, aa8Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new s47(painting, aa8Var, z, false, jw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        qp8[] qp8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            qp8 qp8Var = qp8VarArr[0];
            qp8 qp8Var2 = qp8VarArr[1];
            qp8 qp8Var3 = qp8VarArr[2];
            if (qp8Var3 != null && qp8Var2 != null && qp8Var != null) {
                qp8 b = qp8Var2.b(qp8Var);
                qp8 b2 = qp8Var3.b(qp8Var2);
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
                    double d5 = (b2.a * d2) + (qp8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (qp8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double U1 = ((((b2.c * d2) + ((qp8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.U1(f, 1.0f, o4f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    qp8 qp8Var4 = new qp8(d5, d6, U1);
                    if (this.c) {
                        qp8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(qp8Var4);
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
                qp8[] qp8VarArr2 = new qp8[vector.size()];
                vector.toArray(qp8VarArr2);
                b(new aa8(qp8VarArr2));
                System.arraycopy(qp8VarArr, 1, qp8VarArr, 0, 2);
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
        qp8[] qp8VarArr3 = new qp8[i];
        System.arraycopy(qp8VarArr, 0, qp8VarArr3, 0, i);
        b(new aa8(qp8VarArr3));
    }
}
