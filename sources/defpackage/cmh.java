package defpackage;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.util.ArrayDeque;
public final class cmh implements Closeable {
    public final ByteArrayInputStream a;
    public edf b;
    public final byte[] c = new byte[8];
    public final ovf d = new ovf((byte) 12);

    public cmh(ByteArrayInputStream byteArrayInputStream) {
        this.a = byteArrayInputStream;
    }

    public final long a() {
        l(Byte.MIN_VALUE);
        j();
        long i = i();
        int i2 = (i > 0L ? 1 : (i == 0L ? 0 : -1));
        if (i2 >= 0) {
            if (i2 > 0) {
                ((ArrayDeque) this.d.b).push(Long.valueOf(i));
            }
            return i;
        }
        xwf.c("the maximum supported array length is 9223372036854775807");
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
            rfe.b(mob.j((b >> 5) & 7, "expected major type 0 or 1 but found "));
            return 0L;
        }
        long i = i();
        if (i >= 0) {
            if (z) {
                return i;
            }
            return ~i;
        }
        xwf.c("the maximum supported unsigned/negative integer is 9223372036854775807");
        return 0L;
    }

    @Override
    public final void close() {
        this.a.close();
        this.d.c();
    }

    public final long d() {
        l((byte) -96);
        j();
        long i = i();
        int i2 = (i > 0L ? 1 : (i == 0L ? 0 : -1));
        if (i2 >= 0 && i <= 4611686018427387903L) {
            if (i2 > 0) {
                ((ArrayDeque) this.d.b).push(Long.valueOf(i << 1));
            }
            return i;
        }
        xwf.c("the maximum supported map length is 4611686018427387903L");
        return 0L;
    }

    public final defpackage.edf e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cmh.e():edf");
    }

    public final boolean f() {
        l((byte) -32);
        if (this.b.b <= 24) {
            int i = (int) i();
            if (i != 20) {
                if (i == 21) {
                    return true;
                }
                rfe.b("expected FALSE or TRUE");
                return false;
            }
            return false;
        }
        rfe.b("expected simple value");
        return false;
    }

    public final long i() {
        edf edfVar = this.b;
        byte b = edfVar.b;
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
                m(2, bArr);
                return ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            } else if (b == 26) {
                m(4, bArr);
                return ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
            } else if (b == 27) {
                m(8, bArr);
                return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8) | (bArr[7] & 255);
            } else {
                ej6.n(h50.h(b, (edfVar.a >> 5) & 7, "invalid additional information ", " for major type "));
                return 0L;
            }
        }
    }

    public final void j() {
        e();
        byte b = this.b.b;
        if (b != 31) {
            return;
        }
        rfe.b(mob.j(b, "expected definite length but found "));
    }

    public final void l(byte b) {
        e();
        byte b2 = this.b.a;
        if (b2 == b) {
            return;
        }
        rfe.b(h50.h((b >> 5) & 7, (b2 >> 5) & 7, "expected major type ", " but found "));
    }

    public final void m(int i, byte[] bArr) {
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

    public final byte[] n() {
        j();
        long i = i();
        if (i >= 0 && i <= 2147483647L) {
            if (this.a.available() >= i) {
                int i2 = (int) i;
                byte[] bArr = new byte[i2];
                m(i2, bArr);
                return bArr;
            }
            throw new EOFException();
        }
        xwf.c("the maximum supported byte/text string length is 2147483647 bytes");
        return null;
    }
}
