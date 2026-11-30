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
public final class ti7 {
    public static final float[] k = new float[4];
    public static final Matrix l = new Matrix();
    public final vy6 a = new vy6(new l07((byte) 16));
    public final kp b = new kp((byte) 10);
    public final aq4 c;
    public final ri7 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final Matrix i;
    public final RectF j;

    public ti7() {
        ?? obj = new Object();
        Paint paint = new Paint();
        obj.c = paint;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        obj.d = new si7(tileMode);
        obj.e = new si7(tileMode);
        obj.f = new si7(Shader.TileMode.REPEAT);
        obj.g = new dd((byte) 11, false);
        obj.h = new dd((byte) 11, false);
        obj.a = new float[4];
        paint.setFilterBitmap(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.c = obj;
        this.i = new Matrix();
        this.j = new RectF();
        if (Build.VERSION.SDK_INT >= 33) {
            this.d = new ri7();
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
        aq4 aq4Var = this.c;
        si7 si7Var = (si7) aq4Var.d;
        si7Var.b.set(matrix);
        BitmapShader bitmapShader = si7Var.d;
        if (bitmapShader != null) {
            bitmapShader.setLocalMatrix(matrix);
        }
        si7 si7Var2 = (si7) aq4Var.e;
        si7Var2.b.set(matrix);
        BitmapShader bitmapShader2 = si7Var2.d;
        if (bitmapShader2 != null) {
            bitmapShader2.setLocalMatrix(matrix);
        }
        ri7 ri7Var = this.d;
        if (ri7Var != null && Build.VERSION.SDK_INT >= 33) {
            float[] fArr = ri7Var.g;
            e(matrix, fArr);
            ri7Var.e.a(fArr);
            ri7Var.f.a(fArr);
        }
    }

    public final void b(Matrix matrix) {
        boolean z;
        aq4 aq4Var = this.c;
        float[] fArr = aq4Var.a;
        e(matrix, fArr);
        si7 si7Var = (si7) aq4Var.f;
        si7Var.b.set(matrix);
        BitmapShader bitmapShader = si7Var.d;
        if (bitmapShader != null) {
            bitmapShader.setLocalMatrix(matrix);
        }
        boolean z2 = false;
        if (d(fArr[0]) && d(fArr[1])) {
            z = true;
        } else {
            z = false;
        }
        si7Var.a(z);
        ri7 ri7Var = this.d;
        if (ri7Var != null && Build.VERSION.SDK_INT >= 33) {
            float[] fArr2 = ri7Var.g;
            e(matrix, fArr2);
            si7 si7Var2 = ri7Var.d;
            if (d(fArr2[0]) && d(fArr2[1])) {
                z2 = true;
            }
            si7Var2.a(z2);
            ri7Var.e.b(fArr2);
            ri7Var.f.b(fArr2);
        }
    }

    public final Paint c(Bitmap bitmap, Bitmap bitmap2, int i, int i2, int i3, boolean z) {
        Bitmap bitmap3;
        Bitmap bitmap4 = (Bitmap) this.a.H(bitmap2);
        if (i3 >= 0) {
            int o = en2.o(i, ((Color.alpha(i) * i2) * i3) / 25500);
            kp kpVar = this.b;
            tj0 tj0Var = (tj0) kpVar.c;
            if (tj0Var.a(bitmap) || o != kpVar.b || ((Bitmap) kpVar.d) == null) {
                Bitmap bitmap5 = (Bitmap) kpVar.d;
                if (bitmap5 == null || bitmap5.getWidth() != bitmap.getWidth() || ((Bitmap) kpVar.d).getHeight() != bitmap.getHeight()) {
                    kpVar.d = Bitmap.createBitmap(bitmap);
                }
                Utilities.applySoftLight(bitmap, (Bitmap) kpVar.d, o);
                tj0Var.b(bitmap);
                kpVar.b = o;
            }
            bitmap3 = (Bitmap) kpVar.d;
        } else {
            bitmap3 = null;
        }
        Bitmap bitmap6 = bitmap3;
        this.e = bitmap.getWidth();
        this.f = bitmap.getHeight();
        this.g = bitmap4.getWidth();
        this.h = bitmap4.getHeight();
        ri7 ri7Var = this.d;
        if (ri7Var != null && z && Build.VERSION.SDK_INT >= 33) {
            return ri7Var.a(bitmap, bitmap4, bitmap6, i2, i3);
        }
        aq4 aq4Var = this.c;
        dd ddVar = (dd) aq4Var.g;
        dd ddVar2 = (dd) aq4Var.h;
        si7 si7Var = (si7) aq4Var.e;
        Paint paint = (Paint) aq4Var.c;
        si7 si7Var2 = (si7) aq4Var.d;
        boolean b = si7Var2.b(bitmap);
        si7 si7Var3 = (si7) aq4Var.f;
        boolean b2 = b | si7Var3.b(bitmap4);
        if (i3 >= 0) {
            if ((b2 | si7Var.b(bitmap6)) || aq4Var.b != 1) {
                aq4Var.b = (byte) 1;
                paint.setShader(new ComposeShader(si7Var2.d, new ComposeShader(si7Var.d, si7Var3.d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
                return paint;
            }
        } else if ((b2 | ddVar2.s0(en2.o(-1, ((-i3) * i2) / 100)) | ddVar.s0(-16777216)) || aq4Var.b != 2) {
            aq4Var.b = (byte) 2;
            paint.setShader(new ComposeShader((cn2) ddVar.c, new ComposeShader(new ComposeShader(si7Var2.d, si7Var3.d, PorterDuff.Mode.DST_IN), (cn2) ddVar2.c, PorterDuff.Mode.MULTIPLY), PorterDuff.Mode.SRC_OVER));
            return paint;
        }
        return paint;
    }
}
