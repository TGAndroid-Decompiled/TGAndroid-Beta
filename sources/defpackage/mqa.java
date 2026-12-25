package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import java.util.Arrays;
public final class mqa {
    public final lqa[] a = new lqa[k09.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final eb5 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public mqa() {
        int i = 0;
        while (true) {
            lqa[] lqaVarArr = this.a;
            if (i < lqaVarArr.length) {
                lqaVarArr[i] = new lqa();
                i++;
            } else {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new eb5();
                this.f = 120;
                this.i = 1.0f;
                pu7.o0.put(new kqa(this), Boolean.TRUE);
                return;
            }
        }
    }

    public static boolean d(lqa lqaVar) {
        Bitmap bitmap;
        if (lqaVar.j && (bitmap = lqaVar.i) != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        eb5 eb5Var;
        float f6;
        int i2;
        lqa i3 = i(i);
        boolean d = d(i3);
        eb5 eb5Var2 = i3.b;
        fb5 fb5Var = i3.c;
        fb5 fb5Var2 = i3.d;
        if (!d) {
            if (i3 != this.a[2] && (i2 = this.g) != 0) {
                fb5Var2.a(mr2.l(i2, fb5Var.b));
                eb5Var = fb5Var2;
            } else {
                eb5Var = fb5Var;
            }
        } else {
            b(i3);
            eb5Var = eb5Var2;
        }
        if (eb5Var == eb5Var2) {
            f6 = i3.k * f5;
        } else {
            f6 = f5;
        }
        eb5Var.f(paint, f, f2, f3, f4, f6);
    }

    public final void b(lqa lqaVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3 = lqaVar.i;
        Paint paint = lqaVar.e;
        int generationId = bitmap3.getGenerationId();
        int i = lqaVar.l;
        int i2 = this.j;
        if (i != i2 || lqaVar.m != generationId || lqaVar.n == null) {
            lqaVar.l = i2;
            lqaVar.m = generationId;
            float min = Math.min(1.0f, this.f / Math.max(bitmap3.getWidth(), bitmap3.getHeight()));
            int max = Math.max(1, Math.round(bitmap3.getWidth() * min));
            int max2 = Math.max(1, Math.round(bitmap3.getHeight() * min));
            Bitmap bitmap4 = lqaVar.n;
            if (bitmap4 == null || bitmap4.getWidth() != max || lqaVar.n.getHeight() != max2) {
                lqaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                lqaVar.o = new Canvas(lqaVar.n);
                lqaVar.b.b(lqaVar.n);
            }
            Rect rect = this.c;
            rect.set(0, 0, max, max2);
            paint.setAlpha(255);
            paint.setXfermode(this.d);
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && !bitmap5.isRecycled() && ((bitmap2 = this.h) == null || Build.VERSION.SDK_INT < 26 || bitmap2.getConfig() != wfa.f())) {
                bitmap = this.h;
            } else {
                bitmap = null;
            }
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                lqaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
            lqaVar.o.drawBitmap(bitmap3, rect2, rect, paint);
            paint.setXfermode(null);
            int i3 = this.g;
            if (i3 != 0 && lqaVar != this.a[2]) {
                lqaVar.o.drawColor(i3);
            }
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = cn.q;
        a(i, paint, point.x, point.y, 0.0f, 0.0f, 1.0f);
        return paint;
    }

    public final boolean e() {
        return d(this.a[0]);
    }

    public final void f(int i, ColorMatrix colorMatrix, int i2) {
        float[] fArr;
        float[] fArr2;
        boolean z;
        lqa i3 = i(i);
        ColorMatrixColorFilter colorMatrixColorFilter = null;
        if (colorMatrix != null) {
            fArr = colorMatrix.getArray();
        } else {
            fArr = null;
        }
        i3.k = i2 / 255.0f;
        if (Arrays.equals(fArr, i3.a)) {
            return;
        }
        if (fArr != null) {
            fArr2 = (float[]) fArr.clone();
        } else {
            fArr2 = null;
        }
        i3.a = fArr2;
        if (colorMatrix != null) {
            z = true;
        } else {
            z = false;
        }
        i3.j = z;
        Paint paint = i3.e;
        if (colorMatrix != null) {
            colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        }
        paint.setColorFilter(colorMatrixColorFilter);
        i3.l = -1;
    }

    public final void g(int i, Bitmap bitmap, db5 db5Var) {
        lqa i2 = i(i);
        i2.h = db5Var;
        eb5 eb5Var = i2.b;
        if (db5Var == null) {
            db5Var = eb5.s;
        }
        eb5Var.d = db5Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, db5 db5Var) {
        for (int i : k09.G(3)) {
            g(i, bitmap, db5Var);
        }
    }

    public final lqa i(int i) {
        return this.a[k09.F(i)];
    }
}
