package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class t55 implements x55 {
    public static final nm4 s = new nm4((byte) 22);
    public final Paint a;
    public final r55 b;
    public final jj2 c;
    public s55 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public t55() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new r55();
        this.c = new jj2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        r55 r55Var = this.b;
        Matrix matrix = r55Var.a;
        if (bitmap == null) {
            matrix.reset();
            return matrix;
        }
        return r55Var.a(this.d, bitmap, this.h, this.n);
    }

    public final void b(Bitmap bitmap) {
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

    public final void c(Matrix matrix) {
        jj2 jj2Var = this.c;
        ((Matrix) jj2Var.c).set(matrix);
        jj2Var.b++;
        this.d = jj2Var;
    }

    @Override
    public final void d(Paint paint, float f, float f2, float f3, float f4, float f5) {
        q55 q55Var;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled()) {
            if ((paint.getShader() instanceof q55) && ((q55) paint.getShader()).a == this.f) {
                q55Var = (q55) paint.getShader();
            } else {
                q55Var = new q55(this.f);
            }
            Matrix matrix = q55Var.c;
            matrix.set(q55Var.b.a(this.d, this.f, f, f2));
            matrix.postTranslate(-f3, -f4);
            q55Var.setLocalMatrix(matrix);
            paint.setShader(q55Var);
            paint.setFilterBitmap(true);
            paint.setColor(-16777216);
            paint.setAlpha(ho4.d(f5, 255));
            return;
        }
        paint.setShader(null);
        paint.setColor(0);
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled() && (bitmapShader = this.e) != null) {
            bitmapShader.setLocalMatrix(a());
            canvas.drawRect(f, f2, f3, f4, this.a);
        }
    }
}
