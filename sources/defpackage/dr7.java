package defpackage;

import android.os.Build;
public abstract class dr7 {
    public static volatile boolean a = false;
    public static final StringBuilder b = new StringBuilder();
    public static final int[] c = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    public static String a() {
        String str = "mips";
        String str2 = "armeabi";
        try {
            String str3 = Build.CPU_ABI;
            if (str3.equalsIgnoreCase("x86_64")) {
                str = "x86_64";
            } else if (str3.equalsIgnoreCase("arm64-v8a")) {
                str = "arm64-v8a";
            } else if (str3.equalsIgnoreCase("armeabi-v7a")) {
                str = "armeabi-v7a";
            } else {
                if (!str3.equalsIgnoreCase("armeabi")) {
                    if (str3.equalsIgnoreCase("x86")) {
                        str = "x86";
                    } else if (!str3.equalsIgnoreCase("mips")) {
                        if (o21.a) {
                            cg4.d("Unsupported arch: ".concat(str3));
                        }
                    }
                }
                str = "armeabi";
            }
            str2 = str;
        } catch (Exception e) {
            cg4.g(e, true);
        }
        String property = System.getProperty("os.arch");
        if (property != null && property.contains("686")) {
            return "x86";
        }
        return str2;
    }

    public static void b(int i, t68 t68Var) {
        t68Var.K(7);
        byte[] bArr = t68Var.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    public static synchronized void c(android.content.Context r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr7.c(android.content.Context):void");
    }

    public static boolean d(android.content.Context r6, java.io.File r7, java.io.File r8, java.lang.String r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr7.d(android.content.Context, java.io.File, java.io.File, java.lang.String):boolean");
    }

    public static defpackage.j4 e(defpackage.nf1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr7.e(nf1):j4");
    }

    public static void f(nf1 nf1Var, i4 i4Var) {
        int f = nf1Var.f(5);
        nf1Var.n(2);
        if (nf1Var.e()) {
            nf1Var.n(5);
        }
        if (f >= 7 && f <= 10) {
            nf1Var.m();
        }
        if (nf1Var.e()) {
            int f2 = nf1Var.f(3);
            if (i4Var.b == -1 && f >= 0 && f <= 15 && (f2 == 0 || f2 == 1)) {
                i4Var.b = f;
            }
            if (nf1Var.e()) {
                h(nf1Var);
            }
        }
    }

    public static void g(nf1 nf1Var, i4 i4Var) {
        nf1Var.n(2);
        boolean e = nf1Var.e();
        int f = nf1Var.f(8);
        for (int i = 0; i < f; i++) {
            nf1Var.n(2);
            if (nf1Var.e()) {
                nf1Var.n(5);
            }
            if (e) {
                nf1Var.n(24);
            } else {
                if (nf1Var.e()) {
                    if (!nf1Var.e()) {
                        nf1Var.n(4);
                    }
                    i4Var.c = nf1Var.f(6) + 1;
                }
                nf1Var.n(4);
            }
        }
        if (nf1Var.e()) {
            nf1Var.n(3);
            if (nf1Var.e()) {
                h(nf1Var);
            }
        }
    }

    public static void h(nf1 nf1Var) {
        int f = nf1Var.f(6);
        if (f >= 2 && f <= 42) {
            nf1Var.n(f << 3);
            return;
        }
        throw w68.d(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(f)));
    }
}
