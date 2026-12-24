package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public abstract class nkc {
    public static final int[] a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] c = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] d = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] e = {5, 8, 10, 12};
    public static final int[] f = {6, 9, 12, 15};
    public static final int[] g = {2, 4, 6, 8};
    public static final int[] h = {9, 11, 13, 16};
    public static final int[] i = {5, 8, 10, 12};

    public static void a(int i2, Object obj) {
        if (obj != null && !g(i2, obj)) {
            ClassCastException classCastException = new ClassCastException(ho4.x(obj.getClass().getName(), " cannot be cast to ", nu9.k(i2, "kotlin.jvm.functions.Function")));
            ry5.d(classCastException, nkc.class.getName());
            throw classCastException;
        }
    }

    public static int b(byte[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nkc.b(byte[]):int");
    }

    public static int c(int i2) {
        if (i2 != 2147385345 && i2 != -25230976 && i2 != 536864768 && i2 != -14745368) {
            if (i2 != 1683496997 && i2 != 622876772) {
                if (i2 != 1078008818 && i2 != -233094848) {
                    if (i2 != 1908687592 && i2 != -398277519) {
                        return 0;
                    }
                    return 4;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    public static jf1 d(byte[] bArr) {
        byte[] bArr2;
        byte b2 = bArr[0];
        if (b2 != Byte.MAX_VALUE && b2 != 100 && b2 != 64 && b2 != 113) {
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            byte b3 = copyOf[0];
            if (b3 == -2 || b3 == -1 || b3 == 37 || b3 == -14 || b3 == -24) {
                for (int i2 = 0; i2 < copyOf.length - 1; i2 += 2) {
                    byte b4 = copyOf[i2];
                    int i3 = i2 + 1;
                    copyOf[i2] = copyOf[i3];
                    copyOf[i3] = b4;
                }
            }
            jf1 jf1Var = new jf1(copyOf.length, copyOf);
            if (copyOf[0] == 31) {
                jf1 jf1Var2 = new jf1(copyOf.length, copyOf);
                while (jf1Var2.b() >= 16) {
                    jf1Var2.n(2);
                    int f2 = jf1Var2.f(14) & 16383;
                    int min = Math.min(8 - jf1Var.d, 14);
                    int i4 = jf1Var.d;
                    int i5 = (8 - i4) - min;
                    int i6 = (65280 >> i4) | ((1 << i5) - 1);
                    byte[] bArr3 = jf1Var.b;
                    int i7 = jf1Var.c;
                    byte b5 = (byte) (bArr3[i7] & i6);
                    bArr3[i7] = b5;
                    int i8 = 14 - min;
                    bArr3[i7] = (byte) (b5 | ((f2 >>> i8) << i5));
                    int i9 = i7 + 1;
                    while (true) {
                        bArr2 = jf1Var.b;
                        if (i8 > 8) {
                            bArr2[i9] = (byte) (f2 >>> (i8 - 8));
                            i8 -= 8;
                            i9++;
                        }
                    }
                    int i10 = 8 - i8;
                    byte b6 = (byte) (bArr2[i9] & ((1 << i10) - 1));
                    bArr2[i9] = b6;
                    bArr2[i9] = (byte) (b6 | ((f2 & ((1 << i8) - 1)) << i10));
                    jf1Var.n(14);
                    jf1Var.a();
                }
            }
            jf1Var.j(copyOf.length, copyOf);
            return jf1Var;
        }
        return new jf1(bArr.length, bArr);
    }

    public static int e(int i2) {
        int i3;
        if ((i2 & 1) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        if ((i2 & 2) != 0) {
            i3 += 2;
        }
        if ((i2 & 4) != 0) {
            i3 += 2;
        }
        if ((i2 & 8) != 0) {
            i3++;
        }
        if ((i2 & 16) != 0) {
            i3++;
        }
        if ((i2 & 32) != 0) {
            i3 += 2;
        }
        if ((i2 & 64) != 0) {
            i3 += 2;
        }
        if ((i2 & 128) != 0) {
            i3++;
        }
        if ((i2 & 256) != 0) {
            i3++;
        }
        if ((i2 & 512) != 0) {
            i3 += 2;
        }
        if ((i2 & 1024) != 0) {
            i3 += 2;
        }
        if ((i2 & 2048) != 0) {
            i3 += 2;
        }
        if ((i2 & 4096) != 0) {
            i3++;
        }
        if ((i2 & 8192) != 0) {
            i3 += 2;
        }
        if ((i2 & 16384) != 0) {
            i3++;
        }
        if ((i2 & 32768) != 0) {
            return i3 + 2;
        }
        return i3;
    }

    public static boolean f(String str) {
        if (!Objects.equals(str, "audio/vnd.dts") && !Objects.equals(str, "audio/vnd.dts.hd")) {
            return false;
        }
        return true;
    }

    public static boolean g(int i2, Object obj) {
        int i3;
        if (obj instanceof pw4) {
            if (obj instanceof yw4) {
                i3 = ((yw4) obj).getArity();
            } else if (obj instanceof yv4) {
                i3 = 0;
            } else if (obj instanceof aw4) {
                i3 = 1;
            } else if (obj instanceof ow4) {
                i3 = 2;
            } else if (obj instanceof qw4) {
                i3 = 3;
            } else {
                i3 = -1;
            }
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public static defpackage.av3 h(byte[] r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nkc.h(byte[]):av3");
    }

    public static int i(jf1 jf1Var, int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && jf1Var.e(); i3++) {
            i2++;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 += 1 << iArr[i5];
        }
        return jf1Var.f(iArr[i2]) + i4;
    }

    public static is4 j(ab4 ab4Var, int i2, is4 is4Var) {
        int i3;
        m88 m88Var = new m88(i2);
        if (ab4Var.d(m88Var.a, 0, i2, true)) {
            ab4Var.i();
            int i4 = m88Var.i();
            if (c(i4) == 1) {
                if (m88Var.a() >= 10) {
                    byte[] bArr = new byte[10];
                    m88Var.k(0, 10, bArr);
                    int b2 = b(bArr);
                    if (b2 > 0 && m88Var.c >= b2 + 4) {
                        m88Var.N(b2);
                        i4 = m88Var.i();
                    }
                }
            }
            if (c(i4) == 2 && m88Var.a() >= 7) {
                int i5 = m88Var.b;
                byte[] bArr2 = new byte[7];
                m88Var.k(0, 7, bArr2);
                m88Var.N(i5);
                jf1 d2 = d(bArr2);
                d2.n(42);
                if (d2.e()) {
                    i3 = 12;
                } else {
                    i3 = 8;
                }
                int f2 = d2.f(i3) + 1;
                if (f2 > 0 && m88Var.a() >= f2) {
                    byte[] bArr3 = new byte[f2];
                    m88Var.k(0, f2, bArr3);
                    String str = h(bArr3).a;
                    if (str == null) {
                        str = "audio/vnd.dts.hd";
                    }
                    if (Objects.equals(is4Var.t, str)) {
                        return is4Var;
                    }
                    hs4 a2 = is4Var.a();
                    a2.s = yn7.n(str);
                    return new is4(a2);
                }
            }
        }
        return is4Var;
    }
}
