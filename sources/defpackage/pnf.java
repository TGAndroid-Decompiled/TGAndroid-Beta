package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.Arrays;
public final class pnf {
    public int b;
    public int c;
    public int[] d;
    public float[] e;
    public float[] f;
    public float[] h;
    public int[] i;
    public final RectF a = new RectF();
    public final long g = SystemClock.uptimeMillis();
    public final Paint j = new Paint();
    public float k = -1.0f;

    public static float b(int i, int i2) {
        int i3 = (i * (-1640531527)) + i2;
        int i4 = (i3 ^ (i3 >>> 16)) * 2146121005;
        int i5 = (i4 ^ (i4 >>> 15)) * (-2073254261);
        return ((i5 ^ (i5 >>> 16)) >>> 8) * 5.9604645E-8f;
    }

    public final boolean a() {
        float[] fArr;
        if (this.e != null) {
            float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.g)) / 1000.0f;
            for (float f : this.e) {
                if (f > -1.0E7f && uptimeMillis - f < 1.205f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c(Bitmap bitmap, RectF rectF, float f, float f2) {
        boolean z;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        RectF rectF2 = this.a;
        if (rectF2.equals(rectF) && width == this.b && height == this.c && this.e != null) {
            z = true;
        } else {
            z = false;
        }
        int[] iArr = new int[width * height];
        this.d = iArr;
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        if (z) {
            return;
        }
        rectF2.set(rectF);
        this.b = width;
        this.c = height;
        int i = (width << 1) * 3;
        float[] fArr = new float[i];
        this.e = fArr;
        this.f = new float[i];
        Arrays.fill(fArr, -1.0E7f);
        Arrays.fill(this.f, -1.0f);
        d(f, f2, -1000.0f);
    }

    public final boolean d(float f, float f2, float f3) {
        boolean z;
        boolean z2;
        float[] fArr;
        boolean z3 = false;
        for (int i = 0; i < 2; i++) {
            for (int i2 = 0; i2 < this.b; i2++) {
                RectF rectF = this.a;
                int i3 = this.b;
                float width = ((rectF.width() * (i2 + 0.5f)) / i3) + rectF.left;
                if (i != 0 ? width > f2 : width < f) {
                    z = true;
                } else {
                    z = false;
                }
                int i4 = ((i3 * i) + i2) * 3;
                if (this.e[i4] > -1.0E7f && this.f[i4] < 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z) {
                    if (!z2) {
                        int i5 = 2;
                        while (true) {
                            fArr = this.e;
                            if (i5 <= 0) {
                                break;
                            }
                            int i6 = i4 + i5;
                            int i7 = i6 - 1;
                            fArr[i6] = fArr[i7];
                            float[] fArr2 = this.f;
                            fArr2[i6] = fArr2[i7];
                            i5--;
                        }
                        fArr[i4] = f3;
                        this.f[i4] = -1.0f;
                        z3 = true;
                    }
                } else if (z2) {
                    this.f[i4] = f3;
                }
            }
        }
        return z3;
    }
}
