package defpackage;
public abstract class ohf {
    public static int a(byte[] bArr, int i, ks6 ks6Var) {
        int f = f(bArr, i, ks6Var);
        int i2 = ks6Var.b;
        if (i2 >= 0) {
            if (i2 <= bArr.length - f) {
                if (i2 == 0) {
                    ks6Var.d = uae.c;
                    return f;
                }
                ks6Var.d = uae.l(f, i2, bArr);
                return f + i2;
            }
            bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        bbd.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        return 0;
    }

    public static int b(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static int c(vqe vqeVar, int i, byte[] bArr, int i2, int i3, vie vieVar, ks6 ks6Var) {
        xhe zze = vqeVar.zze();
        vqe vqeVar2 = vqeVar;
        byte[] bArr2 = bArr;
        int i4 = i3;
        ks6 ks6Var2 = ks6Var;
        int k = k(zze, vqeVar2, bArr2, i2, i4, ks6Var2);
        vqeVar2.zzf(zze);
        ks6Var2.d = zze;
        vieVar.add(zze);
        while (k < i4) {
            ks6 ks6Var3 = ks6Var2;
            int i5 = i4;
            int f = f(bArr2, k, ks6Var3);
            if (i != ks6Var3.b) {
                break;
            }
            byte[] bArr3 = bArr2;
            vqe vqeVar3 = vqeVar2;
            xhe zze2 = vqeVar3.zze();
            k = k(zze2, vqeVar3, bArr3, f, i5, ks6Var3);
            vqeVar2 = vqeVar3;
            bArr2 = bArr3;
            i4 = i5;
            ks6Var2 = ks6Var3;
            vqeVar2.zzf(zze2);
            ks6Var2.d = zze2;
            vieVar.add(zze2);
        }
        return k;
    }

    public static int d(byte[] bArr, int i, vie vieVar, ks6 ks6Var) {
        cie cieVar = (cie) vieVar;
        int f = f(bArr, i, ks6Var);
        int i2 = ks6Var.b + f;
        while (f < i2) {
            f = f(bArr, f, ks6Var);
            cieVar.j(ks6Var.b);
        }
        if (f == i2) {
            return f;
        }
        bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int e(int i, byte[] bArr, int i2, int i3, cue cueVar, ks6 ks6Var) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 5) {
                                cueVar.c(i, Integer.valueOf(b(bArr, i2)));
                                return i2 + 4;
                            }
                            bbd.i("Protocol message contained an invalid tag (zero).");
                            return 0;
                        }
                        int i5 = (i & (-8)) | 4;
                        cue b = cue.b();
                        int i6 = ks6Var.c + 1;
                        ks6Var.c = i6;
                        if (i6 < 100) {
                            int i7 = 0;
                            while (true) {
                                if (i2 >= i3) {
                                    break;
                                }
                                int f = f(bArr, i2, ks6Var);
                                int i8 = ks6Var.b;
                                if (i8 == i5) {
                                    i7 = i8;
                                    i2 = f;
                                    break;
                                }
                                i2 = e(i8, bArr, f, i3, b, ks6Var);
                                i7 = i8;
                            }
                            ks6Var.c--;
                            if (i2 <= i3 && i7 == i5) {
                                cueVar.c(i, b);
                                return i2;
                            }
                            bbd.i("Failed to parse the message.");
                            return 0;
                        }
                        bbd.i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                        return 0;
                    }
                    int f2 = f(bArr, i2, ks6Var);
                    int i9 = ks6Var.b;
                    if (i9 >= 0) {
                        if (i9 <= bArr.length - f2) {
                            if (i9 == 0) {
                                cueVar.c(i, uae.c);
                            } else {
                                cueVar.c(i, uae.l(f2, i9, bArr));
                            }
                            return f2 + i9;
                        }
                        bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return 0;
                    }
                    bbd.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                    return 0;
                }
                cueVar.c(i, Long.valueOf(l(i2, bArr)));
                return i2 + 8;
            }
            int i10 = i(bArr, i2, ks6Var);
            cueVar.c(i, Long.valueOf(ks6Var.a));
            return i10;
        }
        bbd.i("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    public static int f(byte[] bArr, int i, ks6 ks6Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            ks6Var.b = b;
            return i2;
        }
        return g(b, bArr, i2, ks6Var);
    }

    public static int g(int i, byte[] bArr, int i2, ks6 ks6Var) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            ks6Var.b = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            ks6Var.b = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            ks6Var.b = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            ks6Var.b = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] < 0) {
                i10 = i12;
            } else {
                ks6Var.b = i11;
                return i12;
            }
        }
    }

    public static int h(int i, byte[] bArr, int i2, int i3, vie vieVar, ks6 ks6Var) {
        cie cieVar = (cie) vieVar;
        int f = f(bArr, i2, ks6Var);
        cieVar.j(ks6Var.b);
        while (f < i3) {
            int f2 = f(bArr, f, ks6Var);
            if (i != ks6Var.b) {
                break;
            }
            f = f(bArr, f2, ks6Var);
            cieVar.j(ks6Var.b);
        }
        return f;
    }

    public static int i(byte[] bArr, int i, ks6 ks6Var) {
        byte b;
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            ks6Var.a = j;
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
        ks6Var.a = j2;
        return i3;
    }

    public static int j(Object obj, vqe vqeVar, byte[] bArr, int i, int i2, int i3, ks6 ks6Var) {
        fpe fpeVar = (fpe) vqeVar;
        int i4 = ks6Var.c + 1;
        ks6Var.c = i4;
        if (i4 < 100) {
            int o = fpeVar.o(obj, bArr, i, i2, i3, ks6Var);
            ks6Var.c--;
            ks6Var.d = obj;
            return o;
        }
        bbd.i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        return 0;
    }

    public static int k(Object obj, vqe vqeVar, byte[] bArr, int i, int i2, ks6 ks6Var) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = g(i4, bArr, i3, ks6Var);
            i4 = ks6Var.b;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            int i6 = ks6Var.c + 1;
            ks6Var.c = i6;
            if (i6 < 100) {
                int i7 = i5 + i4;
                vqeVar.a(obj, bArr, i5, i7, ks6Var);
                ks6Var.c--;
                ks6Var.d = obj;
                return i7;
            }
            bbd.i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static long l(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }
}
