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
public final class era {
    public final dra[] a = new dra[g19.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final ab5 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public era() {
        int i = 0;
        while (true) {
            dra[] draVarArr = this.a;
            if (i < draVarArr.length) {
                draVarArr[i] = new dra();
                i++;
            } else {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new ab5();
                this.f = 120;
                this.i = 1.0f;
                zu7.o0.put(new cra(this), Boolean.TRUE);
                return;
            }
        }
    }

    public static boolean d(dra draVar) {
        Bitmap bitmap;
        if (draVar.j && (bitmap = draVar.i) != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        ab5 ab5Var;
        float f6;
        int i2;
        dra i3 = i(i);
        boolean d = d(i3);
        ab5 ab5Var2 = i3.b;
        bb5 bb5Var = i3.c;
        bb5 bb5Var2 = i3.d;
        if (!d) {
            if (i3 != this.a[2] && (i2 = this.g) != 0) {
                bb5Var2.a(gr2.l(i2, bb5Var.b));
                ab5Var = bb5Var2;
            } else {
                ab5Var = bb5Var;
            }
        } else {
            b(i3);
            ab5Var = ab5Var2;
        }
        if (ab5Var == ab5Var2) {
            f6 = i3.k * f5;
        } else {
            f6 = f5;
        }
        ab5Var.e(paint, f, f2, f3, f4, f6);
    }

    public final void b(dra draVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3 = draVar.i;
        Paint paint = draVar.e;
        int generationId = bitmap3.getGenerationId();
        int i = draVar.l;
        int i2 = this.j;
        if (i != i2 || draVar.m != generationId || draVar.n == null) {
            draVar.l = i2;
            draVar.m = generationId;
            float min = Math.min(1.0f, this.f / Math.max(bitmap3.getWidth(), bitmap3.getHeight()));
            int max = Math.max(1, Math.round(bitmap3.getWidth() * min));
            int max2 = Math.max(1, Math.round(bitmap3.getHeight() * min));
            Bitmap bitmap4 = draVar.n;
            if (bitmap4 == null || bitmap4.getWidth() != max || draVar.n.getHeight() != max2) {
                draVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                draVar.o = new Canvas(draVar.n);
                draVar.b.b(draVar.n);
            }
            Rect rect = this.c;
            rect.set(0, 0, max, max2);
            paint.setAlpha(255);
            paint.setXfermode(this.d);
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && !bitmap5.isRecycled() && ((bitmap2 = this.h) == null || Build.VERSION.SDK_INT < 26 || bitmap2.getConfig() != oga.f())) {
                bitmap = this.h;
            } else {
                bitmap = null;
            }
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                draVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
            draVar.o.drawBitmap(bitmap3, rect2, rect, paint);
            paint.setXfermode(null);
            int i3 = this.g;
            if (i3 != 0 && draVar != this.a[2]) {
                draVar.o.drawColor(i3);
            }
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = an.q;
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
        dra i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, za5 za5Var) {
        dra i2 = i(i);
        i2.h = za5Var;
        ab5 ab5Var = i2.b;
        if (za5Var == null) {
            za5Var = ab5.s;
        }
        ab5Var.d = za5Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, za5 za5Var) {
        for (int i : g19.G(3)) {
            g(i, bitmap, za5Var);
        }
    }

    public final dra i(int i) {
        return this.a[g19.F(i)];
    }
}
