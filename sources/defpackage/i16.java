package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class i16 {
    public static final i83 B = new i83(0.0d, 0.5d, 0.0d, 1.0d);
    public v21 A;
    public final nq9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public jw8 g;
    public jw8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final gua s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final jw8[] m = new jw8[3];
    public final float[] u = new float[2];
    public final f16 y = new f16(this, (byte) 1);

    public i16(nq9 nq9Var) {
        this.a = nq9Var;
        Context context = nq9Var.getContext();
        gp3 gp3Var = new gp3(this, (byte) 20);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.dua.run():void");
            }
        };
        obj.f = context;
        obj.e = gp3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        gua.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.dua.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(r21 r21Var, boolean z, hq9 hq9Var) {
        Object obj;
        mq9 mq9Var;
        if (this.l) {
            nq9 nq9Var = this.a;
            if (!nq9Var.getPainting().G && this.g != null) {
                if (r21Var == null) {
                    obj = nq9Var.getCurrentBrush();
                } else {
                    obj = r21Var;
                }
                if ((obj instanceof q21) || (obj instanceof s21)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof r21) {
                    nq9Var.getPainting().E = false;
                }
                sc8 painting = nq9Var.getPainting();
                painting.f.f(new pc8(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (mq9Var = nq9Var.a) != null) {
                    mq9Var.A0();
                }
                g4b g4bVar = nq9Var.getPainting().g;
                jw8 jw8Var = this.g;
                float a = cff.a((float) jw8Var.a, (float) jw8Var.b, 0.0f, 0.0f);
                jw8 jw8Var2 = this.g;
                float max = Math.max(a, cff.a((float) jw8Var2.a, (float) jw8Var2.b, g4bVar.a, 0.0f));
                jw8 jw8Var3 = this.g;
                float a2 = cff.a((float) jw8Var3.a, (float) jw8Var3.b, 0.0f, g4bVar.b);
                jw8 jw8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, cff.a((float) jw8Var4.a, (float) jw8Var4.b, g4bVar.a, g4bVar.b))) / 0.84f;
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
                jw8 jw8Var5 = this.g;
                jw8 jw8Var6 = new jw8(jw8Var5.a, jw8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new ux1(this, jw8Var6, (v21) r4, max2));
                this.x.addListener(new h16(this, jw8Var6, max2, r4, z, hq9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(i83.h);
                this.x.start();
                if (z) {
                    uy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(tg8 tg8Var) {
        nq9 nq9Var = this.a;
        int currentColor = nq9Var.getCurrentColor();
        float currentWeight = nq9Var.getCurrentWeight();
        v21 currentBrush = nq9Var.getCurrentBrush();
        tg8Var.c = currentColor;
        tg8Var.d = currentWeight;
        tg8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        tg8Var.a = this.i;
        sc8 painting = nq9Var.getPainting();
        boolean z = this.f;
        g16 g16Var = new g16(this, tg8Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new ka7(painting, tg8Var, z, false, g16Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        jw8[] jw8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            jw8 jw8Var = jw8VarArr[0];
            jw8 jw8Var2 = jw8VarArr[1];
            jw8 jw8Var3 = jw8VarArr[2];
            if (jw8Var3 != null && jw8Var2 != null && jw8Var != null) {
                jw8 b = jw8Var2.b(jw8Var);
                jw8 b2 = jw8Var3.b(jw8Var2);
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
                    double d5 = (b2.a * d2) + (jw8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (jw8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double U1 = ((((b2.c * d2) + ((jw8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * cm.U1(f, 1.0f, dff.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    jw8 jw8Var4 = new jw8(d5, d6, U1);
                    if (this.c) {
                        jw8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(jw8Var4);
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
                jw8[] jw8VarArr2 = new jw8[vector.size()];
                vector.toArray(jw8VarArr2);
                b(new tg8(jw8VarArr2));
                System.arraycopy(jw8VarArr, 1, jw8VarArr, 0, 2);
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
        jw8[] jw8VarArr3 = new jw8[i];
        System.arraycopy(jw8VarArr, 0, jw8VarArr3, 0, i);
        b(new tg8(jw8VarArr3));
    }
}
