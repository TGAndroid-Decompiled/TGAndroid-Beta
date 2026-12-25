package defpackage;
public abstract class glf {
    public static void a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float[] fArr) {
        float f9;
        float f10 = f3 - f;
        float f11 = f4 - f2;
        float hypot = (float) Math.hypot(f10, f11);
        float abs = Math.abs(f5);
        float f12 = (f10 * f6) + f;
        float f13 = (f11 * f6) + f2;
        if (hypot > 1.0E-4f && abs > 1.0E-4f) {
            float f14 = ((abs * abs) + ((hypot * hypot) / 4.0f)) / (abs * 2.0f);
            if (f5 > 0.0f) {
                f9 = 1.0f;
            } else {
                f9 = -1.0f;
            }
            float f15 = f14 - abs;
            float f16 = ((f + f3) / 2.0f) - ((((-f11) / hypot) * f9) * f15);
            float f17 = ((f2 + f4) / 2.0f) - (((f10 / hypot) * f9) * f15);
            float atan2 = (float) Math.atan2(f2 - f17, f - f16);
            float atan22 = ((float) Math.atan2(f4 - f17, f3 - f16)) - atan2;
            if (atan22 > 3.141592653589793d) {
                atan22 -= 6.2831855f;
            }
            if (atan22 < -3.141592653589793d) {
                atan22 += 6.2831855f;
            }
            double d = (atan22 * f6) + atan2;
            f12 = (((float) Math.cos(d)) * f14) + f16;
            f13 = (f14 * ((float) Math.sin(d))) + f17;
        }
        float f18 = 1.1f * f7;
        fArr[0] = ((d(f12, f18, 1.0f - f18) - f12) * f8) + f12;
        fArr[1] = ((d(f13, 1.04f * f7, 1.0f - (1.16f * f7)) - f13) * f8) + f13;
        fArr[2] = f7;
    }

    public static float b(float f, int i) {
        float f2;
        if (i != 0 && i != 1) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        return y50.y(f2, f, 0.70710677f, 0.5f);
    }

    public static float c(float f, int i) {
        float f2;
        if (i != 1 && i != 2) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        return y50.y(f2, f, 0.70710677f, 0.5f);
    }

    public static float d(float f, float f2, float f3) {
        if (f3 < f2) {
            return (f2 + f3) / 2.0f;
        }
        if (f3 - f2 < 0.12f) {
            return Math.max(f2, Math.min(f3, f));
        }
        float f4 = f3 - 0.06f;
        if (f > f4) {
            return (((float) Math.tanh((f - f4) / 0.06f)) * 0.06f) + f4;
        }
        float f5 = f2 + 0.06f;
        if (f < f5) {
            return f5 - (((float) Math.tanh((f5 - f) / 0.06f)) * 0.06f);
        }
        return f;
    }

    public static void e(float f, float f2, float f3, float f4, float[] fArr, float[] fArr2) {
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11 = f2 - 0.5f;
        float f12 = f3 - 0.5f;
        float hypot = (float) Math.hypot(f11, f12);
        int i = (hypot > 1.0E-4f ? 1 : (hypot == 1.0E-4f ? 0 : -1));
        if (i > 0) {
            f5 = f11 / hypot;
        } else {
            f5 = 0.70710677f;
        }
        if (i > 0) {
            f6 = f12 / hypot;
        } else {
            f6 = -0.70710677f;
        }
        if (f2 >= 0.5f) {
            f7 = 1.0f;
        } else {
            f7 = -1.0f;
        }
        if (f3 < 0.5f) {
            f8 = 1.0f;
        } else {
            f8 = -1.0f;
        }
        float f13 = -f6;
        if ((f8 * f5) + (f7 * f13) >= 0.0f) {
            f9 = 1.0f;
        } else {
            f9 = -1.0f;
        }
        float f14 = f13 * f9;
        float f15 = f5 * f9;
        float f16 = f4 / 0.5f;
        float max = Math.max(0.04f, Math.min(0.18f, hypot * 0.42f));
        double d = f;
        float pow = (float) Math.pow(d, 2.5d);
        float pow2 = (float) Math.pow(1.0f - f, 2.5d);
        float pow3 = (float) Math.pow(Math.sin(d * 3.141592653589793d), 2.0d);
        if ((f12 * f14) - (f11 * f15) >= 0.0f) {
            f10 = 1.0f;
        } else {
            f10 = -1.0f;
        }
        float f17 = max * f10;
        float f18 = 1.0f - f16;
        a(f2, f3, 0.5f, 0.5f, f17, f, y50.A(f18, pow, f16, 2.0f), pow3, fArr);
        a(0.5f, 0.5f, f2, f3, f17, f, (1.0f - ((1.0f - pow2) * f18)) / 2.0f, pow3, fArr2);
    }

    public static float f(float f) {
        float j = yw2.j(f, 0.36f, 0.27999997f, 1.0f, 0.0f);
        return bxb.B(j, 2.0f, 3.0f, j * j);
    }
}
