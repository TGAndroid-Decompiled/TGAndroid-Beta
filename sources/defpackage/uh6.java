package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
public class uh6 {
    public final tn1 a;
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
    public final h8c p;

    public uh6(tn1 tn1Var, boolean z, h8c h8cVar) {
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
        this.p = h8cVar;
        this.a = tn1Var;
        paint2.setStrokeWidth(cn.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!ji0.E1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(tn1Var.h);
        paint.setStrokeWidth(cn.O(1.0f));
        paint.setStyle(style);
        paint.setColor(tn1Var.h);
        paint3.setStrokeWidth(cn.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(tn1Var.h);
        long[] jArr = tn1Var.a;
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
        tn1 tn1Var = this.a;
        int i2 = tn1Var.g;
        h8c h8cVar = this.p;
        if (i2 >= 0 && l8c.e1(i2)) {
            i = l8c.u0(tn1Var.g, h8cVar);
            this.m = i;
        } else {
            if (or2.h(l8c.u0(l8c.X5, h8cVar)) < 0.5d) {
                i = tn1Var.i;
            } else {
                i = tn1Var.h;
            }
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
