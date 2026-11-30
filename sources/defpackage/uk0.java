package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
public abstract class uk0 {
    public static final Matrix a = new Matrix();
    public static final RectF b = new RectF();
    public static final RectF c = new RectF();

    public static void a(xj5 xj5Var, Canvas canvas, RectF rectF, View view, ViewGroup viewGroup) {
        b(xj5Var, canvas, rectF, view, viewGroup, 255);
    }

    public static void b(xj5 xj5Var, Canvas canvas, RectF rectF, View view, ViewGroup viewGroup, int i) {
        boolean z;
        if (i > 0 && xj5Var != null) {
            RectF rectF2 = c;
            if (plc.c(view, viewGroup, rectF2)) {
                float f = rectF2.left;
                float f2 = rectF2.top;
                RectF rectF3 = b;
                rectF3.set(rectF);
                rectF3.offset(-f, -f2);
                boolean z2 = true;
                if (f == 0.0f && f2 == 0.0f) {
                    z = false;
                } else {
                    z = true;
                }
                if (i == 255) {
                    z2 = false;
                }
                if (z) {
                    canvas.save();
                    canvas.translate(f, f2);
                }
                if (z2) {
                    canvas.saveLayerAlpha(rectF3, i);
                }
                xj5Var.g(canvas, rectF3);
                if (z2) {
                    canvas.restore();
                }
                if (z) {
                    canvas.restore();
                }
            }
        }
    }

    public static void c(k05 k05Var, View view) {
        Bitmap bitmap;
        if (k05Var != null && view != null && view.getWidth() != 0 && view.getHeight() != 0 && (bitmap = k05Var.d) != null && !bitmap.isRecycled() && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            Matrix matrix = a;
            matrix.reset();
            matrix.setScale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
            k05Var.b.set(matrix);
        }
    }

    public static tk0 d(jl0 jl0Var, int i, int i2) {
        return new tk0(i, i2, jl0Var);
    }
}
