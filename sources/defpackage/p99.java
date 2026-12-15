package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class p99 extends InputStream {
    public int a;
    public int b;
    public final r99 c;

    public p99(r99 r99Var, o99 o99Var) {
        this.c = r99Var;
        this.a = r99Var.d(o99Var.b + 4);
        this.b = o99Var.c;
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            if ((i | i2) >= 0 && i2 <= bArr.length - i) {
                int i3 = this.b;
                if (i3 > 0) {
                    if (i2 > i3) {
                        i2 = i3;
                    }
                    int i4 = this.a;
                    r99 r99Var = this.c;
                    int d = r99Var.d(i4);
                    int i5 = d + i2;
                    int i6 = r99Var.b;
                    RandomAccessFile randomAccessFile = r99Var.a;
                    if (i5 <= i6) {
                        randomAccessFile.seek(d);
                        randomAccessFile.readFully(bArr, i, i2);
                    } else {
                        int i7 = i6 - d;
                        randomAccessFile.seek(d);
                        randomAccessFile.readFully(bArr, i, i7);
                        randomAccessFile.seek(16L);
                        randomAccessFile.readFully(bArr, i + i7, i2 - i7);
                    }
                    this.a = r99Var.d(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        xad.f("buffer");
        return 0;
    }

    @Override
    public final int read() {
        r99 r99Var = this.c;
        RandomAccessFile randomAccessFile = r99Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = r99Var.d(this.a + 1);
        this.b--;
        return read;
    }
}
