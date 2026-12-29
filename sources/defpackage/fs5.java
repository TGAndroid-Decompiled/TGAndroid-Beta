package defpackage;

import android.net.Uri;
import java.util.Map;
public final class fs5 implements i93 {
    public final i93 a;
    public final int b;
    public final i69 c;
    public final byte[] d;
    public int e;

    public fs5(i93 i93Var, int i, i69 i69Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        this.a = i93Var;
        this.b = i;
        this.c = i69Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(b1f b1fVar) {
        b1fVar.getClass();
        this.a.addTransferListener(b1fVar);
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override
    public final long open(o93 o93Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        i93 i93Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (i93Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = i93Var.read(bArr3, i4, i6);
                        if (read != -1) {
                            i4 += read;
                            i6 -= read;
                        }
                    }
                    while (true) {
                        if (i5 <= 0) {
                            break;
                        } else if (bArr3[i5 - 1] == 0) {
                            i5--;
                        } else {
                            r88 r88Var = new r88(i5, bArr3);
                            i69 i69Var = this.c;
                            if (!i69Var.y) {
                                max = i69Var.s;
                            } else {
                                max = Math.max(i69Var.H.o(true), i69Var.s);
                            }
                            long j = max;
                            int a = r88Var.a();
                            e0f e0fVar = i69Var.x;
                            e0fVar.getClass();
                            e0fVar.e(a, r88Var);
                            e0fVar.a(j, 1, a, 0, null);
                            i69Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = i93Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
