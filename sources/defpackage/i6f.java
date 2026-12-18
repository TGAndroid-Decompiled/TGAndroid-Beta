package defpackage;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.util.ArrayDeque;
public final class i6f implements Closeable {
    public final ByteArrayInputStream a;
    public ixc b;
    public final byte[] c = new byte[8];
    public final grd d = new grd((byte) 10);

    public i6f(ByteArrayInputStream byteArrayInputStream) {
        this.a = byteArrayInputStream;
    }

    public final long a() {
        k(Byte.MIN_VALUE);
        i();
        long h = h();
        int i = (h > 0L ? 1 : (h == 0L ? 0 : -1));
        if (i >= 0) {
            if (i > 0) {
                ((ArrayDeque) this.d.b).push(Long.valueOf(h));
            }
            return h;
        }
        nhc.i("the maximum supported array length is 9223372036854775807");
        return 0L;
    }

    public final long b() {
        boolean z;
        d();
        byte b = this.b.a;
        if (b == 0) {
            z = true;
        } else if (b == 32) {
            z = false;
        } else {
            wzb.b(le9.l((b >> 5) & 7, "expected major type 0 or 1 but found "));
            return 0L;
        }
        long h = h();
        if (h >= 0) {
            if (z) {
                return h;
            }
            return ~h;
        }
        nhc.i("the maximum supported unsigned/negative integer is 9223372036854775807");
        return 0L;
    }

    public final long c() {
        k((byte) -96);
        i();
        long h = h();
        int i = (h > 0L ? 1 : (h == 0L ? 0 : -1));
        if (i >= 0 && h <= 4611686018427387903L) {
            if (i > 0) {
                ((ArrayDeque) this.d.b).push(Long.valueOf(h << 1));
            }
            return h;
        }
        nhc.i("the maximum supported map length is 4611686018427387903L");
        return 0L;
    }

    @Override
    public final void close() {
        this.a.close();
        this.d.b();
    }

    public final defpackage.ixc d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6f.d():ixc");
    }

    public final boolean e() {
        k((byte) -32);
        if (this.b.b <= 24) {
            int h = (int) h();
            if (h != 20) {
                if (h == 21) {
                    return true;
                }
                wzb.b("expected FALSE or TRUE");
                return false;
            }
            return false;
        }
        wzb.b("expected simple value");
        return false;
    }

    public final long h() {
        ixc ixcVar = this.b;
        byte b = ixcVar.b;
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
                l(2, bArr);
                return ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            } else if (b == 26) {
                l(4, bArr);
                return ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
            } else if (b == 27) {
                l(8, bArr);
                return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8) | (bArr[7] & 255);
            } else {
                nn6.o(y40.h(b, (ixcVar.a >> 5) & 7, "invalid additional information ", " for major type "));
                return 0L;
            }
        }
    }

    public final void i() {
        d();
        byte b = this.b.b;
        if (b != 31) {
            return;
        }
        wzb.b(le9.l(b, "expected definite length but found "));
    }

    public final void k(byte b) {
        d();
        byte b2 = this.b.a;
        if (b2 == b) {
            return;
        }
        wzb.b(y40.h((b >> 5) & 7, (b2 >> 5) & 7, "expected major type ", " but found "));
    }

    public final void l(int i, byte[] bArr) {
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

    public final byte[] m() {
        i();
        long h = h();
        if (h >= 0 && h <= 2147483647L) {
            if (this.a.available() >= h) {
                int i = (int) h;
                byte[] bArr = new byte[i];
                l(i, bArr);
                return bArr;
            }
            throw new EOFException();
        }
        nhc.i("the maximum supported byte/text string length is 2147483647 bytes");
        return null;
    }
}
