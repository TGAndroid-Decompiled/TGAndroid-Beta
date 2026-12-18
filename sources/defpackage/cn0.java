package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;
public final class cn0 extends ife {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final hn0 f;

    public cn0(hn0 hn0Var) {
        this.f = hn0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override
    public final void b(Canvas canvas, t95 t95Var) {
        x95 x95Var = (x95) hn0.w(t95Var);
        hn0 hn0Var = this.f;
        gn0 gn0Var = hn0Var.W;
        int i = hn0Var.c;
        Bitmap bitmap = x95Var.f;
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
        if (Color.alpha(hn0Var.x) > 0) {
            hn0Var.j0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix b = x95Var.b();
            Matrix matrix = this.c;
            matrix.set(b);
            matrix.postTranslate(-hn0Var.d, -hn0Var.e);
            this.e.setLocalMatrix(matrix);
            paint.setAlpha(i);
            gn0Var.c(canvas, paint);
        }
        int p1 = j6c.p1(i / 255.0f, hn0Var.y);
        if (Color.alpha(p1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(p1);
            gn0Var.c(canvas, paint2);
        }
    }
}
