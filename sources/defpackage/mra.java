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
public final class mra {
    public final lra[] a = new lra[j19.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final gb5 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public mra() {
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.a;
            if (i < lraVarArr.length) {
                lraVarArr[i] = new lra();
                i++;
            } else {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new gb5();
                this.f = 120;
                this.i = 1.0f;
                dv7.o0.put(new kra(this), Boolean.TRUE);
                return;
            }
        }
    }

    public static boolean d(lra lraVar) {
        Bitmap bitmap;
        if (lraVar.j && (bitmap = lraVar.i) != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        gb5 gb5Var;
        float f6;
        int i2;
        lra i3 = i(i);
        boolean d = d(i3);
        gb5 gb5Var2 = i3.b;
        hb5 hb5Var = i3.c;
        hb5 hb5Var2 = i3.d;
        if (!d) {
            if (i3 != this.a[2] && (i2 = this.g) != 0) {
                hb5Var2.a(or2.l(i2, hb5Var.b));
                gb5Var = hb5Var2;
            } else {
                gb5Var = hb5Var;
            }
        } else {
            b(i3);
            gb5Var = gb5Var2;
        }
        if (gb5Var == gb5Var2) {
            f6 = i3.k * f5;
        } else {
            f6 = f5;
        }
        gb5Var.f(paint, f, f2, f3, f4, f6);
    }

    public final void b(lra lraVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3 = lraVar.i;
        Paint paint = lraVar.e;
        int generationId = bitmap3.getGenerationId();
        int i = lraVar.l;
        int i2 = this.j;
        if (i != i2 || lraVar.m != generationId || lraVar.n == null) {
            lraVar.l = i2;
            lraVar.m = generationId;
            float min = Math.min(1.0f, this.f / Math.max(bitmap3.getWidth(), bitmap3.getHeight()));
            int max = Math.max(1, Math.round(bitmap3.getWidth() * min));
            int max2 = Math.max(1, Math.round(bitmap3.getHeight() * min));
            Bitmap bitmap4 = lraVar.n;
            if (bitmap4 == null || bitmap4.getWidth() != max || lraVar.n.getHeight() != max2) {
                lraVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                lraVar.o = new Canvas(lraVar.n);
                lraVar.b.b(lraVar.n);
            }
            Rect rect = this.c;
            rect.set(0, 0, max, max2);
            paint.setAlpha(255);
            paint.setXfermode(this.d);
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && !bitmap5.isRecycled() && ((bitmap2 = this.h) == null || Build.VERSION.SDK_INT < 26 || bitmap2.getConfig() != vga.e())) {
                bitmap = this.h;
            } else {
                bitmap = null;
            }
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                lraVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
            lraVar.o.drawBitmap(bitmap3, rect2, rect, paint);
            paint.setXfermode(null);
            int i3 = this.g;
            if (i3 != 0 && lraVar != this.a[2]) {
                lraVar.o.drawColor(i3);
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
        lra i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, fb5 fb5Var) {
        lra i2 = i(i);
        i2.h = fb5Var;
        gb5 gb5Var = i2.b;
        if (fb5Var == null) {
            fb5Var = gb5.s;
        }
        gb5Var.d = fb5Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, fb5 fb5Var) {
        for (int i : j19.G(3)) {
            g(i, bitmap, fb5Var);
        }
    }

    public final lra i(int i) {
        return this.a[j19.F(i)];
    }
}
