package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
public class m86 {
    public final ol1 a;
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
    public final stb p;

    public m86(ol1 ol1Var, boolean z, stb stbVar) {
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
        this.p = stbVar;
        this.a = ol1Var;
        paint2.setStrokeWidth(ol.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!mg0.B1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(ol1Var.h);
        paint.setStrokeWidth(ol.O(1.0f));
        paint.setStyle(style);
        paint.setColor(ol1Var.h);
        paint3.setStrokeWidth(ol.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(ol1Var.h);
        long[] jArr = ol1Var.a;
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
        ol1 ol1Var = this.a;
        int i2 = ol1Var.g;
        stb stbVar = this.p;
        if (i2 >= 0 && xtb.d1(i2)) {
            i = xtb.v0(ol1Var.g, stbVar);
            this.m = i;
        } else {
            if (lo2.h(xtb.v0(xtb.d6, stbVar)) < 0.5d) {
                i = ol1Var.i;
            } else {
                i = ol1Var.h;
            }
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
