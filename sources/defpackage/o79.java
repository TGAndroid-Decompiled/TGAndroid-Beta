package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class o79 extends InputStream {
    public int a;
    public int b;
    public final q79 c;

    public o79(q79 q79Var, n79 n79Var) {
        this.c = q79Var;
        this.a = q79Var.d(n79Var.b + 4);
        this.b = n79Var.c;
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
                    q79 q79Var = this.c;
                    int d = q79Var.d(i4);
                    int i5 = d + i2;
                    int i6 = q79Var.b;
                    RandomAccessFile randomAccessFile = q79Var.a;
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
                    this.a = q79Var.d(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        i8d.i("buffer");
        return 0;
    }

    @Override
    public final int read() {
        q79 q79Var = this.c;
        RandomAccessFile randomAccessFile = q79Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = q79Var.d(this.a + 1);
        this.b--;
        return read;
    }
}
