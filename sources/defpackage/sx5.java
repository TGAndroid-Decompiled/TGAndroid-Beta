package defpackage;

import android.net.Uri;
import java.util.Map;
public final class sx5 implements ec3 {
    public final ec3 a;
    public final int b;
    public final nd9 c;
    public final byte[] d;
    public int e;

    public sx5(ec3 ec3Var, int i, nd9 nd9Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        this.a = ec3Var;
        this.b = i;
        this.c = nd9Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(w6e w6eVar) {
        w6eVar.getClass();
        this.a.addTransferListener(w6eVar);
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
    public final long open(kc3 kc3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        ec3 ec3Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (ec3Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = ec3Var.read(bArr3, i4, i6);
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
                            te8 te8Var = new te8(i5, bArr3);
                            nd9 nd9Var = this.c;
                            if (!nd9Var.y) {
                                max = nd9Var.s;
                            } else {
                                max = Math.max(nd9Var.H.n(true), nd9Var.s);
                            }
                            long j = max;
                            int a = te8Var.a();
                            z5e z5eVar = nd9Var.x;
                            z5eVar.getClass();
                            z5eVar.e(a, te8Var);
                            z5eVar.a(j, 1, a, 0, null);
                            nd9Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = ec3Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
