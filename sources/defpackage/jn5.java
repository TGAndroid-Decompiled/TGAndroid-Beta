package defpackage;

import android.net.Uri;
import java.util.Map;
public final class jn5 implements p83 {
    public final p83 a;
    public final int b;
    public final oy8 c;
    public final byte[] d;
    public int e;

    public jn5(p83 p83Var, int i, oy8 oy8Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        this.a = p83Var;
        this.b = i;
        this.c = oy8Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(w5c w5cVar) {
        w5cVar.getClass();
        this.a.addTransferListener(w5cVar);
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
    public final long open(v83 v83Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        p83 p83Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (p83Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = p83Var.read(bArr3, i4, i6);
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
                            n08 n08Var = new n08(i5, bArr3);
                            oy8 oy8Var = this.c;
                            if (!oy8Var.y) {
                                max = oy8Var.s;
                            } else {
                                max = Math.max(oy8Var.E.m(true), oy8Var.s);
                            }
                            long j = max;
                            int a = n08Var.a();
                            y4c y4cVar = oy8Var.x;
                            y4cVar.getClass();
                            y4cVar.e(a, n08Var);
                            y4cVar.a(j, 1, a, 0, null);
                            oy8Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = p83Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
