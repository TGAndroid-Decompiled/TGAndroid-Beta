package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class f79 extends InputStream {
    public int a;
    public int b;
    public final h79 c;

    public f79(h79 h79Var, e79 e79Var) {
        this.c = h79Var;
        this.a = h79Var.d(e79Var.b + 4);
        this.b = e79Var.c;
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
                    h79 h79Var = this.c;
                    int d = h79Var.d(i4);
                    int i5 = d + i2;
                    int i6 = h79Var.b;
                    RandomAccessFile randomAccessFile = h79Var.a;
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
                    this.a = h79Var.d(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        b8d.i("buffer");
        return 0;
    }

    @Override
    public final int read() {
        h79 h79Var = this.c;
        RandomAccessFile randomAccessFile = h79Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = h79Var.d(this.a + 1);
        this.b--;
        return read;
    }
}
