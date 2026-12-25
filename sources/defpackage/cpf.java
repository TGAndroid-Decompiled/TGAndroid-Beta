package defpackage;
public abstract class cpf {
    public static java.lang.String a(android.content.Context r4, defpackage.d67 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cpf.a(android.content.Context, d67):java.lang.String");
    }

    public static int b(String str) {
        int h = lt7.h(str);
        if (h == 4) {
            return 2;
        }
        return h;
    }

    public static float c(gx4 gx4Var, x06 x06Var) {
        int i;
        int i2;
        int i3 = gx4Var.G;
        int i4 = gx4Var.B;
        int i5 = gx4Var.A;
        if (i3 % 180 == 0) {
            i2 = i5;
            i = i4;
        } else {
            i = i5;
            i2 = i4;
        }
        float f = 0.0f;
        for (int i6 = 0; i6 < x06Var.size(); i6++) {
            u14 u14Var = (u14) x06Var.get(i6);
            if (u14Var instanceof k95) {
                k95 k95Var = (k95) u14Var;
                if (u14Var instanceof bba) {
                    float f2 = ((bba) u14Var).a;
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
                } else if (!k95Var.d(i2, i)) {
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
