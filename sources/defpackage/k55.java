package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
public final class k55 implements o55 {
    public static final lm4 x = new lm4((byte) 23);
    public final Paint a;
    public final i55 b;
    public final jj2 c;
    public j55 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    private final Path r;
    public final float[] s;
    public Bitmap w;

    public k55() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new i55();
        this.c = new jj2((byte) 3);
        this.d = x;
        this.r = new Path();
        this.s = new float[8];
        paint.setFilterBitmap(true);
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled() && (bitmapShader = this.e) != null) {
            bitmapShader.setLocalMatrix(b());
            canvas.drawRect(f, f2, f3, f4, this.a);
        }
    }

    public final void a(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled() && (bitmapShader = this.e) != null && f3 > 0.0f) {
            bitmapShader.setLocalMatrix(b());
            int round = Math.round(Math.min(1.0f, f3) * 255.0f);
            Paint paint = this.a;
            paint.setAlpha(round);
            if (f <= 0.0f && f2 <= 0.0f) {
                canvas.drawRect(rectF, paint);
            } else if (f == f2) {
                canvas.drawRoundRect(rectF, f, f, paint);
            } else {
                float[] fArr = this.s;
                fArr[3] = f;
                fArr[2] = f;
                fArr[1] = f;
                fArr[0] = f;
                fArr[7] = f2;
                fArr[6] = f2;
                fArr[5] = f2;
                fArr[4] = f2;
                this.r.rewind();
                this.r.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.r, paint);
            }
            paint.setAlpha(255);
        }
    }

    public final Matrix b() {
        Bitmap bitmap = this.f;
        i55 i55Var = this.b;
        Matrix matrix = i55Var.a;
        if (bitmap == null) {
            matrix.reset();
            return matrix;
        }
        return i55Var.a(this.d, bitmap, this.h, this.n);
    }

    public final void c(Bitmap bitmap) {
        if (this.f != bitmap) {
            this.f = bitmap;
            Paint paint = this.a;
            paint.setShader(null);
            this.e = null;
            if (bitmap != null) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
            }
        }
    }

    public final void d(Matrix matrix) {
        jj2 jj2Var = this.c;
        ((Matrix) jj2Var.c).set(matrix);
        jj2Var.b++;
        this.d = jj2Var;
    }

    @Override
    public final void t(Paint paint, float f, float f2, float f3, float f4, float f5) {
        h55 h55Var;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled()) {
            if ((paint.getShader() instanceof h55) && ((h55) paint.getShader()).a == this.f) {
                h55Var = (h55) paint.getShader();
            } else {
                h55Var = new h55(this.f);
            }
            Matrix matrix = h55Var.c;
            matrix.set(h55Var.b.a(this.d, this.f, f, f2));
            matrix.postTranslate(-f3, -f4);
            h55Var.setLocalMatrix(matrix);
            paint.setShader(h55Var);
            paint.setFilterBitmap(true);
            paint.setColor(-16777216);
            paint.setAlpha(jo4.d(f5, 255));
            return;
        }
        paint.setShader(null);
        paint.setColor(0);
    }
}
