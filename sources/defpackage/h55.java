package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
public final class h55 implements l55 {
    public static final km4 x = new km4((byte) 23);
    public final Paint a;
    public final f55 b;
    public final jj2 c;
    public g55 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    private final Path r;
    public final float[] s;
    public Bitmap w;

    public h55() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new f55();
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
        f55 f55Var = this.b;
        Matrix matrix = f55Var.a;
        if (bitmap == null) {
            matrix.reset();
            return matrix;
        }
        return f55Var.a(this.d, bitmap, this.h, this.n);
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
        e55 e55Var;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled()) {
            if ((paint.getShader() instanceof e55) && ((e55) paint.getShader()).a == this.f) {
                e55Var = (e55) paint.getShader();
            } else {
                e55Var = new e55(this.f);
            }
            Matrix matrix = e55Var.c;
            matrix.set(e55Var.b.a(this.d, this.f, f, f2));
            matrix.postTranslate(-f3, -f4);
            e55Var.setLocalMatrix(matrix);
            paint.setShader(e55Var);
            paint.setFilterBitmap(true);
            paint.setColor(-16777216);
            paint.setAlpha(io4.d(f5, 255));
            return;
        }
        paint.setShader(null);
        paint.setColor(0);
    }
}
