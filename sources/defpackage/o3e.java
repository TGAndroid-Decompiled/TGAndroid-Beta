package defpackage;

import android.opengl.Matrix;
import java.util.Arrays;
import java.util.List;
public abstract class o3e {
    public static final float[][] a = {new float[]{1.0f, 0.0f, 0.0f, 1.0f}, new float[]{-1.0f, 0.0f, 0.0f, 1.0f}, new float[]{0.0f, 1.0f, 0.0f, 1.0f}, new float[]{0.0f, -1.0f, 0.0f, 1.0f}, new float[]{0.0f, 0.0f, 1.0f, 1.0f}, new float[]{0.0f, 0.0f, -1.0f, 1.0f}};

    public static float[] a(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        boolean z;
        if (fArr2.length == 4) {
            z = true;
        } else {
            z = false;
        }
        alf.e("Expecting 4 plane parameters", z);
        float f = fArr[0];
        float f2 = fArr3[0];
        float f3 = fArr2[0];
        float f4 = fArr[1];
        float f5 = fArr3[1];
        float f6 = fArr2[1];
        float f7 = fArr[2];
        float f8 = fArr3[2];
        float f9 = fArr2[2];
        float f10 = ((f7 - f8) * f9) + ((f4 - f5) * f6) + ((f - f2) * f3);
        float f11 = fArr4[0] - f2;
        float f12 = fArr4[1] - f5;
        float f13 = fArr4[2] - f8;
        float f14 = f10 / ((f9 * f13) + ((f6 * f12) + (f3 * f11)));
        return new float[]{(f11 * f14) + f2, (f12 * f14) + f5, (f13 * f14) + f8, 1.0f};
    }

    public static d6b b(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        alf.e("inputWidth must be positive", z);
        if (i2 <= 0) {
            z2 = false;
        }
        alf.e("inputHeight must be positive", z2);
        d6b d6bVar = new d6b(i, i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            d6bVar = ((rz6) list.get(i3)).e(d6bVar.a, d6bVar.b);
        }
        return d6bVar;
    }

    public static boolean c(float[] fArr, float[] fArr2) {
        boolean z;
        if (fArr2.length == 4) {
            z = true;
        } else {
            z = false;
        }
        alf.e("Expecting 4 plane parameters", z);
        if ((fArr2[2] * fArr[2]) + (fArr2[1] * fArr[1]) + (fArr2[0] * fArr[0]) > fArr2[3]) {
            return false;
        }
        return true;
    }

    public static zq9 d(float[] fArr, zq9 zq9Var) {
        ime.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        int i2 = 0;
        while (i < zq9Var.d) {
            float[] fArr2 = new float[4];
            float[] fArr3 = fArr;
            Matrix.multiplyMV(fArr2, 0, fArr3, 0, (float[]) zq9Var.get(i), 0);
            float f = fArr2[0];
            float f2 = fArr2[3];
            fArr2[0] = f / f2;
            fArr2[1] = fArr2[1] / f2;
            fArr2[2] = fArr2[2] / f2;
            fArr2[3] = 1.0f;
            int i3 = i2 + 1;
            int b = v06.b(objArr.length, i3);
            if (b > objArr.length) {
                objArr = Arrays.copyOf(objArr, b);
            }
            objArr[i2] = fArr2;
            i++;
            i2 = i3;
            fArr = fArr3;
        }
        return b16.o(i2, objArr);
    }
}
