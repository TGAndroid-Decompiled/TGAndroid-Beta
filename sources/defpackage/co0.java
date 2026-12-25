package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;
public final class co0 extends wge {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final ho0 f;

    public co0(ho0 ho0Var) {
        this.f = ho0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override
    public final void b(Canvas canvas, ab5 ab5Var) {
        eb5 eb5Var = (eb5) ho0.w(ab5Var);
        ho0 ho0Var = this.f;
        go0 go0Var = ho0Var.V;
        int i = ho0Var.c;
        Bitmap bitmap = eb5Var.f;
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
        if (Color.alpha(ho0Var.x) > 0) {
            ho0Var.h0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix a = eb5Var.a();
            Matrix matrix = this.c;
            matrix.set(a);
            matrix.postTranslate(-ho0Var.d, -ho0Var.e);
            this.e.setLocalMatrix(matrix);
            paint.setAlpha(i);
            go0Var.c(canvas, paint);
        }
        int q1 = d7c.q1(i / 255.0f, ho0Var.y);
        if (Color.alpha(q1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(q1);
            go0Var.c(canvas, paint2);
        }
    }
}
