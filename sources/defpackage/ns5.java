package defpackage;

import android.net.Uri;
import java.util.Map;
public final class ns5 implements x93 {
    public final x93 a;
    public final int b;
    public final b79 c;
    public final byte[] d;
    public int e;

    public ns5(x93 x93Var, int i, b79 b79Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        uaf.f(z);
        this.a = x93Var;
        this.b = i;
        this.c = b79Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(ufc ufcVar) {
        ufcVar.getClass();
        this.a.addTransferListener(ufcVar);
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
    public final long open(da3 da3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        x93 x93Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (x93Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = x93Var.read(bArr3, i4, i6);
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
                            m88 m88Var = new m88(i5, bArr3);
                            b79 b79Var = this.c;
                            if (!b79Var.y) {
                                max = b79Var.s;
                            } else {
                                max = Math.max(b79Var.E.o(true), b79Var.s);
                            }
                            long j = max;
                            int a = m88Var.a();
                            wec wecVar = b79Var.x;
                            wecVar.getClass();
                            wecVar.e(a, m88Var);
                            wecVar.a(j, 1, a, 0, null);
                            b79Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = x93Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
