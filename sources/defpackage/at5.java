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
    public final jf9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public ll8 g;
    public ll8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final vha s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final ll8[] m = new ll8[3];
    public final float[] u = new float[2];
    public final xs5 y = new xs5(this, (byte) 1);

    public at5(jf9 jf9Var) {
        this.a = jf9Var;
        Context context = jf9Var.getContext();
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.sha.run():void");
            }
        };
        obj.f = context;
        obj.e = dl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        vha.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.sha.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(d11 d11Var, boolean z, df9 df9Var) {
        Object obj;
        if9 if9Var;
        if (this.l) {
            jf9 jf9Var = this.a;
            if (!jf9Var.getPainting().G && this.g != null) {
                if (d11Var == null) {
                    obj = jf9Var.getCurrentBrush();
                } else {
                    obj = d11Var;
                }
                if ((obj instanceof c11) || (obj instanceof e11)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof d11) {
                    jf9Var.getPainting().E = false;
                }
                w18 painting = jf9Var.getPainting();
                painting.f.f(new t18(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (if9Var = jf9Var.a) != null) {
                    if9Var.w();
                }
                qra qraVar = jf9Var.getPainting().g;
                ll8 ll8Var = this.g;
                float a = aze.a((float) ll8Var.a, (float) ll8Var.b, 0.0f, 0.0f);
                ll8 ll8Var2 = this.g;
                float max = Math.max(a, aze.a((float) ll8Var2.a, (float) ll8Var2.b, qraVar.a, 0.0f));
                ll8 ll8Var3 = this.g;
                float a2 = aze.a((float) ll8Var3.a, (float) ll8Var3.b, 0.0f, qraVar.b);
                ll8 ll8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, aze.a((float) ll8Var4.a, (float) ll8Var4.b, qraVar.a, qraVar.b))) / 0.84f;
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
                ll8 ll8Var5 = this.g;
                ll8 ll8Var6 = new ll8(ll8Var5.a, ll8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new gw1(this, ll8Var6, (h11) r4, max2));
                this.x.addListener(new zs5(this, ll8Var6, max2, r4, z, df9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(q53.h);
                this.x.start();
                if (z) {
                    jx0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(t58 t58Var) {
        jf9 jf9Var = this.a;
        int currentColor = jf9Var.getCurrentColor();
        float currentWeight = jf9Var.getCurrentWeight();
        h11 currentBrush = jf9Var.getCurrentBrush();
        t58Var.c = currentColor;
        t58Var.d = currentWeight;
        t58Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        t58Var.a = this.i;
        w18 painting = jf9Var.getPainting();
        boolean z = this.f;
        ys5 ys5Var = new ys5(this, t58Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new p17(painting, t58Var, z, false, ys5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        ll8[] ll8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            ll8 ll8Var = ll8VarArr[0];
            ll8 ll8Var2 = ll8VarArr[1];
            ll8 ll8Var3 = ll8VarArr[2];
            if (ll8Var3 != null && ll8Var2 != null && ll8Var != null) {
                ll8 b = ll8Var2.b(ll8Var);
                ll8 b2 = ll8Var3.b(ll8Var2);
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
                    double d5 = (b2.a * d2) + (ll8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (ll8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double S1 = ((((b2.c * d2) + ((ll8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * gl.S1(f, 1.0f, bze.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    ll8 ll8Var4 = new ll8(d5, d6, S1);
                    if (this.c) {
                        ll8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(ll8Var4);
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
                ll8[] ll8VarArr2 = new ll8[vector.size()];
                vector.toArray(ll8VarArr2);
                b(new t58(ll8VarArr2));
                System.arraycopy(ll8VarArr, 1, ll8VarArr, 0, 2);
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
        ll8[] ll8VarArr3 = new ll8[i];
        System.arraycopy(ll8VarArr, 0, ll8VarArr3, 0, i);
        b(new t58(ll8VarArr3));
    }
}
