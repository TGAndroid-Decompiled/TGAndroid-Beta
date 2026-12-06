package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;
public final class gm0 extends z1e {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final lm0 f;

    public gm0(lm0 lm0Var) {
        this.f = lm0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override
    public final void b(Canvas canvas, l35 l35Var) {
        m35 m35Var = (m35) lm0.w(l35Var);
        lm0 lm0Var = this.f;
        km0 km0Var = lm0Var.T;
        int i = lm0Var.c;
        Bitmap bitmap = m35Var.d;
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
        if (Color.alpha(lm0Var.x) > 0) {
            lm0Var.g0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix matrix = m35Var.b;
            Matrix matrix2 = this.c;
            matrix2.set(matrix);
            matrix2.postTranslate(-lm0Var.d, -lm0Var.e);
            this.e.setLocalMatrix(matrix2);
            paint.setAlpha(i);
            km0Var.c(canvas, paint);
        }
        int r1 = svb.r1(i / 255.0f, lm0Var.y);
        if (Color.alpha(r1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(r1);
            km0Var.c(canvas, paint2);
        }
    }
}
