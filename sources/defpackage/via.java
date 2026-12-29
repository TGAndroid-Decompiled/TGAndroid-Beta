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
public final class via {
    public final uia[] a = new uia[nu8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final z65 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public via() {
        int i = 0;
        while (true) {
            uia[] uiaVarArr = this.a;
            if (i < uiaVarArr.length) {
                uiaVarArr[i] = new uia();
                i++;
            } else {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new z65();
                this.f = 120;
                this.i = 1.0f;
                bp7.o0.put(new tia(this), Boolean.TRUE);
                return;
            }
        }
    }

    public static boolean d(uia uiaVar) {
        Bitmap bitmap;
        if (uiaVar.j && (bitmap = uiaVar.i) != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        z65 z65Var;
        float f6;
        int i2;
        uia i3 = i(i);
        boolean d = d(i3);
        z65 z65Var2 = i3.b;
        a75 a75Var = i3.c;
        a75 a75Var2 = i3.d;
        if (!d) {
            if (i3 != this.a[2] && (i2 = this.g) != 0) {
                a75Var2.a(so2.l(i2, a75Var.b));
                z65Var = a75Var2;
            } else {
                z65Var = a75Var;
            }
        } else {
            b(i3);
            z65Var = z65Var2;
        }
        if (z65Var == z65Var2) {
            f6 = i3.k * f5;
        } else {
            f6 = f5;
        }
        z65Var.g(paint, f, f2, f3, f4, f6);
    }

    public final void b(uia uiaVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3 = uiaVar.i;
        Paint paint = uiaVar.e;
        int generationId = bitmap3.getGenerationId();
        int i = uiaVar.l;
        int i2 = this.j;
        if (i != i2 || uiaVar.m != generationId || uiaVar.n == null) {
            uiaVar.l = i2;
            uiaVar.m = generationId;
            float min = Math.min(1.0f, this.f / Math.max(bitmap3.getWidth(), bitmap3.getHeight()));
            int max = Math.max(1, Math.round(bitmap3.getWidth() * min));
            int max2 = Math.max(1, Math.round(bitmap3.getHeight() * min));
            Bitmap bitmap4 = uiaVar.n;
            if (bitmap4 == null || bitmap4.getWidth() != max || uiaVar.n.getHeight() != max2) {
                uiaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                uiaVar.o = new Canvas(uiaVar.n);
                uiaVar.b.b(uiaVar.n);
            }
            Rect rect = this.c;
            rect.set(0, 0, max, max2);
            paint.setAlpha(255);
            paint.setXfermode(this.d);
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && !bitmap5.isRecycled() && ((bitmap2 = this.h) == null || Build.VERSION.SDK_INT < 26 || bitmap2.getConfig() != xha.f())) {
                bitmap = this.h;
            } else {
                bitmap = null;
            }
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                uiaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
            uiaVar.o.drawBitmap(bitmap3, rect2, rect, paint);
            paint.setXfermode(null);
            int i3 = this.g;
            if (i3 != 0 && uiaVar != this.a[2]) {
                uiaVar.o.drawColor(i3);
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
        uia i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, y65 y65Var) {
        uia i2 = i(i);
        i2.h = y65Var;
        z65 z65Var = i2.b;
        if (y65Var == null) {
            y65Var = z65.s;
        }
        z65Var.d = y65Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, y65 y65Var) {
        for (int i : nu8.G(3)) {
            g(i, bitmap, y65Var);
        }
    }

    public final uia i(int i) {
        return this.a[nu8.F(i)];
    }
}
