package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class l26 {
    public static final k93 B = new k93(0.0d, 0.5d, 0.0d, 1.0d);
    public t31 A;
    public final fr9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public ww8 g;
    public ww8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final wua s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final ww8[] m = new ww8[3];
    public final float[] u = new float[2];
    public final i26 y = new i26(this, (byte) 1);

    public l26(fr9 fr9Var) {
        this.a = fr9Var;
        Context context = fr9Var.getContext();
        jq3 jq3Var = new jq3(this, (byte) 20);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tua.run():void");
            }
        };
        obj.f = context;
        obj.e = jq3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        wua.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tua.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(p31 p31Var, boolean z, zq9 zq9Var) {
        Object obj;
        er9 er9Var;
        if (this.l) {
            fr9 fr9Var = this.a;
            if (!fr9Var.getPainting().G && this.g != null) {
                if (p31Var == null) {
                    obj = fr9Var.getCurrentBrush();
                } else {
                    obj = p31Var;
                }
                if ((obj instanceof o31) || (obj instanceof q31)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof p31) {
                    fr9Var.getPainting().E = false;
                }
                hd8 painting = fr9Var.getPainting();
                painting.f.f(new ed8(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (er9Var = fr9Var.a) != null) {
                    er9Var.t0();
                }
                d5b d5bVar = fr9Var.getPainting().g;
                ww8 ww8Var = this.g;
                float a = hgf.a((float) ww8Var.a, (float) ww8Var.b, 0.0f, 0.0f);
                ww8 ww8Var2 = this.g;
                float max = Math.max(a, hgf.a((float) ww8Var2.a, (float) ww8Var2.b, d5bVar.a, 0.0f));
                ww8 ww8Var3 = this.g;
                float a2 = hgf.a((float) ww8Var3.a, (float) ww8Var3.b, 0.0f, d5bVar.b);
                ww8 ww8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, hgf.a((float) ww8Var4.a, (float) ww8Var4.b, d5bVar.a, d5bVar.b))) / 0.84f;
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
                ww8 ww8Var5 = this.g;
                ww8 ww8Var6 = new ww8(ww8Var5.a, ww8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new ty1(this, ww8Var6, (t31) r4, max2));
                this.x.addListener(new k26(this, ww8Var6, max2, r4, z, zq9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(k93.h);
                this.x.start();
                if (z) {
                    sz0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(fh8 fh8Var) {
        fr9 fr9Var = this.a;
        int currentColor = fr9Var.getCurrentColor();
        float currentWeight = fr9Var.getCurrentWeight();
        t31 currentBrush = fr9Var.getCurrentBrush();
        fh8Var.c = currentColor;
        fh8Var.d = currentWeight;
        fh8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        fh8Var.a = this.i;
        hd8 painting = fr9Var.getPainting();
        boolean z = this.f;
        j26 j26Var = new j26(this, fh8Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new hb7(painting, fh8Var, z, false, j26Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        ww8[] ww8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            ww8 ww8Var = ww8VarArr[0];
            ww8 ww8Var2 = ww8VarArr[1];
            ww8 ww8Var3 = ww8VarArr[2];
            if (ww8Var3 != null && ww8Var2 != null && ww8Var != null) {
                ww8 b = ww8Var2.b(ww8Var);
                ww8 b2 = ww8Var3.b(ww8Var2);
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
                    double d5 = (b2.a * d2) + (ww8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (ww8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double V1 = ((((b2.c * d2) + ((ww8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * cn.V1(f, 1.0f, igf.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    ww8 ww8Var4 = new ww8(d5, d6, V1);
                    if (this.c) {
                        ww8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(ww8Var4);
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
                ww8[] ww8VarArr2 = new ww8[vector.size()];
                vector.toArray(ww8VarArr2);
                b(new fh8(ww8VarArr2));
                System.arraycopy(ww8VarArr, 1, ww8VarArr, 0, 2);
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
        ww8[] ww8VarArr3 = new ww8[i];
        System.arraycopy(ww8VarArr, 0, ww8VarArr3, 0, i);
        b(new fh8(ww8VarArr3));
    }
}
