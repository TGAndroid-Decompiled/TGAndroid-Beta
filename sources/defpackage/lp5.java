package defpackage;

import android.net.Uri;
import java.util.Map;
public final class lp5 implements h93 {
    public final h93 a;
    public final int b;
    public final j19 c;
    public final byte[] d;
    public int e;

    public lp5(h93 h93Var, int i, j19 j19Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        this.a = h93Var;
        this.b = i;
        this.c = j19Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(t8c t8cVar) {
        t8cVar.getClass();
        this.a.addTransferListener(t8cVar);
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
    public final long open(n93 n93Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        h93 h93Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (h93Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = h93Var.read(bArr3, i4, i6);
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
                            d38 d38Var = new d38(i5, bArr3);
                            j19 j19Var = this.c;
                            if (!j19Var.y) {
                                max = j19Var.s;
                            } else {
                                max = Math.max(j19Var.E.m(true), j19Var.s);
                            }
                            long j = max;
                            int a = d38Var.a();
                            v7c v7cVar = j19Var.x;
                            v7cVar.getClass();
                            v7cVar.e(a, d38Var);
                            v7cVar.a(j, 1, a, 0, null);
                            j19Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = h93Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
