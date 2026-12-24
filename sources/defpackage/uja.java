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
public final class uja {
    public final tja[] a = new tja[vu8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final t55 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public uja() {
        int i = 0;
        while (true) {
            tja[] tjaVarArr = this.a;
            if (i < tjaVarArr.length) {
                tjaVarArr[i] = new tja();
                i++;
            } else {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new t55();
                this.f = 120;
                this.i = 1.0f;
                cp7.o0.put(new sja(this), Boolean.TRUE);
                return;
            }
        }
    }

    public static boolean d(tja tjaVar) {
        Bitmap bitmap;
        if (tjaVar.j && (bitmap = tjaVar.i) != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        t55 t55Var;
        float f6;
        int i2;
        tja i3 = i(i);
        boolean d = d(i3);
        t55 t55Var2 = i3.b;
        u55 u55Var = i3.c;
        u55 u55Var2 = i3.d;
        if (!d) {
            if (i3 != this.a[2] && (i2 = this.g) != 0) {
                u55Var2.a(fp2.l(i2, u55Var.b));
                t55Var = u55Var2;
            } else {
                t55Var = u55Var;
            }
        } else {
            b(i3);
            t55Var = t55Var2;
        }
        if (t55Var == t55Var2) {
            f6 = i3.k * f5;
        } else {
            f6 = f5;
        }
        t55Var.d(paint, f, f2, f3, f4, f6);
    }

    public final void b(tja tjaVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3 = tjaVar.i;
        Paint paint = tjaVar.e;
        int generationId = bitmap3.getGenerationId();
        int i = tjaVar.l;
        int i2 = this.j;
        if (i != i2 || tjaVar.m != generationId || tjaVar.n == null) {
            tjaVar.l = i2;
            tjaVar.m = generationId;
            float min = Math.min(1.0f, this.f / Math.max(bitmap3.getWidth(), bitmap3.getHeight()));
            int max = Math.max(1, Math.round(bitmap3.getWidth() * min));
            int max2 = Math.max(1, Math.round(bitmap3.getHeight() * min));
            Bitmap bitmap4 = tjaVar.n;
            if (bitmap4 == null || bitmap4.getWidth() != max || tjaVar.n.getHeight() != max2) {
                tjaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                tjaVar.o = new Canvas(tjaVar.n);
                tjaVar.b.b(tjaVar.n);
            }
            Rect rect = this.c;
            rect.set(0, 0, max, max2);
            paint.setAlpha(255);
            paint.setXfermode(this.d);
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && !bitmap5.isRecycled() && ((bitmap2 = this.h) == null || Build.VERSION.SDK_INT < 26 || bitmap2.getConfig() != d0a.f())) {
                bitmap = this.h;
            } else {
                bitmap = null;
            }
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                tjaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
            tjaVar.o.drawBitmap(bitmap3, rect2, rect, paint);
            paint.setXfermode(null);
            int i3 = this.g;
            if (i3 != 0 && tjaVar != this.a[2]) {
                tjaVar.o.drawColor(i3);
            }
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = bm.q;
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
        tja i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, s55 s55Var) {
        tja i2 = i(i);
        i2.h = s55Var;
        t55 t55Var = i2.b;
        if (s55Var == null) {
            s55Var = t55.s;
        }
        t55Var.d = s55Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, s55 s55Var) {
        for (int i : vu8.G(3)) {
            g(i, bitmap, s55Var);
        }
    }

    public final tja i(int i) {
        return this.a[vu8.F(i)];
    }
}
