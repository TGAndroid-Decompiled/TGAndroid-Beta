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
public final class bha {
    public final aha[] a = new aha[vs8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final y65 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public bha() {
        int i = 0;
        while (true) {
            aha[] ahaVarArr = this.a;
            if (i < ahaVarArr.length) {
                ahaVarArr[i] = new aha();
                i++;
            } else {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new y65();
                this.f = 120;
                this.i = 1.0f;
                wn7.o0.put(new zga(this), Boolean.TRUE);
                return;
            }
        }
    }

    public static boolean d(aha ahaVar) {
        Bitmap bitmap;
        if (ahaVar.j && (bitmap = ahaVar.i) != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        y65 y65Var;
        float f6;
        int i2;
        aha i3 = i(i);
        boolean d = d(i3);
        y65 y65Var2 = i3.b;
        z65 z65Var = i3.c;
        z65 z65Var2 = i3.d;
        if (!d) {
            if (i3 != this.a[2] && (i2 = this.g) != 0) {
                z65Var2.a(ro2.l(i2, z65Var.b));
                y65Var = z65Var2;
            } else {
                y65Var = z65Var;
            }
        } else {
            b(i3);
            y65Var = y65Var2;
        }
        if (y65Var == y65Var2) {
            f6 = i3.k * f5;
        } else {
            f6 = f5;
        }
        y65Var.g(paint, f, f2, f3, f4, f6);
    }

    public final void b(aha ahaVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3 = ahaVar.i;
        Paint paint = ahaVar.e;
        int generationId = bitmap3.getGenerationId();
        int i = ahaVar.l;
        int i2 = this.j;
        if (i != i2 || ahaVar.m != generationId || ahaVar.n == null) {
            ahaVar.l = i2;
            ahaVar.m = generationId;
            float min = Math.min(1.0f, this.f / Math.max(bitmap3.getWidth(), bitmap3.getHeight()));
            int max = Math.max(1, Math.round(bitmap3.getWidth() * min));
            int max2 = Math.max(1, Math.round(bitmap3.getHeight() * min));
            Bitmap bitmap4 = ahaVar.n;
            if (bitmap4 == null || bitmap4.getWidth() != max || ahaVar.n.getHeight() != max2) {
                ahaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                ahaVar.o = new Canvas(ahaVar.n);
                ahaVar.b.b(ahaVar.n);
            }
            Rect rect = this.c;
            rect.set(0, 0, max, max2);
            paint.setAlpha(255);
            paint.setXfermode(this.d);
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && !bitmap5.isRecycled() && ((bitmap2 = this.h) == null || Build.VERSION.SDK_INT < 26 || bitmap2.getConfig() != t6a.e())) {
                bitmap = this.h;
            } else {
                bitmap = null;
            }
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                ahaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
            ahaVar.o.drawBitmap(bitmap3, rect2, rect, paint);
            paint.setXfermode(null);
            int i3 = this.g;
            if (i3 != 0 && ahaVar != this.a[2]) {
                ahaVar.o.drawColor(i3);
            }
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = nm.q;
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
        aha i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, x65 x65Var) {
        aha i2 = i(i);
        i2.h = x65Var;
        y65 y65Var = i2.b;
        if (x65Var == null) {
            x65Var = y65.s;
        }
        y65Var.d = x65Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, x65 x65Var) {
        for (int i : vs8.G(3)) {
            g(i, bitmap, x65Var);
        }
    }

    public final aha i(int i) {
        return this.a[vs8.F(i)];
    }
}
