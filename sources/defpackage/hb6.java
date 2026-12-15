package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
public class hb6 {
    public final zl1 a;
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
    public final cyb p;

    public hb6(zl1 zl1Var, boolean z, cyb cybVar) {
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
        this.p = cybVar;
        this.a = zl1Var;
        paint2.setStrokeWidth(bm.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!xg0.B1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(zl1Var.h);
        paint.setStrokeWidth(bm.O(1.0f));
        paint.setStyle(style);
        paint.setColor(zl1Var.h);
        paint3.setStrokeWidth(bm.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(zl1Var.h);
        long[] jArr = zl1Var.a;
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
        zl1 zl1Var = this.a;
        int i2 = zl1Var.g;
        cyb cybVar = this.p;
        if (i2 >= 0 && gyb.d1(i2)) {
            i = gyb.u0(zl1Var.g, cybVar);
            this.m = i;
        } else {
            if (hp2.h(gyb.u0(gyb.X5, cybVar)) < 0.5d) {
                i = zl1Var.i;
            } else {
                i = zl1Var.h;
            }
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
