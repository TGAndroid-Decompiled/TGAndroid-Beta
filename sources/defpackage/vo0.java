package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class vo0 extends Drawable {
    public float a = 1.0f;
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    private final Path d = new Path();
    public final float e;
    public final float f;
    public final Drawable g;
    public final float h;
    public final wo0 i;

    public vo0(wo0 wo0Var, float f, float f2, Drawable drawable, float f3) {
        this.i = wo0Var;
        this.e = f;
        this.f = f2;
        this.g = drawable;
        this.h = f3;
    }

    @Override
    public final void draw(Canvas canvas) {
        Bitmap b;
        wo0 wo0Var = this.i;
        so0 so0Var = wo0Var.a;
        Matrix matrix = wo0Var.p;
        Paint paint = null;
        if (so0Var != null && (b = so0Var.b()) != null) {
            if (wo0Var.o == null || wo0Var.n != b) {
                wo0Var.n = b;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(b, tileMode, tileMode);
                wo0Var.o = bitmapShader;
                wo0Var.h.setShader(bitmapShader);
            }
            matrix.reset();
            matrix.postTranslate((-0.0f) - this.e, (-0.0f) - this.f);
            View view = so0Var.b;
            if (view != null) {
                matrix.preScale(view.getWidth() / b.getWidth(), so0Var.b.getHeight() / b.getHeight());
            }
            wo0Var.o.setLocalMatrix(matrix);
            wo0Var.h.setAlpha((int) (this.a * 255.0f));
            paint = wo0Var.h;
        }
        Paint paint2 = paint;
        Rect bounds = getBounds();
        Drawable drawable = this.g;
        Rect rect = this.c;
        float f = this.h;
        Paint paint3 = this.b;
        if (paint2 == null && (so0Var == null || !so0Var.c())) {
            if (drawable != null) {
                drawable.setBounds(bounds);
                drawable.draw(canvas);
                getPadding(rect);
                RectF rectF = cn.P;
                rectF.set(bounds.left + rect.left, bounds.top + rect.top, bounds.right - rect.right, bounds.bottom - rect.bottom);
                paint3.setColor(-14145495);
                canvas.drawRoundRect(rectF, f, f, paint3);
                return;
            }
            paint3.setColor(-14145495);
            if (f > 0.0f) {
                RectF rectF2 = cn.P;
                rectF2.set(bounds);
                canvas.drawRoundRect(rectF2, f, f, paint3);
                return;
            }
            canvas.drawRect(bounds, paint3);
        } else if (drawable != null) {
            canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
            drawable.setBounds(bounds);
            drawable.draw(canvas);
            if (so0Var != null && so0Var.c()) {
                canvas.save();
                getPadding(rect);
                RectF rectF3 = cn.P;
                rectF3.set(bounds.left + rect.left, bounds.top + rect.top, bounds.right - rect.right, bounds.bottom - rect.bottom);
                this.d.rewind();
                this.d.addRoundRect(rectF3, f, f, Path.Direction.CW);
                canvas.clipPath(this.d);
                wo0Var.b(canvas, false);
                canvas.restore();
            } else {
                canvas.drawRect(bounds, paint2);
            }
            canvas.restore();
            getPadding(rect);
            RectF rectF4 = cn.P;
            rectF4.set(bounds.left + rect.left, bounds.top + rect.top, bounds.right - rect.right, bounds.bottom - rect.bottom);
            paint3.setColor(1711276032);
            canvas.drawRoundRect(rectF4, f, f, paint3);
        } else {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i > 0) {
                RectF rectF5 = cn.P;
                rectF5.set(bounds);
                if (so0Var != null && so0Var.c()) {
                    canvas.save();
                    this.d.rewind();
                    this.d.addRoundRect(rectF5, f, f, Path.Direction.CW);
                    canvas.clipPath(this.d);
                    wo0Var.b(canvas, false);
                    canvas.restore();
                } else {
                    canvas.drawRoundRect(rectF5, f, f, paint2);
                }
            } else if (so0Var != null && so0Var.c()) {
                canvas.save();
                canvas.clipRect(bounds);
                wo0Var.b(canvas, false);
                canvas.restore();
            } else {
                canvas.drawRect(bounds, paint2);
            }
            paint3.setColor(1711276032);
            if (i > 0) {
                RectF rectF6 = cn.P;
                rectF6.set(bounds);
                canvas.drawRoundRect(rectF6, f, f, paint3);
                return;
            }
            canvas.drawRect(bounds, paint3);
        }
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final boolean getPadding(Rect rect) {
        Drawable drawable = this.g;
        if (drawable != null) {
            return drawable.getPadding(rect);
        }
        rect.set(0, 0, 0, 0);
        return true;
    }

    @Override
    public final void setAlpha(int i) {
        this.a = i / 255.0f;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
