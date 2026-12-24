package defpackage;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.util.ArrayDeque;
public final class jze implements Closeable {
    public final ByteArrayInputStream a;
    public mrc b;
    public final byte[] c = new byte[8];
    public final yfe d;

    public jze(ByteArrayInputStream byteArrayInputStream) {
        ?? obj = new Object();
        obj.a = new ArrayDeque(16);
        this.d = obj;
        this.a = byteArrayInputStream;
    }

    public final long a() {
        i(Byte.MIN_VALUE);
        h();
        long g = g();
        int i = (g > 0L ? 1 : (g == 0L ? 0 : -1));
        if (i >= 0) {
            if (i > 0) {
                ((ArrayDeque) this.d.a).push(Long.valueOf(g));
            }
            return g;
        }
        xhc.g("the maximum supported array length is 9223372036854775807");
        return 0L;
    }

    public final long b() {
        boolean z;
        e();
        byte b = this.b.a;
        if (b == 0) {
            z = true;
        } else if (b == 32) {
            z = false;
        } else {
            cub.b(nu9.k((b >> 5) & 7, "expected major type 0 or 1 but found "));
            return 0L;
        }
        long g = g();
        if (g >= 0) {
            if (z) {
                return g;
            }
            return ~g;
        }
        xhc.g("the maximum supported unsigned/negative integer is 9223372036854775807");
        return 0L;
    }

    @Override
    public final void close() {
        this.a.close();
        this.d.a();
    }

    public final long d() {
        i((byte) -96);
        h();
        long g = g();
        int i = (g > 0L ? 1 : (g == 0L ? 0 : -1));
        if (i >= 0 && g <= 4611686018427387903L) {
            if (i > 0) {
                ((ArrayDeque) this.d.a).push(Long.valueOf(g << 1));
            }
            return g;
        }
        xhc.g("the maximum supported map length is 4611686018427387903L");
        return 0L;
    }

    public final defpackage.mrc e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jze.e():mrc");
    }

    public final boolean f() {
        i((byte) -32);
        if (this.b.b <= 24) {
            int g = (int) g();
            if (g != 20) {
                if (g == 21) {
                    return true;
                }
                cub.b("expected FALSE or TRUE");
                return false;
            }
            return false;
        }
        cub.b("expected simple value");
        return false;
    }

    public final long g() {
        mrc mrcVar = this.b;
        byte b = mrcVar.b;
        if (b < 24) {
            long j = b;
            this.b = null;
            return j;
        } else if (b == 24) {
            int read = this.a.read();
            if (read != -1) {
                this.b = null;
                return read & 255;
            }
            throw new EOFException();
        } else {
            byte[] bArr = this.c;
            if (b == 25) {
                j(2, bArr);
                return ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            } else if (b == 26) {
                j(4, bArr);
                return ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
            } else if (b == 27) {
                j(8, bArr);
                return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8) | (bArr[7] & 255);
            } else {
                vi6.l(o40.i(b, (mrcVar.a >> 5) & 7, "invalid additional information ", " for major type "));
                return 0L;
            }
        }
    }

    public final void h() {
        e();
        byte b = this.b.b;
        if (b != 31) {
            return;
        }
        cub.b(nu9.k(b, "expected definite length but found "));
    }

    public final void i(byte b) {
        e();
        byte b2 = this.b.a;
        if (b2 == b) {
            return;
        }
        cub.b(o40.i((b >> 5) & 7, (b2 >> 5) & 7, "expected major type ", " but found "));
    }

    public final void j(int i, byte[] bArr) {
        int i2 = 0;
        while (i2 != i) {
            int read = this.a.read(bArr, i2, i - i2);
            if (read != -1) {
                i2 += read;
            } else {
                throw new EOFException();
            }
        }
        this.b = null;
    }

    public final byte[] k() {
        h();
        long g = g();
        if (g >= 0 && g <= 2147483647L) {
            if (this.a.available() >= g) {
                int i = (int) g;
                byte[] bArr = new byte[i];
                j(i, bArr);
                return bArr;
            }
            throw new EOFException();
        }
        xhc.g("the maximum supported byte/text string length is 2147483647 bytes");
        return null;
    }
}
