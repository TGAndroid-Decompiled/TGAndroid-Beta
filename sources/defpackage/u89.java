package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class u89 extends InputStream {
    public int a;
    public int b;
    public final w89 c;

    public u89(w89 w89Var, t89 t89Var) {
        this.c = w89Var;
        this.a = w89Var.d(t89Var.b + 4);
        this.b = t89Var.c;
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
                    w89 w89Var = this.c;
                    int d = w89Var.d(i4);
                    int i5 = d + i2;
                    int i6 = w89Var.b;
                    RandomAccessFile randomAccessFile = w89Var.a;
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
                    this.a = w89Var.d(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        c9d.i("buffer");
        return 0;
    }

    @Override
    public final int read() {
        w89 w89Var = this.c;
        RandomAccessFile randomAccessFile = w89Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = w89Var.d(this.a + 1);
        this.b--;
        return read;
    }
}
