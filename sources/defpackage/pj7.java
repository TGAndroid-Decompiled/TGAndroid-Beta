package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import org.telegram.messenger.Utilities;
public final class pj7 {
    public static final float[] k = new float[4];
    public static final Matrix l = new Matrix();
    public final oz6 a = new oz6(new c17((byte) 21));
    public final kq b = new kq((byte) 10);
    public final fq4 c;
    public final nj7 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final Matrix i;
    public final RectF j;

    public pj7() {
        ?? obj = new Object();
        Paint paint = new Paint();
        obj.c = paint;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        obj.d = new oj7(tileMode);
        obj.e = new oj7(tileMode);
        obj.f = new oj7(Shader.TileMode.REPEAT);
        obj.g = new ee((byte) 11, false);
        obj.h = new ee((byte) 11, false);
        obj.a = new float[4];
        paint.setFilterBitmap(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.c = obj;
        this.i = new Matrix();
        this.j = new RectF();
        if (Build.VERSION.SDK_INT >= 33) {
            this.d = new nj7();
        } else {
            this.d = null;
        }
    }

    public static boolean d(float f) {
        if (Math.abs(f - 1.0f) <= 1.0E-4f) {
            return true;
        }
        return false;
    }

    public static void e(Matrix matrix, float[] fArr) {
        Matrix matrix2 = l;
        matrix.invert(matrix2);
        float[] fArr2 = k;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 1.0f;
        fArr2[3] = 1.0f;
        matrix2.mapPoints(fArr2);
        fArr[0] = fArr2[2] - fArr2[0];
        fArr[1] = fArr2[3] - fArr2[1];
        fArr[2] = fArr2[0];
        fArr[3] = fArr2[1];
    }

    public final void a(RectF rectF) {
        RectF rectF2 = this.j;
        rectF2.set(0.0f, 0.0f, this.e, this.f);
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        Matrix matrix = this.i;
        matrix.setRectToRect(rectF2, rectF, scaleToFit);
        fq4 fq4Var = this.c;
        oj7 oj7Var = (oj7) fq4Var.d;
        oj7Var.b.set(matrix);
        BitmapShader bitmapShader = oj7Var.d;
        if (bitmapShader != null) {
            bitmapShader.setLocalMatrix(matrix);
        }
        oj7 oj7Var2 = (oj7) fq4Var.e;
        oj7Var2.b.set(matrix);
        BitmapShader bitmapShader2 = oj7Var2.d;
        if (bitmapShader2 != null) {
            bitmapShader2.setLocalMatrix(matrix);
        }
        nj7 nj7Var = this.d;
        if (nj7Var != null && Build.VERSION.SDK_INT >= 33) {
            float[] fArr = nj7Var.g;
            e(matrix, fArr);
            nj7Var.e.a(fArr);
            nj7Var.f.a(fArr);
        }
    }

    public final void b(Matrix matrix) {
        boolean z;
        fq4 fq4Var = this.c;
        float[] fArr = fq4Var.a;
        e(matrix, fArr);
        oj7 oj7Var = (oj7) fq4Var.f;
        oj7Var.b.set(matrix);
        BitmapShader bitmapShader = oj7Var.d;
        if (bitmapShader != null) {
            bitmapShader.setLocalMatrix(matrix);
        }
        boolean z2 = false;
        if (d(fArr[0]) && d(fArr[1])) {
            z = true;
        } else {
            z = false;
        }
        oj7Var.a(z);
        nj7 nj7Var = this.d;
        if (nj7Var != null && Build.VERSION.SDK_INT >= 33) {
            float[] fArr2 = nj7Var.g;
            e(matrix, fArr2);
            oj7 oj7Var2 = nj7Var.d;
            if (d(fArr2[0]) && d(fArr2[1])) {
                z2 = true;
            }
            oj7Var2.a(z2);
            nj7Var.e.b(fArr2);
            nj7Var.f.b(fArr2);
        }
    }

    public final Paint c(Bitmap bitmap, Bitmap bitmap2, int i, int i2, int i3, boolean z) {
        Bitmap bitmap3;
        Bitmap bitmap4 = (Bitmap) this.a.G(bitmap2);
        if (i3 >= 0) {
            int p = co2.p(i, ((Color.alpha(i) * i2) * i3) / 25500);
            kq kqVar = this.b;
            tk0 tk0Var = (tk0) kqVar.c;
            if (tk0Var.a(bitmap) || p != kqVar.b || ((Bitmap) kqVar.d) == null) {
                Bitmap bitmap5 = (Bitmap) kqVar.d;
                if (bitmap5 == null || bitmap5.getWidth() != bitmap.getWidth() || ((Bitmap) kqVar.d).getHeight() != bitmap.getHeight()) {
                    kqVar.d = Bitmap.createBitmap(bitmap);
                }
                Utilities.applySoftLight(bitmap, (Bitmap) kqVar.d, p);
                tk0Var.b(bitmap);
                kqVar.b = p;
            }
            bitmap3 = (Bitmap) kqVar.d;
        } else {
            bitmap3 = null;
        }
        Bitmap bitmap6 = bitmap3;
        this.e = bitmap.getWidth();
        this.f = bitmap.getHeight();
        this.g = bitmap4.getWidth();
        this.h = bitmap4.getHeight();
        nj7 nj7Var = this.d;
        if (nj7Var != null && z && Build.VERSION.SDK_INT >= 33) {
            return nj7Var.a(bitmap, bitmap4, bitmap6, i2, i3);
        }
        fq4 fq4Var = this.c;
        ee eeVar = (ee) fq4Var.g;
        ee eeVar2 = (ee) fq4Var.h;
        oj7 oj7Var = (oj7) fq4Var.e;
        Paint paint = (Paint) fq4Var.c;
        oj7 oj7Var2 = (oj7) fq4Var.d;
        boolean b = oj7Var2.b(bitmap);
        oj7 oj7Var3 = (oj7) fq4Var.f;
        boolean b2 = b | oj7Var3.b(bitmap4);
        if (i3 >= 0) {
            if ((b2 | oj7Var.b(bitmap6)) || fq4Var.b != 1) {
                fq4Var.b = (byte) 1;
                paint.setShader(new ComposeShader(oj7Var2.d, new ComposeShader(oj7Var.d, oj7Var3.d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
                return paint;
            }
        } else if ((b2 | eeVar2.r0(co2.p(-1, ((-i3) * i2) / 100)) | eeVar.r0(-16777216)) || fq4Var.b != 2) {
            fq4Var.b = (byte) 2;
            paint.setShader(new ComposeShader((ao2) eeVar.c, new ComposeShader(new ComposeShader(oj7Var2.d, oj7Var3.d, PorterDuff.Mode.DST_IN), (ao2) eeVar2.c, PorterDuff.Mode.MULTIPLY), PorterDuff.Mode.SRC_OVER));
            return paint;
        }
        return paint;
    }
}
