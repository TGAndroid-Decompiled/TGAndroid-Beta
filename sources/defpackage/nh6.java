package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
public class nh6 {
    public final nn1 a;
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
    public final krd p;

    public nh6(nn1 nn1Var, boolean z, krd krdVar) {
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
        this.p = krdVar;
        this.a = nn1Var;
        paint2.setStrokeWidth(an.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!gi0.E1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(nn1Var.h);
        paint.setStrokeWidth(an.O(1.0f));
        paint.setStyle(style);
        paint.setColor(nn1Var.h);
        paint3.setStrokeWidth(an.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(nn1Var.h);
        long[] jArr = nn1Var.a;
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
        nn1 nn1Var = this.a;
        int i2 = nn1Var.g;
        krd krdVar = this.p;
        if (i2 >= 0 && ord.e1(i2)) {
            i = ord.u0(nn1Var.g, krdVar);
            this.m = i;
        } else {
            if (gr2.h(ord.u0(ord.X5, krdVar)) < 0.5d) {
                i = nn1Var.i;
            } else {
                i = nn1Var.h;
            }
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
