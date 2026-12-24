package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class p26 {
    public static final m93 B = new m93(0.0d, 0.5d, 0.0d, 1.0d);
    public v31 A;
    public final fs9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public wx8 g;
    public wx8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final wva s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final wx8[] m = new wx8[3];
    public final float[] u = new float[2];
    public final m26 y = new m26(this, (byte) 1);

    public p26(fs9 fs9Var) {
        this.a = fs9Var;
        Context context = fs9Var.getContext();
        lq3 lq3Var = new lq3(this, (byte) 20);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tva.run():void");
            }
        };
        obj.f = context;
        obj.e = lq3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        wva.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tva.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(r31 r31Var, boolean z, zr9 zr9Var) {
        Object obj;
        es9 es9Var;
        if (this.l) {
            fs9 fs9Var = this.a;
            if (!fs9Var.getPainting().G && this.g != null) {
                if (r31Var == null) {
                    obj = fs9Var.getCurrentBrush();
                } else {
                    obj = r31Var;
                }
                if ((obj instanceof q31) || (obj instanceof s31)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof r31) {
                    fs9Var.getPainting().E = false;
                }
                he8 painting = fs9Var.getPainting();
                painting.f.f(new ee8(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (es9Var = fs9Var.a) != null) {
                    es9Var.u0();
                }
                c6b c6bVar = fs9Var.getPainting().g;
                wx8 wx8Var = this.g;
                float a = phf.a((float) wx8Var.a, (float) wx8Var.b, 0.0f, 0.0f);
                wx8 wx8Var2 = this.g;
                float max = Math.max(a, phf.a((float) wx8Var2.a, (float) wx8Var2.b, c6bVar.a, 0.0f));
                wx8 wx8Var3 = this.g;
                float a2 = phf.a((float) wx8Var3.a, (float) wx8Var3.b, 0.0f, c6bVar.b);
                wx8 wx8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, phf.a((float) wx8Var4.a, (float) wx8Var4.b, c6bVar.a, c6bVar.b))) / 0.84f;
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
                wx8 wx8Var5 = this.g;
                wx8 wx8Var6 = new wx8(wx8Var5.a, wx8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new vy1(this, wx8Var6, (v31) r4, max2));
                this.x.addListener(new o26(this, wx8Var6, max2, r4, z, zr9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(m93.h);
                this.x.start();
                if (z) {
                    tz0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(fi8 fi8Var) {
        fs9 fs9Var = this.a;
        int currentColor = fs9Var.getCurrentColor();
        float currentWeight = fs9Var.getCurrentWeight();
        v31 currentBrush = fs9Var.getCurrentBrush();
        fi8Var.c = currentColor;
        fi8Var.d = currentWeight;
        fi8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        fi8Var.a = this.i;
        he8 painting = fs9Var.getPainting();
        boolean z = this.f;
        n26 n26Var = new n26(this, fi8Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new wb7(painting, fi8Var, z, false, n26Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        wx8[] wx8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            wx8 wx8Var = wx8VarArr[0];
            wx8 wx8Var2 = wx8VarArr[1];
            wx8 wx8Var3 = wx8VarArr[2];
            if (wx8Var3 != null && wx8Var2 != null && wx8Var != null) {
                wx8 b = wx8Var2.b(wx8Var);
                wx8 b2 = wx8Var3.b(wx8Var2);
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
                    double d5 = (b2.a * d2) + (wx8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (wx8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double V1 = ((((b2.c * d2) + ((wx8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * cn.V1(f, 1.0f, qhf.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    wx8 wx8Var4 = new wx8(d5, d6, V1);
                    if (this.c) {
                        wx8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(wx8Var4);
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
                wx8[] wx8VarArr2 = new wx8[vector.size()];
                vector.toArray(wx8VarArr2);
                b(new fi8(wx8VarArr2));
                System.arraycopy(wx8VarArr, 1, wx8VarArr, 0, 2);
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
        wx8[] wx8VarArr3 = new wx8[i];
        System.arraycopy(wx8VarArr, 0, wx8VarArr3, 0, i);
        b(new fi8(wx8VarArr3));
    }
}
