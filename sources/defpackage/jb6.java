package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
public class jb6 {
    public final cm1 a;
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
    public final wie p;

    public jb6(cm1 cm1Var, boolean z, wie wieVar) {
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
        this.p = wieVar;
        this.a = cm1Var;
        paint2.setStrokeWidth(nm.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!nh0.E1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(cm1Var.h);
        paint.setStrokeWidth(nm.O(1.0f));
        paint.setStyle(style);
        paint.setColor(cm1Var.h);
        paint3.setStrokeWidth(nm.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(cm1Var.h);
        long[] jArr = cm1Var.a;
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
        cm1 cm1Var = this.a;
        int i2 = cm1Var.g;
        wie wieVar = this.p;
        if (i2 >= 0 && aje.e1(i2)) {
            i = aje.u0(cm1Var.g, wieVar);
            this.m = i;
        } else {
            if (ro2.h(aje.u0(aje.X5, wieVar)) < 0.5d) {
                i = cm1Var.i;
            } else {
                i = cm1Var.h;
            }
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
