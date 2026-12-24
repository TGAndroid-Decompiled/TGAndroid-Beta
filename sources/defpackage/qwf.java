package defpackage;

import java.io.IOException;
public abstract class qwf {
    public static int a(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static int b(int i, byte[] bArr, int i2, int i3, yhf yhfVar, m3e m3eVar) {
        kgf kgfVar = (kgf) yhfVar;
        int h = h(bArr, i2, m3eVar);
        kgfVar.g(m3eVar.a);
        while (h < i3) {
            int h2 = h(bArr, h, m3eVar);
            if (i != m3eVar.a) {
                break;
            }
            h = h(bArr, h2, m3eVar);
            kgfVar.g(m3eVar.a);
        }
        return h;
    }

    public static int c(int i, byte[] bArr, int i2, int i3, dsf dsfVar, m3e m3eVar) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 5) {
                                dsfVar.a(i, Integer.valueOf(a(i2, bArr)));
                                return i2 + 4;
                            }
                            throw new IOException("Protocol message contained an invalid tag (zero).");
                        }
                        dsf b = dsf.b();
                        int i5 = (i & (-8)) | 4;
                        int i6 = 0;
                        while (true) {
                            if (i2 >= i3) {
                                break;
                            }
                            int h = h(bArr, i2, m3eVar);
                            int i7 = m3eVar.a;
                            if (i7 != i5) {
                                i2 = c(i7, bArr, h, i3, b, m3eVar);
                                i6 = i7;
                            } else {
                                i6 = i7;
                                i2 = h;
                                break;
                            }
                        }
                        if (i2 <= i3 && i6 == i5) {
                            dsfVar.a(i, b);
                            return i2;
                        }
                        throw new IOException("Failed to parse the message.");
                    }
                    int h2 = h(bArr, i2, m3eVar);
                    int i8 = m3eVar.a;
                    if (i8 >= 0) {
                        if (i8 <= bArr.length - h2) {
                            if (i8 == 0) {
                                dsfVar.a(i, gbf.c);
                            } else {
                                dsfVar.a(i, gbf.h(h2, i8, bArr));
                            }
                            return h2 + i8;
                        }
                        throw thf.a();
                    }
                    throw thf.b();
                }
                dsfVar.a(i, Long.valueOf(j(i2, bArr)));
                return i2 + 8;
            }
            int i9 = i(bArr, i2, m3eVar);
            dsfVar.a(i, Long.valueOf(m3eVar.b));
            return i9;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public static int d(int i, byte[] bArr, int i2, m3e m3eVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            m3eVar.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            m3eVar.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            m3eVar.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            m3eVar.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                m3eVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int e(kpf kpfVar, int i, byte[] bArr, int i2, int i3, yhf yhfVar, m3e m3eVar) {
        int g = g(kpfVar, bArr, i2, i3, m3eVar);
        yhfVar.add(m3eVar.c);
        while (g < i3) {
            int h = h(bArr, g, m3eVar);
            if (i != m3eVar.a) {
                break;
            }
            g = g(kpfVar, bArr, h, i3, m3eVar);
            yhfVar.add(m3eVar.c);
        }
        return g;
    }

    public static int f(kpf kpfVar, byte[] bArr, int i, int i2, int i3, m3e m3eVar) {
        enf enfVar = (enf) kpfVar;
        Object zza = enfVar.zza();
        int j = enfVar.j(zza, bArr, i, i2, i3, m3eVar);
        enfVar.b(zza);
        m3eVar.c = zza;
        return j;
    }

    public static int g(kpf kpfVar, byte[] bArr, int i, int i2, m3e m3eVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = d(i4, bArr, i3, m3eVar);
            i4 = m3eVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object zza = kpfVar.zza();
            int i6 = i5 + i4;
            kpfVar.c(zza, bArr, i5, i6, m3eVar);
            kpfVar.b(zza);
            m3eVar.c = zza;
            return i6;
        }
        throw thf.a();
    }

    public static int h(byte[] bArr, int i, m3e m3eVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            m3eVar.a = b;
            return i2;
        }
        return d(b, bArr, i2, m3eVar);
    }

    public static int i(byte[] bArr, int i, m3e m3eVar) {
        byte b;
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            m3eVar.b = j;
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
        m3eVar.b = j2;
        return i3;
    }

    public static long j(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static int k(byte[] bArr, int i, m3e m3eVar) {
        int h = h(bArr, i, m3eVar);
        int i2 = m3eVar.a;
        if (i2 >= 0) {
            if (i2 == 0) {
                m3eVar.c = "";
                return h;
            }
            m3eVar.c = new String(bArr, h, i2, ugf.a);
            return h + i2;
        }
        throw thf.b();
    }

    public static int l(byte[] r17, int r18, defpackage.m3e r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qwf.l(byte[], int, m3e):int");
    }

    public static int m(byte[] bArr, int i, m3e m3eVar) {
        int h = h(bArr, i, m3eVar);
        int i2 = m3eVar.a;
        if (i2 >= 0) {
            if (i2 <= bArr.length - h) {
                if (i2 == 0) {
                    m3eVar.c = gbf.c;
                    return h;
                }
                m3eVar.c = gbf.h(h, i2, bArr);
                return h + i2;
            }
            throw thf.a();
        }
        throw thf.b();
    }
}
