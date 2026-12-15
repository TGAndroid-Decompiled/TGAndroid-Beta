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
public final class vha {
    public final uha[] a = new uha[ct8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final h55 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public vha() {
        int i = 0;
        while (true) {
            uha[] uhaVarArr = this.a;
            if (i < uhaVarArr.length) {
                uhaVarArr[i] = new uha();
                i++;
            } else {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new h55();
                this.f = 120;
                this.i = 1.0f;
                xn7.o0.put(new tha(this), Boolean.TRUE);
                return;
            }
        }
    }

    public static boolean d(uha uhaVar) {
        Bitmap bitmap;
        if (uhaVar.j && (bitmap = uhaVar.i) != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        h55 h55Var;
        float f6;
        int i2;
        uha i3 = i(i);
        boolean d = d(i3);
        h55 h55Var2 = i3.b;
        i55 i55Var = i3.c;
        i55 i55Var2 = i3.d;
        if (!d) {
            if (i3 != this.a[2] && (i2 = this.g) != 0) {
                i55Var2.a(hp2.k(i2, i55Var.b));
                h55Var = i55Var2;
            } else {
                h55Var = i55Var;
            }
        } else {
            b(i3);
            h55Var = h55Var2;
        }
        if (h55Var == h55Var2) {
            f6 = i3.k * f5;
        } else {
            f6 = f5;
        }
        h55Var.t(paint, f, f2, f3, f4, f6);
    }

    public final void b(uha uhaVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3 = uhaVar.i;
        Paint paint = uhaVar.e;
        int generationId = bitmap3.getGenerationId();
        int i = uhaVar.l;
        int i2 = this.j;
        if (i != i2 || uhaVar.m != generationId || uhaVar.n == null) {
            uhaVar.l = i2;
            uhaVar.m = generationId;
            float min = Math.min(1.0f, this.f / Math.max(bitmap3.getWidth(), bitmap3.getHeight()));
            int max = Math.max(1, Math.round(bitmap3.getWidth() * min));
            int max2 = Math.max(1, Math.round(bitmap3.getHeight() * min));
            Bitmap bitmap4 = uhaVar.n;
            if (bitmap4 == null || bitmap4.getWidth() != max || uhaVar.n.getHeight() != max2) {
                uhaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                uhaVar.o = new Canvas(uhaVar.n);
                uhaVar.b.c(uhaVar.n);
            }
            Rect rect = this.c;
            rect.set(0, 0, max, max2);
            paint.setAlpha(255);
            paint.setXfermode(this.d);
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && !bitmap5.isRecycled() && ((bitmap2 = this.h) == null || Build.VERSION.SDK_INT < 26 || bitmap2.getConfig() != Bitmap.Config.HARDWARE)) {
                bitmap = this.h;
            } else {
                bitmap = null;
            }
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                uhaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
            uhaVar.o.drawBitmap(bitmap3, rect2, rect, paint);
            paint.setXfermode(null);
            int i3 = this.g;
            if (i3 != 0 && uhaVar != this.a[2]) {
                uhaVar.o.drawColor(i3);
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
        uha i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, g55 g55Var) {
        uha i2 = i(i);
        i2.h = g55Var;
        h55 h55Var = i2.b;
        if (g55Var == null) {
            g55Var = h55.x;
        }
        h55Var.d = g55Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, g55 g55Var) {
        for (int i : ct8.G(3)) {
            g(i, bitmap, g55Var);
        }
    }

    public final uha i(int i) {
        return this.a[ct8.F(i)];
    }
}
