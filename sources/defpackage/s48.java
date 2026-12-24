package defpackage;

import android.util.LruCache;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
public final class s48 {
    public final zr6 a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final r48 f;
    public final LruCache g = new LruCache(16);

    public s48(zr6 zr6Var) {
        this.a = zr6Var;
        byte[] g = zr6Var.g((int) Math.min(127L, zr6Var.c), 0L);
        if (g.length >= 127 && g[0] == 80 && g[1] == 77 && g[2] == 84 && g[7] == 3) {
            long f = f(8, g);
            long f2 = f(16, g);
            this.b = f(40, g);
            this.c = f(56, g);
            this.d = g[97] & 255;
            this.e = g[98] & 255;
            byte b = g[99];
            byte b2 = g[100];
            byte b3 = g[101];
            c(102, g);
            c(106, g);
            c(110, g);
            c(114, g);
            this.f = d((int) f2, f);
            return;
        }
        vi6.l("not a PMTiles v3 archive");
        throw null;
    }

    public static byte[] b(byte[] bArr) {
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr), 8192);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length << 2);
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = gZIPInputStream.read(bArr2);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPInputStream.close();
                    return byteArray;
                }
            }
        } catch (Throwable th) {
            try {
                gZIPInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void c(int i, byte[] bArr) {
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        byte b4 = bArr[i + 3];
    }

    public static long e(int i, int i2, int i3) {
        long j;
        long j2;
        long j3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            j3 += 1 << (i4 << 1);
        }
        long j4 = i2;
        long j5 = i3;
        long j6 = 0;
        for (long j7 = (1 << i) / 2; j7 > 0; j7 /= 2) {
            if ((j4 & j7) > 0) {
                j = 1;
            } else {
                j = 0;
            }
            if ((j5 & j7) > 0) {
                j2 = 1;
            } else {
                j2 = 0;
            }
            j6 = (j7 * j7 * ((3 * j) ^ j2)) + j6;
            if (j2 == 0) {
                if (j == 1) {
                    long j8 = j7 - 1;
                    j4 = j8 - j4;
                    j5 = j8 - j5;
                }
                long j9 = j5;
                j5 = j4;
                j4 = j9;
            }
        }
        return j3 + j6;
    }

    public static long f(int i, byte[] bArr) {
        long j = 0;
        for (int i2 = 7; i2 >= 0; i2--) {
            j = (j << 8) | (bArr[i + i2] & 255);
        }
        return j;
    }

    public static long g(byte[] bArr, int[] iArr) {
        byte b;
        long j = 0;
        int i = 0;
        do {
            int i2 = iArr[0];
            if (i2 < bArr.length) {
                iArr[0] = i2 + 1;
                j |= (b & Byte.MAX_VALUE) << i;
                if ((bArr[i2] & 128) == 0) {
                    return j;
                }
                i += 7;
            } else {
                vi6.l("truncated varint");
                return 0L;
            }
        } while (i <= 63);
        vi6.l("bad varint");
        return 0L;
    }

    public final byte[] a(int i, int i2, int i3) {
        r48 r48Var;
        long e = e(i, i2, i3);
        r48 r48Var2 = this.f;
        for (int i4 = 0; i4 < 4; i4++) {
            int length = r48Var2.a.length - 1;
            int i5 = -1;
            int i6 = 0;
            while (i6 <= length) {
                int i7 = (i6 + length) >>> 1;
                if (r48Var2.a[i7] <= e) {
                    i6 = i7 + 1;
                    i5 = i7;
                } else {
                    length = i7 - 1;
                }
            }
            if (i5 >= 0) {
                int i8 = r48Var2.b[i5];
                if (i8 == 0) {
                    long j = this.b + r48Var2.d[i5];
                    synchronized (this.g) {
                        r48Var = (r48) this.g.get(Long.valueOf(j));
                    }
                    if (r48Var == null) {
                        r48Var2 = d(r48Var2.c[i5], j);
                        synchronized (this.g) {
                            this.g.put(Long.valueOf(j), r48Var2);
                        }
                    } else {
                        r48Var2 = r48Var;
                    }
                } else if (e < r48Var2.a[i5] + i8) {
                    byte[] g = this.a.g(r48Var2.c[i5], this.c + r48Var2.d[i5]);
                    if (this.e == 2) {
                        return b(g);
                    }
                    return g;
                } else {
                    return null;
                }
            } else {
                return null;
            }
        }
        return null;
    }

    public final r48 d(int i, long j) {
        int[] iArr;
        long j2;
        int i2;
        byte[] g = this.a.g(i, j);
        if (this.d == 2) {
            g = b(g);
        }
        int[] iArr2 = {0};
        int g2 = (int) g(g, iArr2);
        r48 r48Var = new r48(g2);
        long j3 = 0;
        for (int i3 = 0; i3 < g2; i3++) {
            j3 += g(g, iArr2);
            r48Var.a[i3] = j3;
        }
        for (int i4 = 0; i4 < g2; i4++) {
            r48Var.b[i4] = (int) g(g, iArr2);
        }
        int i5 = 0;
        while (true) {
            iArr = r48Var.c;
            if (i5 >= g2) {
                break;
            }
            iArr[i5] = (int) g(g, iArr2);
            i5++;
        }
        for (int i6 = 0; i6 < g2; i6++) {
            long g3 = g(g, iArr2);
            int i7 = (g3 > 0L ? 1 : (g3 == 0L ? 0 : -1));
            long[] jArr = r48Var.d;
            if (i7 == 0 && i6 > 0) {
                j2 = jArr[i6 - 1] + iArr[i2];
            } else {
                j2 = g3 - 1;
            }
            jArr[i6] = j2;
        }
        return r48Var;
    }
}
