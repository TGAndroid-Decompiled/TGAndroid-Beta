package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
public class sh6 {
    public final rn1 a;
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
    public final z6c p;

    public sh6(rn1 rn1Var, boolean z, z6c z6cVar) {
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
        this.p = z6cVar;
        this.a = rn1Var;
        paint2.setStrokeWidth(cn.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!ji0.E1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(rn1Var.h);
        paint.setStrokeWidth(cn.O(1.0f));
        paint.setStyle(style);
        paint.setColor(rn1Var.h);
        paint3.setStrokeWidth(cn.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(rn1Var.h);
        long[] jArr = rn1Var.a;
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
        rn1 rn1Var = this.a;
        int i2 = rn1Var.g;
        z6c z6cVar = this.p;
        if (i2 >= 0 && d7c.e1(i2)) {
            i = d7c.u0(rn1Var.g, z6cVar);
            this.m = i;
        } else {
            if (mr2.h(d7c.u0(d7c.X5, z6cVar)) < 0.5d) {
                i = rn1Var.i;
            } else {
                i = rn1Var.h;
            }
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
