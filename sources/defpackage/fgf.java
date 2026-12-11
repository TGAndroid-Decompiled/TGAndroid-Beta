package defpackage;

import java.io.IOException;
public abstract class fgf {
    public static int a(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static int b(int i, byte[] bArr, int i2, int i3, x2f x2fVar, kod kodVar) {
        j1f j1fVar = (j1f) x2fVar;
        int h = h(bArr, i2, kodVar);
        j1fVar.i(kodVar.a);
        while (h < i3) {
            int h2 = h(bArr, h, kodVar);
            if (i != kodVar.a) {
                break;
            }
            h = h(bArr, h2, kodVar);
            j1fVar.i(kodVar.a);
        }
        return h;
    }

    public static int c(int i, byte[] bArr, int i2, int i3, edf edfVar, kod kodVar) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 5) {
                                edfVar.a(i, Integer.valueOf(a(i2, bArr)));
                                return i2 + 4;
                            }
                            throw new IOException("Protocol message contained an invalid tag (zero).");
                        }
                        edf b = edf.b();
                        int i5 = (i & (-8)) | 4;
                        int i6 = 0;
                        while (true) {
                            if (i2 >= i3) {
                                break;
                            }
                            int h = h(bArr, i2, kodVar);
                            int i7 = kodVar.a;
                            if (i7 != i5) {
                                i2 = c(i7, bArr, h, i3, b, kodVar);
                                i6 = i7;
                            } else {
                                i6 = i7;
                                i2 = h;
                                break;
                            }
                        }
                        if (i2 <= i3 && i6 == i5) {
                            edfVar.a(i, b);
                            return i2;
                        }
                        throw new IOException("Failed to parse the message.");
                    }
                    int h2 = h(bArr, i2, kodVar);
                    int i8 = kodVar.a;
                    if (i8 >= 0) {
                        if (i8 <= bArr.length - h2) {
                            if (i8 == 0) {
                                edfVar.a(i, fwe.c);
                            } else {
                                edfVar.a(i, fwe.j(h2, i8, bArr));
                            }
                            return h2 + i8;
                        }
                        throw s2f.a();
                    }
                    throw s2f.b();
                }
                edfVar.a(i, Long.valueOf(j(i2, bArr)));
                return i2 + 8;
            }
            int i9 = i(bArr, i2, kodVar);
            edfVar.a(i, Long.valueOf(kodVar.b));
            return i9;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public static int d(int i, byte[] bArr, int i2, kod kodVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            kodVar.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            kodVar.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            kodVar.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            kodVar.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                kodVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int e(kaf kafVar, int i, byte[] bArr, int i2, int i3, x2f x2fVar, kod kodVar) {
        int g = g(kafVar, bArr, i2, i3, kodVar);
        x2fVar.add(kodVar.c);
        while (g < i3) {
            int h = h(bArr, g, kodVar);
            if (i != kodVar.a) {
                break;
            }
            g = g(kafVar, bArr, h, i3, kodVar);
            x2fVar.add(kodVar.c);
        }
        return g;
    }

    public static int f(kaf kafVar, byte[] bArr, int i, int i2, int i3, kod kodVar) {
        e8f e8fVar = (e8f) kafVar;
        Object zza = e8fVar.zza();
        int j = e8fVar.j(zza, bArr, i, i2, i3, kodVar);
        e8fVar.b(zza);
        kodVar.c = zza;
        return j;
    }

    public static int g(kaf kafVar, byte[] bArr, int i, int i2, kod kodVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = d(i4, bArr, i3, kodVar);
            i4 = kodVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object zza = kafVar.zza();
            int i6 = i5 + i4;
            kafVar.c(zza, bArr, i5, i6, kodVar);
            kafVar.b(zza);
            kodVar.c = zza;
            return i6;
        }
        throw s2f.a();
    }

    public static int h(byte[] bArr, int i, kod kodVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            kodVar.a = b;
            return i2;
        }
        return d(b, bArr, i2, kodVar);
    }

    public static int i(byte[] bArr, int i, kod kodVar) {
        byte b;
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            kodVar.b = j;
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
        kodVar.b = j2;
        return i3;
    }

    public static long j(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static int k(byte[] bArr, int i, kod kodVar) {
        int h = h(bArr, i, kodVar);
        int i2 = kodVar.a;
        if (i2 >= 0) {
            if (i2 == 0) {
                kodVar.c = "";
                return h;
            }
            kodVar.c = new String(bArr, h, i2, t1f.a);
            return h + i2;
        }
        throw s2f.b();
    }

    public static int l(byte[] r17, int r18, defpackage.kod r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fgf.l(byte[], int, kod):int");
    }

    public static int m(byte[] bArr, int i, kod kodVar) {
        int h = h(bArr, i, kodVar);
        int i2 = kodVar.a;
        if (i2 >= 0) {
            if (i2 <= bArr.length - h) {
                if (i2 == 0) {
                    kodVar.c = fwe.c;
                    return h;
                }
                kodVar.c = fwe.j(h, i2, bArr);
                return h + i2;
            }
            throw s2f.a();
        }
        throw s2f.b();
    }
}
