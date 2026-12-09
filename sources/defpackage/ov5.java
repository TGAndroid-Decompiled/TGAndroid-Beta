package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ov5 {
    public static final t63 B = new t63(0.0d, 0.5d, 0.0d, 1.0d);
    public e21 A;
    public final si9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public wo8 g;
    public wo8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final zka s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final wo8[] m = new wo8[3];
    public final float[] u = new float[2];
    public final lv5 y = new lv5(this, (byte) 1);

    public ov5(si9 si9Var) {
        this.a = si9Var;
        Context context = si9Var.getContext();
        gm3 gm3Var = new gm3(this, (byte) 19);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vka.run():void");
            }
        };
        obj.f = context;
        obj.e = gm3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        zka.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vka.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(a21 a21Var, boolean z, mi9 mi9Var) {
        Object obj;
        ri9 ri9Var;
        if (this.l) {
            si9 si9Var = this.a;
            if (!si9Var.getPainting().G && this.g != null) {
                if (a21Var == null) {
                    obj = si9Var.getCurrentBrush();
                } else {
                    obj = a21Var;
                }
                if ((obj instanceof z11) || (obj instanceof b21)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof a21) {
                    si9Var.getPainting().E = false;
                }
                i58 painting = si9Var.getPainting();
                painting.f.f(new f58(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (ri9Var = si9Var.a) != null) {
                    ri9Var.X();
                }
                cva cvaVar = si9Var.getPainting().g;
                wo8 wo8Var = this.g;
                float a = n2f.a((float) wo8Var.a, (float) wo8Var.b, 0.0f, 0.0f);
                wo8 wo8Var2 = this.g;
                float max = Math.max(a, n2f.a((float) wo8Var2.a, (float) wo8Var2.b, cvaVar.a, 0.0f));
                wo8 wo8Var3 = this.g;
                float a2 = n2f.a((float) wo8Var3.a, (float) wo8Var3.b, 0.0f, cvaVar.b);
                wo8 wo8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, n2f.a((float) wo8Var4.a, (float) wo8Var4.b, cvaVar.a, cvaVar.b))) / 0.84f;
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
                wo8 wo8Var5 = this.g;
                wo8 wo8Var6 = new wo8(wo8Var5.a, wo8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new cx1(this, wo8Var6, (e21) r4, max2));
                this.x.addListener(new nv5(this, wo8Var6, max2, r4, z, mi9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(t63.h);
                this.x.start();
                if (z) {
                    gy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(e98 e98Var) {
        si9 si9Var = this.a;
        int currentColor = si9Var.getCurrentColor();
        float currentWeight = si9Var.getCurrentWeight();
        e21 currentBrush = si9Var.getCurrentBrush();
        e98Var.c = currentColor;
        e98Var.d = currentWeight;
        e98Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        e98Var.a = this.i;
        i58 painting = si9Var.getPainting();
        boolean z = this.f;
        mv5 mv5Var = new mv5(this, e98Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new e47(painting, e98Var, z, false, mv5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        wo8[] wo8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            wo8 wo8Var = wo8VarArr[0];
            wo8 wo8Var2 = wo8VarArr[1];
            wo8 wo8Var3 = wo8VarArr[2];
            if (wo8Var3 != null && wo8Var2 != null && wo8Var != null) {
                wo8 b = wo8Var2.b(wo8Var);
                wo8 b2 = wo8Var3.b(wo8Var2);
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
                    double d5 = (b2.a * d2) + (wo8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (wo8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double U1 = ((((b2.c * d2) + ((wo8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.U1(f, 1.0f, r2f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    wo8 wo8Var4 = new wo8(d5, d6, U1);
                    if (this.c) {
                        wo8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(wo8Var4);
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
                wo8[] wo8VarArr2 = new wo8[vector.size()];
                vector.toArray(wo8VarArr2);
                b(new e98(wo8VarArr2));
                System.arraycopy(wo8VarArr, 1, wo8VarArr, 0, 2);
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
        wo8[] wo8VarArr3 = new wo8[i];
        System.arraycopy(wo8VarArr, 0, wo8VarArr3, 0, i);
        b(new e98(wo8VarArr3));
    }
}
