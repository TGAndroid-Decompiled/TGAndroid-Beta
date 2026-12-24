package defpackage;
public abstract class kqf {
    public static java.lang.String a(android.content.Context r4, defpackage.s67 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kqf.a(android.content.Context, s67):java.lang.String");
    }

    public static int b(String str) {
        int h = zt7.h(str);
        if (h == 4) {
            return 2;
        }
        return h;
    }

    public static float c(ix4 ix4Var, b16 b16Var) {
        int i;
        int i2;
        int i3 = ix4Var.G;
        int i4 = ix4Var.B;
        int i5 = ix4Var.A;
        if (i3 % 180 == 0) {
            i2 = i5;
            i = i4;
        } else {
            i = i5;
            i2 = i4;
        }
        float f = 0.0f;
        for (int i6 = 0; i6 < b16Var.size(); i6++) {
            w14 w14Var = (w14) b16Var.get(i6);
            if (w14Var instanceof m95) {
                m95 m95Var = (m95) w14Var;
                if (w14Var instanceof bca) {
                    float f2 = ((bca) w14Var).a;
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
                } else if (!m95Var.d(i2, i)) {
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
