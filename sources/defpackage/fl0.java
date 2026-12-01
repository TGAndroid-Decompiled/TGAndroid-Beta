package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public abstract class fl0 {
    public static final Matrix a = new Matrix();
    public static final RectF b = new RectF();
    public static final RectF c = new RectF();
    public static final ArrayList d = new ArrayList();
    public static final Matrix e = new Matrix();
    public static int f;

    public static void a(yl5 yl5Var, Canvas canvas, RectF rectF, View view, ViewGroup viewGroup) {
        b(yl5Var, canvas, rectF, view, viewGroup, 255);
    }

    public static void b(yl5 yl5Var, Canvas canvas, RectF rectF, View view, ViewGroup viewGroup, int i) {
        boolean z;
        if (i > 0 && yl5Var != null) {
            RectF rectF2 = c;
            if (eoc.c(view, viewGroup, rectF2)) {
                float f2 = rectF2.left;
                float f3 = rectF2.top;
                RectF rectF3 = b;
                rectF3.set(rectF);
                rectF3.offset(-f2, -f3);
                boolean z2 = true;
                if (f2 == 0.0f && f3 == 0.0f) {
                    z = false;
                } else {
                    z = true;
                }
                if (i == 255) {
                    z2 = false;
                }
                if (z) {
                    canvas.save();
                    canvas.translate(f2, f3);
                }
                if (z2) {
                    canvas.saveLayerAlpha(rectF3, i);
                }
                yl5Var.e(canvas, rectF3);
                if (z2) {
                    canvas.restore();
                }
                if (z) {
                    canvas.restore();
                }
            }
        }
    }

    public static void c(Canvas canvas, RectF rectF, View view, w12 w12Var) {
        if (view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            int i = f;
            ArrayList arrayList = d;
            if (i == arrayList.size()) {
                arrayList.add(new RectF());
            }
            int i2 = f;
            f = i2 + 1;
            RectF rectF2 = (RectF) arrayList.get(i2);
            int save = canvas.save();
            try {
                canvas.translate(view.getLeft(), view.getTop());
                rectF2.set(rectF);
                rectF2.offset(-view.getLeft(), -view.getTop());
                Matrix matrix = view.getMatrix();
                if (!matrix.isIdentity()) {
                    canvas.concat(matrix);
                    Matrix matrix2 = e;
                    if (matrix.invert(matrix2)) {
                        matrix2.mapRect(rectF2);
                    }
                }
                int scrollX = view.getScrollX();
                int scrollY = view.getScrollY();
                if (scrollX != 0 || scrollY != 0) {
                    canvas.translate(-scrollX, -scrollY);
                    rectF2.offset(scrollX, scrollY);
                }
                float alpha = view.getAlpha();
                if (alpha < 1.0f) {
                    canvas.saveLayerAlpha(rectF2, (int) (alpha * 255.0f));
                }
                w12Var.a(canvas, rectF2);
            } finally {
                canvas.restoreToCount(save);
                f--;
            }
        }
    }

    public static void d(c25 c25Var, View view) {
        Bitmap bitmap;
        if (c25Var != null && view != null && view.getWidth() != 0 && view.getHeight() != 0 && (bitmap = c25Var.d) != null && !bitmap.isRecycled() && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            Matrix matrix = a;
            matrix.reset();
            matrix.setScale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
            c25Var.b.set(matrix);
        }
    }

    public static el0 e(ul0 ul0Var, int i, int i2) {
        return new el0(i, i2, ul0Var);
    }
}
