package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class rw5 {
    public static final h63 B = new h63(0.0d, 0.5d, 0.0d, 1.0d);
    public n21 A;
    public final ui9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public hp8 g;
    public hp8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final ela s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final hp8[] m = new hp8[3];
    public final float[] u = new float[2];
    public final ow5 y = new ow5(this, (byte) 1);

    public rw5(ui9 ui9Var) {
        this.a = ui9Var;
        Context context = ui9Var.getContext();
        en3 en3Var = new en3(this, (byte) 20);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.bla.run():void");
            }
        };
        obj.f = context;
        obj.e = en3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        ela.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.bla.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(j21 j21Var, boolean z, oi9 oi9Var) {
        Object obj;
        ti9 ti9Var;
        if (this.l) {
            ui9 ui9Var = this.a;
            if (!ui9Var.getPainting().G && this.g != null) {
                if (j21Var == null) {
                    obj = ui9Var.getCurrentBrush();
                } else {
                    obj = j21Var;
                }
                if ((obj instanceof i21) || (obj instanceof k21)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof j21) {
                    ui9Var.getPainting().E = false;
                }
                i68 painting = ui9Var.getPainting();
                painting.f.f(new f68(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (ti9Var = ui9Var.a) != null) {
                    ti9Var.N0();
                }
                uua uuaVar = ui9Var.getPainting().g;
                hp8 hp8Var = this.g;
                float a = srh.a((float) hp8Var.a, (float) hp8Var.b, 0.0f, 0.0f);
                hp8 hp8Var2 = this.g;
                float max = Math.max(a, srh.a((float) hp8Var2.a, (float) hp8Var2.b, uuaVar.a, 0.0f));
                hp8 hp8Var3 = this.g;
                float a2 = srh.a((float) hp8Var3.a, (float) hp8Var3.b, 0.0f, uuaVar.b);
                hp8 hp8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, srh.a((float) hp8Var4.a, (float) hp8Var4.b, uuaVar.a, uuaVar.b))) / 0.84f;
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
                hp8 hp8Var5 = this.g;
                hp8 hp8Var6 = new hp8(hp8Var5.a, hp8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new uw1(this, hp8Var6, (n21) r4, max2));
                this.x.addListener(new qw5(this, hp8Var6, max2, r4, z, oi9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(h63.h);
                this.x.start();
                if (z) {
                    oy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(ca8 ca8Var) {
        ui9 ui9Var = this.a;
        int currentColor = ui9Var.getCurrentColor();
        float currentWeight = ui9Var.getCurrentWeight();
        n21 currentBrush = ui9Var.getCurrentBrush();
        ca8Var.c = currentColor;
        ca8Var.d = currentWeight;
        ca8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        ca8Var.a = this.i;
        i68 painting = ui9Var.getPainting();
        boolean z = this.f;
        pw5 pw5Var = new pw5(this, ca8Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new r47(painting, ca8Var, z, false, pw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        hp8[] hp8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            hp8 hp8Var = hp8VarArr[0];
            hp8 hp8Var2 = hp8VarArr[1];
            hp8 hp8Var3 = hp8VarArr[2];
            if (hp8Var3 != null && hp8Var2 != null && hp8Var != null) {
                hp8 b = hp8Var2.b(hp8Var);
                hp8 b2 = hp8Var3.b(hp8Var2);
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
                    double d5 = (b2.a * d2) + (hp8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (hp8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double V1 = ((((b2.c * d2) + ((hp8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * nm.V1(f, 1.0f, trh.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    hp8 hp8Var4 = new hp8(d5, d6, V1);
                    if (this.c) {
                        hp8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(hp8Var4);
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
                hp8[] hp8VarArr2 = new hp8[vector.size()];
                vector.toArray(hp8VarArr2);
                b(new ca8(hp8VarArr2));
                System.arraycopy(hp8VarArr, 1, hp8VarArr, 0, 2);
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
        hp8[] hp8VarArr3 = new hp8[i];
        System.arraycopy(hp8VarArr, 0, hp8VarArr3, 0, i);
        b(new ca8(hp8VarArr3));
    }
}
