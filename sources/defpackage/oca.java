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
public final class oca {
    public final nca[] a = new nca[qp8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final f45 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public oca() {
        int i = 0;
        while (true) {
            nca[] ncaVarArr = this.a;
            if (i < ncaVarArr.length) {
                ncaVarArr[i] = new nca();
                i++;
            } else {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new f45();
                this.f = 120;
                this.i = 1.0f;
                vk7.o0.put(new mca(this), Boolean.TRUE);
                return;
            }
        }
    }

    public static boolean d(nca ncaVar) {
        Bitmap bitmap;
        if (ncaVar.j && (bitmap = ncaVar.i) != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        f45 f45Var;
        float f6;
        int i2;
        nca i3 = i(i);
        boolean d = d(i3);
        f45 f45Var2 = i3.b;
        g45 g45Var = i3.c;
        g45 g45Var2 = i3.d;
        if (!d) {
            if (i3 != this.a[2] && (i2 = this.g) != 0) {
                g45Var2.a(en2.l(i2, g45Var.b));
                f45Var = g45Var2;
            } else {
                f45Var = g45Var;
            }
        } else {
            b(i3);
            f45Var = f45Var2;
        }
        if (f45Var == f45Var2) {
            f6 = i3.k * f5;
        } else {
            f6 = f5;
        }
        f45Var.d(paint, f, f2, f3, f4, f6);
    }

    public final void b(nca ncaVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3 = ncaVar.i;
        Paint paint = ncaVar.e;
        int generationId = bitmap3.getGenerationId();
        int i = ncaVar.l;
        int i2 = this.j;
        if (i != i2 || ncaVar.m != generationId || ncaVar.n == null) {
            ncaVar.l = i2;
            ncaVar.m = generationId;
            float min = Math.min(1.0f, this.f / Math.max(bitmap3.getWidth(), bitmap3.getHeight()));
            int max = Math.max(1, Math.round(bitmap3.getWidth() * min));
            int max2 = Math.max(1, Math.round(bitmap3.getHeight() * min));
            Bitmap bitmap4 = ncaVar.n;
            if (bitmap4 == null || bitmap4.getWidth() != max || ncaVar.n.getHeight() != max2) {
                ncaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                ncaVar.o = new Canvas(ncaVar.n);
                ncaVar.b.b(ncaVar.n);
            }
            Rect rect = this.c;
            rect.set(0, 0, max, max2);
            paint.setAlpha(255);
            paint.setXfermode(this.d);
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && !bitmap5.isRecycled() && ((bitmap2 = this.h) == null || Build.VERSION.SDK_INT < 26 || bitmap2.getConfig() != qba.e())) {
                bitmap = this.h;
            } else {
                bitmap = null;
            }
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                ncaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
            ncaVar.o.drawBitmap(bitmap3, rect2, rect, paint);
            paint.setXfermode(null);
            int i3 = this.g;
            if (i3 != 0 && ncaVar != this.a[2]) {
                ncaVar.o.drawColor(i3);
            }
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = pm.q;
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
        nca i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, e45 e45Var) {
        nca i2 = i(i);
        i2.h = e45Var;
        f45 f45Var = i2.b;
        if (e45Var == null) {
            e45Var = f45.s;
        }
        f45Var.d = e45Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, e45 e45Var) {
        for (int i : qp8.G(3)) {
            g(i, bitmap, e45Var);
        }
    }

    public final nca i(int i) {
        return this.a[qp8.F(i)];
    }
}
