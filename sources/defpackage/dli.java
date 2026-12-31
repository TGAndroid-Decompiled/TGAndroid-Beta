package defpackage;

import java.io.IOException;
public abstract class dli {
    public static int a(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static int b(int i, byte[] bArr, int i2, int i3, u2i u2iVar, kog kogVar) {
        f1i f1iVar = (f1i) u2iVar;
        int h = h(bArr, i2, kogVar);
        f1iVar.g(kogVar.a);
        while (h < i3) {
            int h2 = h(bArr, h, kogVar);
            if (i != kogVar.a) {
                break;
            }
            h = h(bArr, h2, kogVar);
            f1iVar.g(kogVar.a);
        }
        return h;
    }

    public static int c(int i, byte[] bArr, int i2, int i3, yci yciVar, kog kogVar) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 5) {
                                yciVar.a(i, Integer.valueOf(a(i2, bArr)));
                                return i2 + 4;
                            }
                            throw new IOException("Protocol message contained an invalid tag (zero).");
                        }
                        yci b = yci.b();
                        int i5 = (i & (-8)) | 4;
                        int i6 = 0;
                        while (true) {
                            if (i2 >= i3) {
                                break;
                            }
                            int h = h(bArr, i2, kogVar);
                            int i7 = kogVar.a;
                            if (i7 != i5) {
                                i2 = c(i7, bArr, h, i3, b, kogVar);
                                i6 = i7;
                            } else {
                                i6 = i7;
                                i2 = h;
                                break;
                            }
                        }
                        if (i2 <= i3 && i6 == i5) {
                            yciVar.a(i, b);
                            return i2;
                        }
                        throw new IOException("Failed to parse the message.");
                    }
                    int h2 = h(bArr, i2, kogVar);
                    int i8 = kogVar.a;
                    if (i8 >= 0) {
                        if (i8 <= bArr.length - h2) {
                            if (i8 == 0) {
                                yciVar.a(i, bwh.c);
                            } else {
                                yciVar.a(i, bwh.h(h2, i8, bArr));
                            }
                            return h2 + i8;
                        }
                        throw p2i.a();
                    }
                    throw p2i.b();
                }
                yciVar.a(i, Long.valueOf(j(i2, bArr)));
                return i2 + 8;
            }
            int i9 = i(bArr, i2, kogVar);
            yciVar.a(i, Long.valueOf(kogVar.b));
            return i9;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public static int d(int i, byte[] bArr, int i2, kog kogVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            kogVar.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            kogVar.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            kogVar.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            kogVar.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                kogVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int e(gai gaiVar, int i, byte[] bArr, int i2, int i3, u2i u2iVar, kog kogVar) {
        int g = g(gaiVar, bArr, i2, i3, kogVar);
        u2iVar.add(kogVar.c);
        while (g < i3) {
            int h = h(bArr, g, kogVar);
            if (i != kogVar.a) {
                break;
            }
            g = g(gaiVar, bArr, h, i3, kogVar);
            u2iVar.add(kogVar.c);
        }
        return g;
    }

    public static int f(gai gaiVar, byte[] bArr, int i, int i2, int i3, kog kogVar) {
        z7i z7iVar = (z7i) gaiVar;
        Object zza = z7iVar.zza();
        int j = z7iVar.j(zza, bArr, i, i2, i3, kogVar);
        z7iVar.b(zza);
        kogVar.c = zza;
        return j;
    }

    public static int g(gai gaiVar, byte[] bArr, int i, int i2, kog kogVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = d(i4, bArr, i3, kogVar);
            i4 = kogVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object zza = gaiVar.zza();
            int i6 = i5 + i4;
            gaiVar.c(zza, bArr, i5, i6, kogVar);
            gaiVar.b(zza);
            kogVar.c = zza;
            return i6;
        }
        throw p2i.a();
    }

    public static int h(byte[] bArr, int i, kog kogVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            kogVar.a = b;
            return i2;
        }
        return d(b, bArr, i2, kogVar);
    }

    public static int i(byte[] bArr, int i, kog kogVar) {
        byte b;
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            kogVar.b = j;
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
        kogVar.b = j2;
        return i3;
    }

    public static long j(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static int k(byte[] bArr, int i, kog kogVar) {
        int h = h(bArr, i, kogVar);
        int i2 = kogVar.a;
        if (i2 >= 0) {
            if (i2 == 0) {
                kogVar.c = "";
                return h;
            }
            kogVar.c = new String(bArr, h, i2, p1i.a);
            return h + i2;
        }
        throw p2i.b();
    }

    public static int l(byte[] r17, int r18, defpackage.kog r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dli.l(byte[], int, kog):int");
    }

    public static int m(byte[] bArr, int i, kog kogVar) {
        int h = h(bArr, i, kogVar);
        int i2 = kogVar.a;
        if (i2 >= 0) {
            if (i2 <= bArr.length - h) {
                if (i2 == 0) {
                    kogVar.c = bwh.c;
                    return h;
                }
                kogVar.c = bwh.h(h, i2, bArr);
                return h + i2;
            }
            throw p2i.a();
        }
        throw p2i.b();
    }
}
