package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
public class nb6 {
    public final dm1 a;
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
    public final ule p;

    public nb6(dm1 dm1Var, boolean z, ule uleVar) {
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
        this.p = uleVar;
        this.a = dm1Var;
        paint2.setStrokeWidth(nm.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!nh0.E1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(dm1Var.h);
        paint.setStrokeWidth(nm.O(1.0f));
        paint.setStyle(style);
        paint.setColor(dm1Var.h);
        paint3.setStrokeWidth(nm.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(dm1Var.h);
        long[] jArr = dm1Var.a;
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
        dm1 dm1Var = this.a;
        int i2 = dm1Var.g;
        ule uleVar = this.p;
        if (i2 >= 0 && yle.e1(i2)) {
            i = yle.u0(dm1Var.g, uleVar);
            this.m = i;
        } else {
            if (so2.h(yle.u0(yle.X5, uleVar)) < 0.5d) {
                i = dm1Var.i;
            } else {
                i = dm1Var.h;
            }
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
