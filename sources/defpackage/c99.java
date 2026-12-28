package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class c99 extends InputStream {
    public int a;
    public int b;
    public final e99 c;

    public c99(e99 e99Var, b99 b99Var) {
        this.c = e99Var;
        this.a = e99Var.e(b99Var.b + 4);
        this.b = b99Var.c;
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
                    e99 e99Var = this.c;
                    int e = e99Var.e(i4);
                    int i5 = e + i2;
                    int i6 = e99Var.b;
                    RandomAccessFile randomAccessFile = e99Var.a;
                    if (i5 <= i6) {
                        randomAccessFile.seek(e);
                        randomAccessFile.readFully(bArr, i, i2);
                    } else {
                        int i7 = i6 - e;
                        randomAccessFile.seek(e);
                        randomAccessFile.readFully(bArr, i, i7);
                        randomAccessFile.seek(16L);
                        randomAccessFile.readFully(bArr, i + i7, i2 - i7);
                    }
                    this.a = e99Var.e(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        i1g.h("buffer");
        return 0;
    }

    @Override
    public final int read() {
        e99 e99Var = this.c;
        RandomAccessFile randomAccessFile = e99Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = e99Var.e(this.a + 1);
        this.b--;
        return read;
    }
}
