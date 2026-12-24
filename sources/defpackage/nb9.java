package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class nb9 extends InputStream {
    public int a;
    public int b;
    public final pb9 c;

    public nb9(pb9 pb9Var, mb9 mb9Var) {
        this.c = pb9Var;
        this.a = pb9Var.e(mb9Var.b + 4);
        this.b = mb9Var.c;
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
                    pb9 pb9Var = this.c;
                    int e = pb9Var.e(i4);
                    int i5 = e + i2;
                    int i6 = pb9Var.b;
                    RandomAccessFile randomAccessFile = pb9Var.a;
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
                    this.a = pb9Var.e(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        hed.f("buffer");
        return 0;
    }

    @Override
    public final int read() {
        pb9 pb9Var = this.c;
        RandomAccessFile randomAccessFile = pb9Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = pb9Var.e(this.a + 1);
        this.b--;
        return read;
    }
}
