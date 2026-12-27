package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class ab5 implements eb5 {
    public static final ar4 s = new ar4((byte) 26);
    public final Paint a;
    public final ya5 b;
    public final gl2 c;
    public za5 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public ab5() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new ya5();
        this.c = new gl2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        ya5 ya5Var = this.b;
        Matrix matrix = ya5Var.a;
        if (bitmap == null) {
            matrix.reset();
            return matrix;
        }
        return ya5Var.a(this.d, bitmap, this.h, this.n);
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
        gl2 gl2Var = this.c;
        ((Matrix) gl2Var.c).set(matrix);
        gl2Var.b++;
        this.d = gl2Var;
    }

    @Override
    public final void e(Paint paint, float f, float f2, float f3, float f4, float f5) {
        xa5 xa5Var;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled()) {
            if ((paint.getShader() instanceof xa5) && ((xa5) paint.getShader()).a == this.f) {
                xa5Var = (xa5) paint.getShader();
            } else {
                xa5Var = new xa5(this.f);
            }
            Matrix matrix = xa5Var.c;
            matrix.set(xa5Var.b.a(this.d, this.f, f, f2));
            matrix.postTranslate(-f3, -f4);
            xa5Var.setLocalMatrix(matrix);
            paint.setShader(xa5Var);
            paint.setFilterBitmap(true);
            paint.setColor(-16777216);
            paint.setAlpha(kl4.f(f5, 255));
            return;
        }
        paint.setShader(null);
        paint.setColor(0);
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled() && (bitmapShader = this.e) != null) {
            bitmapShader.setLocalMatrix(a());
            canvas.drawRect(f, f2, f3, f4, this.a);
        }
    }
}
