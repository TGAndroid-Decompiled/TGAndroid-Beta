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
public final class hm0 extends Drawable {
    public float a = 1.0f;
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    private final Path d = new Path();
    public final float e;
    public final float f;
    public final Drawable g;
    public final float h;
    public final im0 i;

    public hm0(im0 im0Var, float f, float f2, Drawable drawable, float f3) {
        this.i = im0Var;
        this.e = f;
        this.f = f2;
        this.g = drawable;
        this.h = f3;
    }

    @Override
    public final void draw(Canvas canvas) {
        Bitmap b;
        im0 im0Var = this.i;
        em0 em0Var = im0Var.a;
        Matrix matrix = im0Var.p;
        Paint paint = null;
        if (em0Var != null && (b = em0Var.b()) != null) {
            if (im0Var.o == null || im0Var.n != b) {
                im0Var.n = b;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(b, tileMode, tileMode);
                im0Var.o = bitmapShader;
                im0Var.h.setShader(bitmapShader);
            }
            matrix.reset();
            matrix.postTranslate((-0.0f) - this.e, (-0.0f) - this.f);
            View view = em0Var.b;
            if (view != null) {
                matrix.preScale(view.getWidth() / b.getWidth(), em0Var.b.getHeight() / b.getHeight());
            }
            im0Var.o.setLocalMatrix(matrix);
            im0Var.h.setAlpha((int) (this.a * 255.0f));
            paint = im0Var.h;
        }
        Paint paint2 = paint;
        Rect bounds = getBounds();
        Drawable drawable = this.g;
        Paint paint3 = this.b;
        float f = this.h;
        if (paint2 == null && (em0Var == null || !em0Var.c())) {
            if (drawable != null) {
                drawable.setBounds(bounds);
                drawable.draw(canvas);
                return;
            }
            paint3.setColor(-14145495);
            if (f > 0.0f) {
                RectF rectF = gl.P;
                rectF.set(bounds);
                canvas.drawRoundRect(rectF, f, f, paint3);
                return;
            }
            canvas.drawRect(bounds, paint3);
        } else if (drawable != null) {
            canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
            drawable.setBounds(bounds);
            drawable.draw(canvas);
            Rect rect = this.c;
            if (em0Var != null && em0Var.c()) {
                canvas.save();
                getPadding(rect);
                RectF rectF2 = gl.P;
                rectF2.set(bounds.left + rect.left, bounds.top + rect.top, bounds.right - rect.right, bounds.bottom - rect.bottom);
                this.d.rewind();
                this.d.addRoundRect(rectF2, f, f, Path.Direction.CW);
                canvas.clipPath(this.d);
                im0Var.b(canvas, false);
                canvas.restore();
            } else {
                canvas.drawRect(bounds, paint2);
            }
            canvas.restore();
            getPadding(rect);
            RectF rectF3 = gl.P;
            rectF3.set(bounds.left + rect.left, bounds.top + rect.top, bounds.right - rect.right, bounds.bottom - rect.bottom);
            paint3.setColor(1711276032);
            canvas.drawRoundRect(rectF3, f, f, paint3);
        } else {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i > 0) {
                RectF rectF4 = gl.P;
                rectF4.set(bounds);
                if (em0Var != null && em0Var.c()) {
                    canvas.save();
                    this.d.rewind();
                    this.d.addRoundRect(rectF4, f, f, Path.Direction.CW);
                    canvas.clipPath(this.d);
                    im0Var.b(canvas, false);
                    canvas.restore();
                } else {
                    canvas.drawRoundRect(rectF4, f, f, paint2);
                }
            } else if (em0Var != null && em0Var.c()) {
                canvas.save();
                canvas.clipRect(bounds);
                im0Var.b(canvas, false);
                canvas.restore();
            } else {
                canvas.drawRect(bounds, paint2);
            }
            paint3.setColor(1711276032);
            if (i > 0) {
                RectF rectF5 = gl.P;
                rectF5.set(bounds);
                canvas.drawRoundRect(rectF5, f, f, paint3);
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
