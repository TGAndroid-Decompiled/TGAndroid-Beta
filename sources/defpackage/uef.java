package defpackage;
public abstract class uef {
    public static int a(byte[] bArr, int i, fq6 fq6Var) {
        int f = f(bArr, i, fq6Var);
        int i2 = fq6Var.b;
        if (i2 >= 0) {
            if (i2 <= bArr.length - f) {
                if (i2 == 0) {
                    fq6Var.d = c8e.c;
                    return f;
                }
                fq6Var.d = c8e.l(f, i2, bArr);
                return f + i2;
            }
            i8d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        i8d.m("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        return 0;
    }

    public static int b(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static int c(doe doeVar, int i, byte[] bArr, int i2, int i3, dge dgeVar, fq6 fq6Var) {
        ffe zze = doeVar.zze();
        doe doeVar2 = doeVar;
        byte[] bArr2 = bArr;
        int i4 = i3;
        fq6 fq6Var2 = fq6Var;
        int k = k(zze, doeVar2, bArr2, i2, i4, fq6Var2);
        doeVar2.zzf(zze);
        fq6Var2.d = zze;
        dgeVar.add(zze);
        while (k < i4) {
            fq6 fq6Var3 = fq6Var2;
            int i5 = i4;
            int f = f(bArr2, k, fq6Var3);
            if (i != fq6Var3.b) {
                break;
            }
            byte[] bArr3 = bArr2;
            doe doeVar3 = doeVar2;
            ffe zze2 = doeVar3.zze();
            k = k(zze2, doeVar3, bArr3, f, i5, fq6Var3);
            doeVar2 = doeVar3;
            bArr2 = bArr3;
            i4 = i5;
            fq6Var2 = fq6Var3;
            doeVar2.zzf(zze2);
            fq6Var2.d = zze2;
            dgeVar.add(zze2);
        }
        return k;
    }

    public static int d(byte[] bArr, int i, dge dgeVar, fq6 fq6Var) {
        kfe kfeVar = (kfe) dgeVar;
        int f = f(bArr, i, fq6Var);
        int i2 = fq6Var.b + f;
        while (f < i2) {
            f = f(bArr, f, fq6Var);
            kfeVar.j(fq6Var.b);
        }
        if (f == i2) {
            return f;
        }
        i8d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int e(int i, byte[] bArr, int i2, int i3, kre kreVar, fq6 fq6Var) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 5) {
                                kreVar.c(i, Integer.valueOf(b(bArr, i2)));
                                return i2 + 4;
                            }
                            i8d.m("Protocol message contained an invalid tag (zero).");
                            return 0;
                        }
                        int i5 = (i & (-8)) | 4;
                        kre b = kre.b();
                        int i6 = fq6Var.c + 1;
                        fq6Var.c = i6;
                        if (i6 < 100) {
                            int i7 = 0;
                            while (true) {
                                if (i2 >= i3) {
                                    break;
                                }
                                int f = f(bArr, i2, fq6Var);
                                int i8 = fq6Var.b;
                                if (i8 == i5) {
                                    i7 = i8;
                                    i2 = f;
                                    break;
                                }
                                i2 = e(i8, bArr, f, i3, b, fq6Var);
                                i7 = i8;
                            }
                            fq6Var.c--;
                            if (i2 <= i3 && i7 == i5) {
                                kreVar.c(i, b);
                                return i2;
                            }
                            i8d.m("Failed to parse the message.");
                            return 0;
                        }
                        i8d.m("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                        return 0;
                    }
                    int f2 = f(bArr, i2, fq6Var);
                    int i9 = fq6Var.b;
                    if (i9 >= 0) {
                        if (i9 <= bArr.length - f2) {
                            if (i9 == 0) {
                                kreVar.c(i, c8e.c);
                            } else {
                                kreVar.c(i, c8e.l(f2, i9, bArr));
                            }
                            return f2 + i9;
                        }
                        i8d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return 0;
                    }
                    i8d.m("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                    return 0;
                }
                kreVar.c(i, Long.valueOf(l(i2, bArr)));
                return i2 + 8;
            }
            int i10 = i(bArr, i2, fq6Var);
            kreVar.c(i, Long.valueOf(fq6Var.a));
            return i10;
        }
        i8d.m("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    public static int f(byte[] bArr, int i, fq6 fq6Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            fq6Var.b = b;
            return i2;
        }
        return g(b, bArr, i2, fq6Var);
    }

    public static int g(int i, byte[] bArr, int i2, fq6 fq6Var) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            fq6Var.b = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            fq6Var.b = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            fq6Var.b = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            fq6Var.b = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] < 0) {
                i10 = i12;
            } else {
                fq6Var.b = i11;
                return i12;
            }
        }
    }

    public static int h(int i, byte[] bArr, int i2, int i3, dge dgeVar, fq6 fq6Var) {
        kfe kfeVar = (kfe) dgeVar;
        int f = f(bArr, i2, fq6Var);
        kfeVar.j(fq6Var.b);
        while (f < i3) {
            int f2 = f(bArr, f, fq6Var);
            if (i != fq6Var.b) {
                break;
            }
            f = f(bArr, f2, fq6Var);
            kfeVar.j(fq6Var.b);
        }
        return f;
    }

    public static int i(byte[] bArr, int i, fq6 fq6Var) {
        byte b;
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            fq6Var.a = j;
            return i2;
        }
        int i3 = i + 2;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | ((b2 & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (b & Byte.MAX_VALUE) << i4;
            b2 = bArr[i3];
            i3 = i5;
        }
        fq6Var.a = j2;
        return i3;
    }

    public static int j(Object obj, doe doeVar, byte[] bArr, int i, int i2, int i3, fq6 fq6Var) {
        nme nmeVar = (nme) doeVar;
        int i4 = fq6Var.c + 1;
        fq6Var.c = i4;
        if (i4 < 100) {
            int o = nmeVar.o(obj, bArr, i, i2, i3, fq6Var);
            fq6Var.c--;
            fq6Var.d = obj;
            return o;
        }
        i8d.m("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        return 0;
    }

    public static int k(Object obj, doe doeVar, byte[] bArr, int i, int i2, fq6 fq6Var) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = g(i4, bArr, i3, fq6Var);
            i4 = fq6Var.b;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            int i6 = fq6Var.c + 1;
            fq6Var.c = i6;
            if (i6 < 100) {
                int i7 = i5 + i4;
                doeVar.a(obj, bArr, i5, i7, fq6Var);
                fq6Var.c--;
                fq6Var.d = obj;
                return i7;
            }
            i8d.m("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        i8d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static long l(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }
}
