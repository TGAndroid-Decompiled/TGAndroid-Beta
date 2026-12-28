package defpackage;
public abstract class t0i {
    public static java.lang.String a(android.content.Context r4, defpackage.nz6 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t0i.a(android.content.Context, nz6):java.lang.String");
    }

    public static int b(String str) {
        int h = sm7.h(str);
        if (h == 4) {
            return 2;
        }
        return h;
    }

    public static float c(dt4 dt4Var, dv5 dv5Var) {
        int i;
        int i2;
        int i3 = dt4Var.G;
        int i4 = dt4Var.B;
        int i5 = dt4Var.A;
        if (i3 % 180 == 0) {
            i2 = i5;
            i = i4;
        } else {
            i = i5;
            i2 = i4;
        }
        float f = 0.0f;
        for (int i6 = 0; i6 < dv5Var.size(); i6++) {
            py3 py3Var = (py3) dv5Var.get(i6);
            if (py3Var instanceof e55) {
                e55 e55Var = (e55) py3Var;
                if (py3Var instanceof d2a) {
                    float f2 = ((d2a) py3Var).a;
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
                } else if (!e55Var.d(i2, i)) {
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
