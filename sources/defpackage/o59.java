package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class o59 extends InputStream {
    public int a;
    public int b;
    public final q59 c;

    public o59(q59 q59Var, n59 n59Var) {
        this.c = q59Var;
        this.a = q59Var.e(n59Var.b + 4);
        this.b = n59Var.c;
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
                    q59 q59Var = this.c;
                    int e = q59Var.e(i4);
                    int i5 = e + i2;
                    int i6 = q59Var.b;
                    RandomAccessFile randomAccessFile = q59Var.a;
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
                    this.a = q59Var.e(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        scg.i("buffer");
        return 0;
    }

    @Override
    public final int read() {
        q59 q59Var = this.c;
        RandomAccessFile randomAccessFile = q59Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = q59Var.e(this.a + 1);
        this.b--;
        return read;
    }
}
