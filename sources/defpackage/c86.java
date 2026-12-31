package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
public class c86 {
    public final kl1 a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Path e;
    public final Path f;
    public final Path g;
    public ValueAnimator h;
    public ValueAnimator i;
    public int j;
    public final float[] k;
    public final float[] l;
    public int m;
    public boolean n;
    public float o;
    public final wue p;

    public c86(kl1 kl1Var, boolean z, wue wueVar) {
        int i;
        int i2;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.e = new Path();
        this.f = new Path();
        this.g = new Path();
        this.n = true;
        this.o = 1.0f;
        this.p = wueVar;
        this.a = kl1Var;
        paint2.setStrokeWidth(pm.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!hh0.E1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(kl1Var.h);
        paint.setStrokeWidth(pm.O(1.0f));
        paint.setStyle(style);
        paint.setColor(kl1Var.h);
        paint3.setStrokeWidth(pm.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(kl1Var.h);
        long[] jArr = kl1Var.a;
        int length = jArr.length;
        if (z) {
            i = length << 3;
        } else {
            i = length << 2;
        }
        this.k = new float[i];
        int length2 = jArr.length;
        if (z) {
            i2 = length2 << 3;
        } else {
            i2 = length2 << 2;
        }
        this.l = new float[i2];
    }

    public void a() {
        int i;
        kl1 kl1Var = this.a;
        int i2 = kl1Var.g;
        wue wueVar = this.p;
        if (i2 >= 0 && ave.e1(i2)) {
            i = ave.u0(kl1Var.g, wueVar);
            this.m = i;
        } else {
            if (en2.h(ave.u0(ave.X5, wueVar)) < 0.5d) {
                i = kl1Var.i;
            } else {
                i = kl1Var.h;
            }
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
