package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.os.Build;
import java.lang.ref.WeakReference;
public final class cia {
    public static final Matrix e = new Matrix();
    public static final float[] f = new float[4];
    public final Shader.TileMode a;
    public WeakReference b;
    public boolean c;
    public BitmapShader d;

    public cia(Shader.TileMode tileMode) {
        this.a = tileMode;
    }

    public static boolean a(float f2) {
        if (Math.abs(f2 - 1.0f) <= 1.0E-4f) {
            return true;
        }
        return false;
    }

    public static void d(Matrix matrix, float[] fArr) {
        Matrix matrix2 = e;
        matrix.invert(matrix2);
        float[] fArr2 = f;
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

    public final void b(boolean z) {
        int i;
        if (this.c != z) {
            this.c = z;
            BitmapShader bitmapShader = this.d;
            if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                bitmapShader.setFilterMode(i);
            }
        }
    }

    public final boolean c(Bitmap bitmap) {
        int i;
        WeakReference weakReference;
        if (this.d != null && (weakReference = this.b) != null && weakReference.get() == bitmap) {
            return false;
        }
        this.b = new WeakReference(bitmap);
        Shader.TileMode tileMode = this.a;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.d = bitmapShader;
        if (Build.VERSION.SDK_INT >= 33) {
            if (this.c) {
                i = 1;
            } else {
                i = 2;
            }
            bitmapShader.setFilterMode(i);
        }
        return true;
    }
}
