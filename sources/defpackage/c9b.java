package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
public final class c9b {
    public boolean b;
    public int c;
    public Bitmap d;
    public Bitmap e;
    public Bitmap f;
    public Bitmap g;
    public float j;
    public float k;
    public int n;
    public float[] o;
    public final Paint r;
    public final Paint s;
    public final f9b t;
    public final um a = new um(0.0f, (View) null, 0, 320, k63.h);
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    private final Path l = new Path();
    private final Path m = new Path();
    public final Paint p = new Paint(1);
    public final Paint q = new Paint(1);

    public c9b(f9b f9bVar) {
        this.t = f9bVar;
        new Paint(1);
        this.r = new Paint(1);
        this.s = new Paint(1);
    }

    public static Path a(c9b c9bVar) {
        return c9bVar.l;
    }

    public final void b(Canvas canvas, float f, float f2, View view) {
        int width;
        int height;
        float f3;
        this.a.a = view;
        if (this.t.J != null && f2 > 0.0f) {
            float T1 = pl.T1(1.0f, 1.05f, this.a.d(this.b)) * pl.T1(1.0f, 1.065f, f2);
            int i = (this.c / 90) % 2;
            Bitmap bitmap = this.t.J;
            if (i != 0) {
                width = bitmap.getHeight();
                height = this.t.J.getWidth();
            } else {
                width = bitmap.getWidth();
                height = this.t.J.getHeight();
            }
            canvas.save();
            float f4 = width;
            float f5 = this.j;
            float f6 = height;
            float f7 = this.k;
            canvas.scale(T1, T1, ((this.i.centerX() / f4) * f5) - (f5 / 2.0f), ((this.i.centerY() / f6) * f7) - (f7 / 2.0f));
            float f8 = 0.6f;
            if (this.o != null) {
                float f9 = this.n;
                int i2 = (int) (f * f9);
                int min = Math.min(500, (int) (f9 * 0.6f)) + i2;
                if (this.n > 0) {
                    while (i2 <= min) {
                        float f10 = 1.0f - ((min - i2) / this.n);
                        if (f10 > 0.0f) {
                            this.s.setAlpha((int) (f10 * 10.2f * f2));
                            f3 = f8;
                            canvas.drawPoints(this.o, (i2 % this.n) << 1, 2, this.s);
                        } else {
                            f3 = f8;
                        }
                        i2++;
                        f8 = f3;
                    }
                }
            }
            float f11 = f8;
            if (e() != null) {
                canvas.save();
                canvas.rotate(this.c);
                canvas.scale((1.0f / f4) * this.j, (1.0f / f6) * this.k);
                canvas.drawBitmap(e(), (-this.t.J.getWidth()) / 2.0f, (-this.t.J.getHeight()) / 2.0f, (Paint) null);
                canvas.restore();
            }
            if (this.o != null) {
                float f12 = this.n;
                int i3 = (int) (f * f12);
                int min2 = Math.min(500, (int) (f12 * f11)) + i3;
                if (this.n > 0) {
                    for (int i4 = i3; i4 <= min2; i4++) {
                        float f13 = (i4 - i3) / (min2 - i3);
                        this.r.setAlpha((int) (Math.min(1.0f, Math.min(f13, 1.0f - f13) * 4.0f) * 255.0f * f2));
                        canvas.drawPoints(this.o, (i4 % this.n) << 1, 2, this.r);
                    }
                }
            } else {
                this.t.n.setPath(this.l, false);
                this.m.reset();
                float length = this.t.n.getLength();
                if (length != 0.0f) {
                    this.t.h.setAlpha((int) (255.0f * f2));
                    this.t.f.setAlpha((int) (f2 * 64.0f));
                    canvas.drawPath(this.m, this.t.f);
                    float f14 = f + 0.2f;
                    this.t.n.getSegment(length * f, length * f14, this.m, true);
                    canvas.drawPath(this.m, this.t.h);
                    canvas.drawPath(this.m, this.t.h);
                    if (f14 > 1.0f) {
                        this.m.reset();
                        this.t.n.setPath(this.l, false);
                        this.t.n.getSegment(0.0f, (f14 - 1.0f) * length, this.m, true);
                        canvas.drawPath(this.m, this.t.h);
                        canvas.drawPath(this.m, this.t.h);
                    }
                } else {
                    return;
                }
            }
            canvas.restore();
        }
    }

    public final void c(float f, float f2, Canvas canvas, boolean z) {
        Path path;
        Path path2;
        Paint paint;
        Path path3;
        Path path4;
        path = this.t.l0;
        if (path == null) {
            return;
        }
        canvas.save();
        path2 = this.t.l0;
        canvas.clipPath(path2);
        if (this.t.J != null) {
            if (z) {
                paint = this.q;
            } else {
                paint = this.p;
            }
            paint.setAlpha((int) (f2 * 255.0f));
            paint.setStrokeWidth(pl.M(f));
            canvas.drawPath(this.l, paint);
            path3 = this.t.l0;
            if (path3 != null && z) {
                canvas.clipPath(this.l);
                paint.setStrokeWidth(pl.M(f * 2.0f));
                path4 = this.t.l0;
                canvas.drawPath(path4, paint);
            }
        }
        canvas.restore();
    }

    public final Bitmap d() {
        Bitmap bitmap = this.g;
        if (bitmap != null) {
            return bitmap;
        }
        return this.f;
    }

    public final Bitmap e() {
        Bitmap bitmap = this.e;
        if (bitmap != null) {
            return bitmap;
        }
        return this.d;
    }

    public final void f() {
        PathMeasure pathMeasure = new PathMeasure();
        pathMeasure.setPath(this.l, true);
        float length = pathMeasure.getLength();
        int ceil = (int) Math.ceil(length / pl.M(2.0f));
        this.n = ceil;
        this.o = new float[ceil << 1];
        float[] fArr = new float[2];
        int i = 0;
        while (true) {
            int i2 = this.n;
            if (i < i2) {
                pathMeasure.getPosTan(((i / i2) * length) % length, fArr, null);
                float[] fArr2 = this.o;
                int i3 = i << 1;
                fArr2[i3] = fArr[0];
                fArr2[i3 + 1] = fArr[1];
                i++;
            } else {
                Paint.Style style = Paint.Style.FILL;
                Paint paint = this.p;
                paint.setStyle(style);
                paint.setColor(-1);
                Paint.Join join = Paint.Join.ROUND;
                paint.setStrokeJoin(join);
                Paint.Cap cap = Paint.Cap.ROUND;
                paint.setStrokeCap(cap);
                paint.setPathEffect(new CornerPathEffect(pl.M(10.0f)));
                Paint.Style style2 = Paint.Style.STROKE;
                Paint paint2 = this.q;
                paint2.setStyle(style2);
                paint2.setColor(-1);
                paint2.setStrokeJoin(join);
                paint2.setStrokeCap(cap);
                paint2.setPathEffect(new CornerPathEffect(pl.M(10.0f)));
                Paint paint3 = this.r;
                paint3.setStyle(style2);
                paint3.setStrokeWidth(pl.M(4.0f));
                paint3.setColor(-1);
                paint3.setStrokeCap(cap);
                BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
                paint3.setMaskFilter(new BlurMaskFilter(pl.M(0.33f), blur));
                Paint paint4 = this.s;
                paint4.setStyle(style2);
                paint4.setColor(wtb.p1(0.04f, -1));
                paint4.setStrokeCap(cap);
                paint4.setStrokeWidth(pl.M(20.0f));
                paint4.setColor(wtb.p1(0.04f, -1));
                paint4.setMaskFilter(new BlurMaskFilter(pl.M(60.0f), blur));
                return;
            }
        }
    }

    public final Bitmap g() {
        Bitmap createBitmap = Bitmap.createBitmap(e().getWidth(), e().getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(-16777216);
        Paint paint = new Paint(3);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        canvas.drawBitmap(e(), 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public final void h() {
        this.l.reset();
        Bitmap bitmap = this.e;
        if (bitmap != null) {
            bitmap.recycle();
            this.e = null;
        }
        Bitmap bitmap2 = this.d;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.d = null;
        }
        Bitmap bitmap3 = this.g;
        if (bitmap3 != null) {
            bitmap3.recycle();
            this.g = null;
        }
        Bitmap bitmap4 = this.f;
        if (bitmap4 != null) {
            bitmap4.recycle();
            this.f = null;
        }
    }
}
