package defpackage;
public abstract class qdi {
    public static java.lang.String a(android.content.Context r4, defpackage.ww6 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qdi.a(android.content.Context, ww6):java.lang.String");
    }

    public static int b(String str) {
        int h = rj7.h(str);
        if (h == 4) {
            return 2;
        }
        return h;
    }

    public static float c(qq4 qq4Var, vr5 vr5Var) {
        int i;
        int i2;
        int i3 = qq4Var.G;
        int i4 = qq4Var.B;
        int i5 = qq4Var.A;
        if (i3 % 180 == 0) {
            i2 = i5;
            i = i4;
        } else {
            i = i5;
            i2 = i4;
        }
        float f = 0.0f;
        for (int i6 = 0; i6 < vr5Var.size(); i6++) {
            zw3 zw3Var = (zw3) vr5Var.get(i6);
            if (zw3Var instanceof l25) {
                l25 l25Var = (l25) zw3Var;
                if (zw3Var instanceof ay9) {
                    float f2 = ((ay9) zw3Var).a;
                    if (f2 % 90.0f == 0.0f) {
                        f += f2;
                        if (f % 180.0f == 0.0f) {
                            i2 = i5;
                            i = i4;
                        } else {
                            i = i5;
                            i2 = i4;
                        }
                    } else {
                        return -1.0f;
                    }
                } else if (!l25Var.d(i2, i)) {
                    return -1.0f;
                }
            } else {
                return -1.0f;
            }
        }
        float f3 = f % 360.0f;
        if (f3 % 90.0f == 0.0f) {
            return f3;
        }
        return -1.0f;
    }
}
