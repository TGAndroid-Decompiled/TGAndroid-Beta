package defpackage;

import android.graphics.Path;
import java.util.Arrays;
public abstract class i6a {
    public static final float[] a = new float[512];
    public static final float[] b = new float[512];
    public static final float[][] c = new float[4];

    static {
        double d;
        double d2;
        double d3;
        float[][] fArr;
        int i;
        int i2;
        double[] f;
        double d4;
        double d5;
        int i3 = 512;
        int i4 = 4;
        int i5 = 0;
        while (true) {
            d = 512.0d;
            d2 = 6.283185307179586d;
            if (i5 >= 512) {
                break;
            }
            double d6 = (i5 * 6.283185307179586d) / 512.0d;
            a[i5] = (float) Math.cos(d6);
            b[i5] = (float) Math.sin(d6);
            i5++;
        }
        int i6 = 0;
        while (i6 < i4) {
            float[][] fArr2 = c;
            int i7 = 1;
            double d7 = 1.0d;
            int i8 = i4;
            if (i6 != 1) {
                char c2 = 2;
                i2 = 0;
                char c3 = 3;
                if (i6 != 2) {
                    if (i6 != 3) {
                        f = new double[i3];
                        Arrays.fill(f, 1.0d);
                    } else {
                        f = new double[i3];
                        int i9 = 0;
                        while (i9 < i3) {
                            double d8 = (i9 * d2) / d;
                            f[i9] = Math.pow(Math.pow(Math.abs(Math.sin(d8)), 3.5d) + Math.pow(Math.abs(Math.cos(d8)), 3.5d), -0.2857142857142857d);
                            i9++;
                            d2 = d2;
                            d = 512.0d;
                        }
                    }
                    d3 = d2;
                    fArr = fArr2;
                    i = 1;
                } else {
                    d3 = d2;
                    int i10 = 6;
                    double[] dArr = new double[6];
                    double[] dArr2 = new double[6];
                    int i11 = 0;
                    while (i11 < 6) {
                        char c4 = c2;
                        double d9 = (i11 * 1.0471975511965976d) - 1.5707963267948966d;
                        dArr[i11] = Math.cos(d9);
                        dArr2[i11] = Math.sin(d9);
                        i11++;
                        c2 = c4;
                        c3 = c3;
                    }
                    char c5 = c2;
                    char c6 = c3;
                    double[][] dArr3 = new double[6];
                    int i12 = 0;
                    while (i12 < i10) {
                        int i13 = (i12 + 5) % 6;
                        int i14 = i12 + 1;
                        int i15 = i14 % 6;
                        float[][] fArr3 = fArr2;
                        double hypot = Math.hypot(dArr[i13] - dArr[i12], dArr2[i13] - dArr2[i12]);
                        double hypot2 = Math.hypot(dArr[i15] - dArr[i12], dArr2[i15] - dArr2[i12]);
                        double d10 = dArr[i13];
                        double d11 = dArr[i12];
                        double d12 = (d10 - d11) / hypot;
                        double d13 = dArr2[i13];
                        double d14 = dArr2[i12];
                        double d15 = (d13 - d14) / hypot;
                        double d16 = (dArr[i15] - d11) / hypot2;
                        double d17 = (dArr2[i15] - d14) / hypot2;
                        double acos = Math.acos(Math.max(-1.0d, Math.min(d7, (d15 * d17) + (d12 * d16)))) / 2.0d;
                        double tan = 0.3d / Math.tan(acos);
                        int i16 = i7;
                        double d18 = d12 + d16;
                        double[][] dArr4 = dArr3;
                        double d19 = d15 + d17;
                        double hypot3 = Math.hypot(d18, d19);
                        double sin = (((d18 / hypot3) * 0.3d) / Math.sin(acos)) + dArr[i12];
                        double sin2 = (((d19 / hypot3) * 0.3d) / Math.sin(acos)) + dArr2[i12];
                        double d20 = dArr[i12];
                        double d21 = (d12 * tan) + d20;
                        double d22 = dArr2[i12];
                        double d23 = (d15 * tan) + d22;
                        double d24 = (d16 * tan) + d20;
                        double d25 = (d17 * tan) + d22;
                        double atan2 = Math.atan2(d23 - sin2, d21 - sin);
                        int i17 = i10;
                        double[] dArr5 = dArr;
                        double atan22 = Math.atan2(d25 - sin2, d24 - sin) - atan2;
                        while (atan22 > 3.141592653589793d) {
                            atan22 -= d3;
                        }
                        while (atan22 < -3.141592653589793d) {
                            atan22 += d3;
                        }
                        double[] dArr6 = new double[8];
                        dArr6[0] = d21;
                        dArr6[i16] = d23;
                        dArr6[c5] = sin;
                        dArr6[c6] = sin2;
                        dArr6[i8] = atan2;
                        dArr6[5] = atan22 + atan2;
                        dArr6[i17] = d24;
                        dArr6[7] = d25;
                        dArr4[i12] = dArr6;
                        i10 = i17;
                        i7 = i16;
                        i12 = i14;
                        fArr2 = fArr3;
                        dArr = dArr5;
                        dArr3 = dArr4;
                        d7 = 1.0d;
                    }
                    double[][] dArr7 = dArr3;
                    int i18 = i10;
                    fArr = fArr2;
                    i = i7;
                    double[] dArr8 = new double[2880];
                    double[] dArr9 = new double[2880];
                    int i19 = 0;
                    for (int i20 = 0; i20 < i18; i20++) {
                        double[] dArr10 = dArr7[(i20 + 5) % i18];
                        double d26 = dArr10[i18];
                        double d27 = dArr10[7];
                        int i21 = 0;
                        while (true) {
                            d5 = 240.0d;
                            if (i21 >= 240) {
                                break;
                            }
                            double d28 = i21 / 240.0d;
                            double[] dArr11 = dArr7[i20];
                            dArr8[i19] = ((dArr11[0] - d26) * d28) + d26;
                            dArr9[i19] = ((dArr11[i] - d27) * d28) + d27;
                            i21++;
                            i19++;
                        }
                        int i22 = 0;
                        while (i22 < 240) {
                            double[] dArr12 = dArr7[i20];
                            double d29 = dArr12[i8];
                            double d30 = d5;
                            double d31 = (((dArr12[5] - d29) * i22) / d30) + d29;
                            dArr8[i19] = k09.d(d31, 0.3d, dArr12[c5]);
                            dArr9[i19] = (Math.sin(d31) * 0.3d) + dArr7[i20][c6];
                            i22++;
                            i19++;
                            d5 = d30;
                        }
                    }
                    f = f(e(d(dArr8, dArr9), 0.04d));
                }
            } else {
                d3 = d2;
                fArr = fArr2;
                i = 1;
                i2 = 0;
                double[] dArr13 = new double[20000];
                double[] dArr14 = new double[20000];
                for (int i23 = 0; i23 < 20000; i23++) {
                    double d32 = (i23 * d3) / 20000.0d;
                    double sin3 = Math.sin(d32);
                    dArr13[i23] = 16.0d * sin3 * sin3 * sin3;
                    dArr14[i23] = -((((Math.cos(d32) * 13.0d) - (Math.cos(d32 * 2.0d) * 5.0d)) - (Math.cos(3.0d * d32) * 2.0d)) - Math.cos(d32 * 4.0d));
                }
                int i24 = 0;
                double d33 = 0.0d;
                double d34 = 0.0d;
                double d35 = 0.0d;
                while (i24 < 20000) {
                    int i25 = i24 + 1;
                    int i26 = i25 % 20000;
                    double d36 = dArr13[i24];
                    double d37 = dArr14[i26];
                    double d38 = dArr13[i26];
                    double d39 = dArr14[i24];
                    double d40 = (d36 * d37) - (d38 * d39);
                    d33 += d40;
                    d34 += (d36 + d38) * d40;
                    d35 = ((d39 + d37) * d40) + d35;
                    i24 = i25;
                }
                double d41 = d33 * 0.5d * 6.0d;
                double d42 = d34 / d41;
                double d43 = d35 / d41;
                for (int i27 = 0; i27 < 20000; i27++) {
                    dArr13[i27] = dArr13[i27] - d42;
                    dArr14[i27] = dArr14[i27] - d43;
                }
                double[] d44 = d(dArr13, dArr14);
                double d45 = 0.0d;
                for (int i28 = 0; i28 < 512; i28++) {
                    d45 = Math.max(d45, d44[i28]);
                }
                for (int i29 = 0; i29 < 512; i29++) {
                    d44[i29] = d44[i29] / d45;
                }
                int i30 = 0;
                for (int i31 = 512; i30 < i31; i31 = 512) {
                    d44[i30] = (d44[i30] * 0.52d) + 0.48d;
                    i30++;
                }
                f = f(e(d44, 0.12d));
            }
            int length = f.length;
            double d46 = 0.0d;
            for (int i32 = i2; i32 < length; i32++) {
                d46 = Math.max(d46, f[i32]);
            }
            if (i6 == i) {
                d4 = 0.96d;
            } else {
                d4 = 1.0d;
            }
            float[] fArr4 = new float[512];
            for (int i33 = i2; i33 < 512; i33++) {
                fArr4[i33] = (float) ((f[i33] / d46) * d4);
            }
            fArr[i6] = fArr4;
            i6++;
            i3 = 512;
            i4 = i8;
            d2 = d3;
            d = 512.0d;
        }
    }

    public static void a(float f, float f2, float f3, float[] fArr, float[] fArr2) {
        for (int i = 0; i < 512; i++) {
            float b2 = b(i, fArr) * f3;
            int i2 = i << 1;
            fArr2[i2] = (a[i] * b2) + f;
            fArr2[i2 + 1] = (b2 * b[i]) + f2;
        }
    }

    public static float b(int i, float[] fArr) {
        float f = 0.0f;
        for (int i2 = 0; i2 < 4; i2++) {
            float f2 = fArr[i2];
            if (f2 != 0.0f) {
                f += f2 * c[i2][i];
            }
        }
        return f * 0.5f;
    }

    public static void c(Path path, float[] fArr, float f, float f2, float f3) {
        path.rewind();
        int length = fArr.length;
        float f4 = 0.0f;
        int i = 0;
        float f5 = 0.0f;
        while (i <= length) {
            int i2 = i % length;
            float[] fArr2 = a;
            float f6 = fArr2[i2];
            float f7 = fArr[i2];
            float y = y50.y(f6, f7, f3, f);
            float[] fArr3 = b;
            float y2 = y50.y(fArr3[i2], f7, f3, f2);
            if (i == 0) {
                int i3 = length - 1;
                float f8 = fArr2[i3];
                float f9 = fArr[i3];
                path.moveTo((y50.y(f8, f9, f3, f) + y) / 2.0f, (y50.y(fArr3[i3], f9, f3, f2) + y2) / 2.0f);
            } else {
                path.quadTo(f4, f5, (f4 + y) / 2.0f, (f5 + y2) / 2.0f);
            }
            i++;
            f5 = y2;
            f4 = y;
        }
        path.close();
    }

    public static double[] d(double[] dArr, double[] dArr2) {
        int i;
        double[] dArr3 = dArr;
        int length = dArr3.length;
        double[] dArr4 = new double[512];
        int i2 = 0;
        while (i2 < length) {
            double d = dArr3[i2];
            double d2 = dArr2[i2];
            i2++;
            int i3 = i2 % length;
            double d3 = dArr3[i3];
            double d4 = dArr2[i3];
            double atan2 = Math.atan2(d2, d);
            double atan22 = Math.atan2(d4, d3) - atan2;
            if (atan22 > 3.141592653589793d) {
                atan22 -= 6.283185307179586d;
            }
            if (atan22 < -3.141592653589793d) {
                atan22 += 6.283185307179586d;
            }
            int i4 = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
            double d5 = atan2 + atan22;
            if (i4 >= 0) {
                d5 = atan2;
                atan2 = d5;
            }
            double[] dArr5 = dArr4;
            int ceil = (int) Math.ceil((d5 / 6.283185307179586d) * 512.0d);
            int floor = (int) Math.floor((atan2 / 6.283185307179586d) * 512.0d);
            while (ceil <= floor) {
                double d6 = (ceil * 6.283185307179586d) / 512.0d;
                double cos = Math.cos(d6);
                double sin = Math.sin(d6);
                double d7 = d3 - d;
                double d8 = d4 - d2;
                double d9 = (cos * d8) - (sin * d7);
                if (Math.abs(d9) >= 1.0E-12d) {
                    double d10 = ((d * sin) - (d2 * cos)) / d9;
                    if (d10 >= -1.0E-9d && d10 <= 1.000000001d) {
                        double d11 = (((d10 * d8) + d2) * sin) + (((d7 * d10) + d) * cos);
                        int i5 = ((ceil % 512) + 512) % 512;
                        if (d11 > 0.0d) {
                            i = length;
                            dArr5[i5] = Math.max(dArr5[i5], d11);
                            ceil++;
                            length = i;
                        }
                    }
                }
                i = length;
                ceil++;
                length = i;
            }
            dArr3 = dArr;
            dArr4 = dArr5;
        }
        return dArr4;
    }

    public static double[] e(double[] dArr, double d) {
        int length = dArr.length;
        double d2 = 6.283185307179586d / length;
        int ceil = (int) Math.ceil((d / d2) * 3.0d);
        if (ceil <= 0) {
            return dArr;
        }
        double[] dArr2 = new double[(ceil << 1) + 1];
        int i = -ceil;
        double d3 = 0.0d;
        for (int i2 = i; i2 <= ceil; i2++) {
            double d4 = i2 * d2;
            double exp = Math.exp(((-d4) * d4) / ((2.0d * d) * d));
            dArr2[i2 + ceil] = exp;
            d3 += exp;
        }
        double[] dArr3 = new double[length];
        for (int i3 = 0; i3 < length; i3++) {
            double d5 = 0.0d;
            for (int i4 = i; i4 <= ceil; i4++) {
                d5 += dArr[(((i3 + i4) % length) + length) % length] * dArr2[i4 + ceil];
            }
            dArr3[i3] = d5 / d3;
        }
        return dArr3;
    }

    public static double[] f(double[] dArr) {
        int length = dArr.length;
        double[] dArr2 = new double[length];
        for (int i = 0; i < length; i++) {
            dArr2[i] = (dArr[i] + dArr[((((length / 2) - i) % length) + length) % length]) / 2.0d;
        }
        return dArr2;
    }
}
