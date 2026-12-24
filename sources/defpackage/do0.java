package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;
public final class do0 extends yhe {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final io0 f;

    public do0(io0 io0Var) {
        this.f = io0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override
    public final void b(Canvas canvas, cb5 cb5Var) {
        gb5 gb5Var = (gb5) io0.w(cb5Var);
        io0 io0Var = this.f;
        ho0 ho0Var = io0Var.V;
        int i = io0Var.c;
        Bitmap bitmap = gb5Var.f;
        Object obj = this.d.get();
        Paint paint = this.a;
        if (bitmap != obj) {
            this.d = new WeakReference(bitmap);
            if (bitmap != null && !bitmap.isRecycled()) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
            } else {
                this.e = null;
                paint.setShader(null);
            }
        }
        if (Color.alpha(io0Var.x) > 0) {
            io0Var.h0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix a = gb5Var.a();
            Matrix matrix = this.c;
            matrix.set(a);
            matrix.postTranslate(-io0Var.d, -io0Var.e);
            this.e.setLocalMatrix(matrix);
            paint.setAlpha(i);
            ho0Var.c(canvas, paint);
        }
        int q1 = l8c.q1(i / 255.0f, io0Var.y);
        if (Color.alpha(q1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(q1);
            ho0Var.c(canvas, paint2);
        }
    }
}
