package defpackage;
public abstract class l4i {
    public static java.lang.String a(android.content.Context r4, defpackage.u07 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4i.a(android.content.Context, u07):java.lang.String");
    }

    public static int b(String str) {
        int h = xn7.h(str);
        if (h == 4) {
            return 2;
        }
        return h;
    }

    public static float c(et4 et4Var, fv5 fv5Var) {
        int i;
        int i2;
        int i3 = et4Var.G;
        int i4 = et4Var.B;
        int i5 = et4Var.A;
        if (i3 % 180 == 0) {
            i2 = i5;
            i = i4;
        } else {
            i = i5;
            i2 = i4;
        }
        float f = 0.0f;
        for (int i6 = 0; i6 < fv5Var.size(); i6++) {
            qy3 qy3Var = (qy3) fv5Var.get(i6);
            if (qy3Var instanceof f55) {
                f55 f55Var = (f55) qy3Var;
                if (qy3Var instanceof y3a) {
                    float f2 = ((y3a) qy3Var).a;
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
                } else if (!f55Var.d(i2, i)) {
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
