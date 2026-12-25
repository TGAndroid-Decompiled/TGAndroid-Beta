package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class hh9 extends InputStream {
    public int a;
    public int b;
    public final jh9 c;

    public hh9(jh9 jh9Var, gh9 gh9Var) {
        this.c = jh9Var;
        this.a = jh9Var.e(gh9Var.b + 4);
        this.b = gh9Var.c;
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
                    jh9 jh9Var = this.c;
                    int e = jh9Var.e(i4);
                    int i5 = e + i2;
                    int i6 = jh9Var.b;
                    RandomAccessFile randomAccessFile = jh9Var.a;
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
                    this.a = jh9Var.e(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        pod.j("buffer");
        return 0;
    }

    @Override
    public final int read() {
        jh9 jh9Var = this.c;
        RandomAccessFile randomAccessFile = jh9Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = jh9Var.e(this.a + 1);
        this.b--;
        return read;
    }
}
