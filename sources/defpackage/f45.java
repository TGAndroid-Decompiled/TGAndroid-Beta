package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class f45 implements j45 {
    public static final tk4 s = new tk4((byte) 26);
    public final Paint a;
    public final d45 b;
    public final hh2 c;
    public e45 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public f45() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new d45();
        this.c = new hh2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        d45 d45Var = this.b;
        Matrix matrix = d45Var.a;
        if (bitmap == null) {
            matrix.reset();
            return matrix;
        }
        return d45Var.a(this.d, bitmap, this.h, this.n);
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
        hh2 hh2Var = this.c;
        ((Matrix) hh2Var.c).set(matrix);
        hh2Var.b++;
        this.d = hh2Var;
    }

    @Override
    public final void d(Paint paint, float f, float f2, float f3, float f4, float f5) {
        c45 c45Var;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled()) {
            if ((paint.getShader() instanceof c45) && ((c45) paint.getShader()).a == this.f) {
                c45Var = (c45) paint.getShader();
            } else {
                c45Var = new c45(this.f);
            }
            Matrix matrix = c45Var.c;
            matrix.set(c45Var.b.a(this.d, this.f, f, f2));
            matrix.postTranslate(-f3, -f4);
            c45Var.setLocalMatrix(matrix);
            paint.setShader(c45Var);
            paint.setFilterBitmap(true);
            paint.setColor(-16777216);
            paint.setAlpha(of4.e(f5, 255));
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
