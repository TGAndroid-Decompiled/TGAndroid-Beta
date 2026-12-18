package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class ng9 extends InputStream {
    public int a;
    public int b;
    public final pg9 c;

    public ng9(pg9 pg9Var, mg9 mg9Var) {
        this.c = pg9Var;
        this.a = pg9Var.d(mg9Var.b + 4);
        this.b = mg9Var.c;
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
                    pg9 pg9Var = this.c;
                    int d = pg9Var.d(i4);
                    int i5 = d + i2;
                    int i6 = pg9Var.b;
                    RandomAccessFile randomAccessFile = pg9Var.a;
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
                    this.a = pg9Var.d(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        ild.c("buffer");
        return 0;
    }

    @Override
    public final int read() {
        pg9 pg9Var = this.c;
        RandomAccessFile randomAccessFile = pg9Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = pg9Var.d(this.a + 1);
        this.b--;
        return read;
    }
}
