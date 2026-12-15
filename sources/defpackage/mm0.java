package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;
public final class mm0 extends d4e {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final rm0 f;

    public mm0(rm0 rm0Var) {
        this.f = rm0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override
    public final void b(Canvas canvas, b55 b55Var) {
        f55 f55Var = (f55) rm0.w(b55Var);
        rm0 rm0Var = this.f;
        qm0 qm0Var = rm0Var.T;
        int i = rm0Var.c;
        Bitmap bitmap = f55Var.f;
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
        if (Color.alpha(rm0Var.x) > 0) {
            rm0Var.g0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix b = f55Var.b();
            Matrix matrix = this.c;
            matrix.set(b);
            matrix.postTranslate(-rm0Var.d, -rm0Var.e);
            this.e.setLocalMatrix(matrix);
            paint.setAlpha(i);
            qm0Var.c(canvas, paint);
        }
        int p1 = vxb.p1(i / 255.0f, rm0Var.y);
        if (Color.alpha(p1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(p1);
            qm0Var.c(canvas, paint2);
        }
    }
}
