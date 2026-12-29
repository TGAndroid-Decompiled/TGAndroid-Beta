package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public abstract class vm0 {
    public static final Matrix a = new Matrix();
    public static final RectF b = new RectF();
    public static final RectF c = new RectF();
    public static final ArrayList d = new ArrayList();
    public static final Matrix e = new Matrix();
    public static int f;

    public static void a(np5 np5Var, Canvas canvas, RectF rectF, View view, ViewGroup viewGroup) {
        b(np5Var, canvas, rectF, view, viewGroup, 255);
    }

    public static void b(np5 np5Var, Canvas canvas, RectF rectF, View view, ViewGroup viewGroup, int i) {
        boolean z;
        if (i > 0 && np5Var != null) {
            RectF rectF2 = c;
            if (tjf.c(view, viewGroup, rectF2)) {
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
                np5Var.e(canvas, rectF3);
                if (z2) {
                    canvas.restore();
                }
                if (z) {
                    canvas.restore();
                }
            }
        }
    }

    public static void c(Canvas canvas, RectF rectF, View view, j22 j22Var) {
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
                j22Var.a(canvas, rectF2);
            } finally {
                canvas.restoreToCount(save);
                f--;
            }
        }
    }

    public static void d(z65 z65Var, View view) {
        Bitmap bitmap;
        if (z65Var != null && view != null && view.getWidth() != 0 && view.getHeight() != 0 && (bitmap = z65Var.f) != null && !bitmap.isRecycled() && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            Matrix matrix = a;
            matrix.reset();
            matrix.setScale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
            z65Var.c(matrix);
        }
    }

    public static um0 e(in0 in0Var, int i, int i2) {
        return new um0(i, i2, in0Var);
    }
}
