package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
public final class o3c {
    public float b;
    public float c;
    public RuntimeShader j;
    public Paint k;
    public Paint l;
    public Paint p;
    public final p3c q;
    public final int[] a = {1, 2, 4, 8, 16, 32, 64, 128, 256, 4};
    public final n3c[] d = new n3c[2];
    public final n3c[] e = new n3c[2];
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    private final Path m = new Path();
    private final Path n = new Path();
    public final PathMeasure o = new PathMeasure();

    public o3c(p3c p3cVar) {
        this.q = p3cVar;
    }

    public static void a(Canvas canvas, RenderNode renderNode, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f3 <= 0.0f) {
            return;
        }
        renderNode.setPivotX(f5);
        renderNode.setPivotY(f6);
        renderNode.setScaleX(f4);
        renderNode.setScaleY(f4);
        renderNode.setTranslationX(f);
        renderNode.setTranslationY(f2);
        renderNode.setAlpha(f3);
        canvas.drawRenderNode(renderNode);
    }

    public static void f(Canvas canvas, RenderNode renderNode, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 <= 0.0f) {
            return;
        }
        renderNode.setPivotX(0.0f);
        renderNode.setPivotY(0.0f);
        renderNode.setScaleX(f5);
        renderNode.setScaleY(f5);
        renderNode.setTranslationX(f - (f3 * f5));
        renderNode.setTranslationY(f2 - (f4 * f5));
        renderNode.setAlpha(f6);
        canvas.drawRenderNode(renderNode);
    }

    public static void g(Canvas canvas, n3c n3cVar, int i, float f, float f2, float f3) {
        float l = l(f3, 0.65f, 1.0f);
        float f4 = 1.0f - f3;
        a(canvas, n3cVar.a[i], n3cVar.h - (f * f4), n3cVar.i - (f2 * f4), l, bm.V1(0.92f, 1.0f, l), n3cVar.j, n3cVar.k);
    }

    public static void h(Canvas canvas, n3c n3cVar, int i, float f, float f2, float f3) {
        float l = l(f3, 0.0f, 0.35f);
        a(canvas, n3cVar.a[i], (f * f3) + n3cVar.h, (f2 * f3) + n3cVar.i, 1.0f - l, bm.V1(1.0f, 0.92f, l), n3cVar.j, n3cVar.k);
    }

    public static void i(RectF rectF, n3c n3cVar) {
        RectF[] rectFArr = n3cVar.b;
        if (!rectFArr[2].isEmpty()) {
            rectF.left -= Math.max(0.0f, rectFArr[2].left - rectFArr[1].left);
        }
    }

    public static void j(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(bm.V1(rectF2.left, rectF3.left, f), bm.V1(rectF2.top, rectF3.top, f), bm.V1(rectF2.right, rectF3.right, f), bm.V1(rectF2.bottom, rectF3.bottom, f));
    }

    public static void k(RectF rectF, n3c n3cVar, RectF rectF2) {
        RectF[] rectFArr = n3cVar.b;
        rectF.set(rectFArr[2]);
        if (!rectFArr[4].isEmpty()) {
            if (rectF.isEmpty()) {
                rectF.set(rectFArr[4]);
            } else {
                rectF.union(rectFArr[4]);
            }
        }
        if (!rectFArr[3].isEmpty()) {
            if (rectF.isEmpty()) {
                rectF.set(rectFArr[3]);
            } else {
                rectF.union(rectFArr[3]);
            }
        }
        if (rectF.isEmpty()) {
            rectF.set(rectF2);
            rectF.inset((rectF2.width() / 2.0f) - 1.0f, (rectF2.height() / 2.0f) - 1.0f);
            return;
        }
        rectF.offset(n3cVar.h, n3cVar.i);
    }

    public static float l(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public final void b(Canvas canvas, n3c n3cVar, float f, float f2, float f3) {
        RectF rectF = n3cVar.c;
        if (f3 > 0.0f && !rectF.isEmpty()) {
            if (this.p == null) {
                Paint paint = new Paint(1);
                this.p = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.p.setStrokeCap(Paint.Cap.ROUND);
                this.p.setStrokeJoin(Paint.Join.ROUND);
                this.p.setStrokeWidth(bm.M(2.0f));
            }
            this.p.setColor(p0c.p1(Math.min(1.0f, 3.0f * f3), n3cVar.d));
            Path path = this.m;
            float f4 = rectF.left;
            float f5 = rectF.top;
            float f6 = rectF.right;
            float f7 = rectF.bottom;
            float[] fArr = yd2.ve;
            float M = bm.M(7.0f);
            path.rewind();
            path.moveTo(f4, f7);
            path.lineTo(f4, f5 + M);
            path.quadTo(f4, f5, M + f4, f5);
            path.lineTo(f6, f5);
            Path path2 = this.m;
            PathMeasure pathMeasure = this.o;
            pathMeasure.setPath(path2, false);
            this.n.rewind();
            pathMeasure.getSegment(0.0f, pathMeasure.getLength() * f3, this.n, true);
            canvas.save();
            canvas.translate(f, f2);
            canvas.drawPath(this.n, this.p);
            canvas.restore();
        }
    }

    public final void c(Canvas canvas, RenderNode renderNode, RectF rectF, float f) {
        if (f > 0.0f && rectF.width() > 0.0f && rectF.height() > 0.0f) {
            RectF rectF2 = this.h;
            if (rectF2.width() > 0.0f && rectF2.height() > 0.0f) {
                float width = rectF2.width() / rectF.width();
                float height = rectF2.height() / rectF.height();
                renderNode.setPivotX(0.0f);
                renderNode.setPivotY(0.0f);
                renderNode.setScaleX(width);
                renderNode.setScaleY(height);
                renderNode.setTranslationX(rectF2.left - (rectF.left * width));
                renderNode.setTranslationY(rectF2.top - (rectF.top * height));
                renderNode.setAlpha(f);
                canvas.drawRenderNode(renderNode);
            }
        }
    }

    public final void d(Canvas canvas, n3c n3cVar, float f, float f2, float f3, float f4, float f5) {
        boolean z;
        boolean z2;
        float f6;
        float width;
        RectF rectF = n3cVar.b[2];
        float f7 = f3 / (n3cVar.g - n3cVar.f);
        float M = bm.M(1.0f);
        if (n3cVar.f - rectF.left > M) {
            z = true;
        } else {
            z = false;
        }
        if (rectF.right - n3cVar.g > M) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            f6 = f - M;
        } else {
            f6 = 0.0f;
        }
        p3c p3cVar = this.q;
        if (z2) {
            width = f + f3 + M;
        } else {
            width = p3cVar.getWidth();
        }
        float f8 = width;
        canvas.save();
        canvas.clipRect(f6, 0.0f, f8, p3cVar.getHeight());
        f(canvas, n3cVar.a[2], f, f2, n3cVar.f, rectF.centerY(), f7, f4);
        canvas.restore();
        if (!z && !z2) {
            return;
        }
        canvas.save();
        canvas.clipOutRect(f6, 0.0f, f8, p3cVar.getHeight());
        f(canvas, n3cVar.a[9], f, f2, n3cVar.f, rectF.centerY(), f7, f5);
        canvas.restore();
    }

    public final void e(Canvas canvas, Drawable drawable) {
        float f;
        float f2 = this.b;
        p3c p3cVar = this.q;
        int measuredWidth = p3cVar.getMeasuredWidth();
        int measuredHeight = p3cVar.getMeasuredHeight();
        if (this.j != null && canvas.isHardwareAccelerated()) {
            float M = bm.M(28.0f);
            float f3 = measuredHeight;
            double d = f3;
            float f4 = measuredWidth;
            float z = m0c.z(M, 2.0f, (float) Math.max(Math.hypot(this.c, d), Math.hypot(f4 - this.c, d)), f2);
            this.j.setFloatUniform("center", this.c, f3);
            this.j.setFloatUniform("radius", z);
            this.j.setFloatUniform("feather", M);
            RuntimeShader runtimeShader = this.j;
            if (p0c.I.o()) {
                f = 0.04f;
            } else {
                f = 0.08f;
            }
            runtimeShader.setFloatUniform("rim", f);
            this.j.setFloatUniform("mode", 0.0f);
            int saveLayer = canvas.saveLayer(0.0f, 0.0f, f4, f3, null);
            p3cVar.b(canvas, drawable, 255);
            canvas.drawRect(0.0f, 0.0f, f4, f3, this.k);
            canvas.restoreToCount(saveLayer);
            this.j.setFloatUniform("mode", 1.0f);
            canvas.drawRect(0.0f, 0.0f, f4, f3, this.l);
            return;
        }
        p3cVar.b(canvas, drawable, (int) ((1.0f - f2) * 255.0f));
    }
}
