package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
public final class m35 implements l35 {
    public final Paint a;
    public final Matrix b;
    public BitmapShader c;
    public Bitmap d;
    public final Matrix e;
    private final Path f;
    public final float[] h;
    public Bitmap n;
    public int r;
    public int s;

    public m35() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new Matrix();
        this.e = new Matrix();
        this.f = new Path();
        this.h = new float[8];
        paint.setFilterBitmap(true);
    }

    @Override
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        Bitmap bitmap = this.d;
        if (bitmap != null && !bitmap.isRecycled() && this.c != null) {
            Matrix matrix = this.e;
            Matrix matrix2 = this.b;
            matrix.set(matrix2);
            matrix.postTranslate(f, f2);
            this.c.setLocalMatrix(matrix2);
            canvas.drawRect(f, f2, f3, f4, this.a);
        }
    }

    public final void a(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.d;
        if (bitmap != null && !bitmap.isRecycled() && (bitmapShader = this.c) != null && f3 > 0.0f) {
            bitmapShader.setLocalMatrix(this.b);
            int round = Math.round(Math.min(1.0f, f3) * 255.0f);
            Paint paint = this.a;
            paint.setAlpha(round);
            if (f <= 0.0f && f2 <= 0.0f) {
                canvas.drawRect(rectF, paint);
            } else if (f == f2) {
                canvas.drawRoundRect(rectF, f, f, paint);
            } else {
                float[] fArr = this.h;
                fArr[3] = f;
                fArr[2] = f;
                fArr[1] = f;
                fArr[0] = f;
                fArr[7] = f2;
                fArr[6] = f2;
                fArr[5] = f2;
                fArr[4] = f2;
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
            paint.setAlpha(255);
        }
    }

    public final void b(Bitmap bitmap) {
        if (this.d != bitmap) {
            this.d = bitmap;
            Paint paint = this.a;
            paint.setShader(null);
            this.c = null;
            if (bitmap != null) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.c = bitmapShader;
                paint.setShader(bitmapShader);
                d();
            }
        }
    }

    public final void c(int i, int i2) {
        if (this.r == i && this.s == i2) {
            return;
        }
        this.r = i;
        this.s = i2;
        d();
    }

    public final void d() {
        Bitmap bitmap = this.d;
        Matrix matrix = this.b;
        if (bitmap == null) {
            matrix.reset();
            return;
        }
        int width = bitmap.getWidth();
        int height = this.d.getHeight();
        int i = this.r;
        int i2 = this.s;
        matrix.reset();
        if (width > 0 && height > 0 && i > 0 && i2 > 0) {
            float f = i;
            float f2 = width;
            float f3 = i2;
            float f4 = height;
            float max = Math.max(f / f2, f3 / f4);
            matrix.setScale(max, max);
            matrix.postTranslate((f - (f2 * max)) * 0.5f, ((f3 - (f4 * max)) * 0.5f) + 0.0f);
        }
    }
}
