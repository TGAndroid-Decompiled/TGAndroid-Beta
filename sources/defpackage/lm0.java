package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;
public final class lm0 extends r7e {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final qm0 f;

    public lm0(qm0 qm0Var) {
        this.f = qm0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override
    public final void b(Canvas canvas, p55 p55Var) {
        t55 t55Var = (t55) qm0.w(p55Var);
        qm0 qm0Var = this.f;
        pm0 pm0Var = qm0Var.S;
        int i = qm0Var.c;
        Bitmap bitmap = t55Var.f;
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
        if (Color.alpha(qm0Var.x) > 0) {
            qm0Var.e0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix a = t55Var.a();
            Matrix matrix = this.c;
            matrix.set(a);
            matrix.postTranslate(-qm0Var.d, -qm0Var.e);
            this.e.setLocalMatrix(matrix);
            paint.setAlpha(i);
            pm0Var.c(canvas, paint);
        }
        int p1 = p0c.p1(i / 255.0f, qm0Var.y);
        if (Color.alpha(p1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(p1);
            pm0Var.c(canvas, paint2);
        }
    }
}
