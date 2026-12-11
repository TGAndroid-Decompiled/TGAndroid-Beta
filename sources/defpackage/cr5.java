package defpackage;

import android.net.Uri;
import java.util.Map;
public final class cr5 implements o93 {
    public final o93 a;
    public final int b;
    public final z39 c;
    public final byte[] d;
    public int e;

    public cr5(o93 o93Var, int i, z39 z39Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        this.a = o93Var;
        this.b = i;
        this.c = z39Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(bbc bbcVar) {
        bbcVar.getClass();
        this.a.addTransferListener(bbcVar);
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
    public final long open(u93 u93Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        o93 o93Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (o93Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = o93Var.read(bArr3, i4, i6);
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
                            o58 o58Var = new o58(i5, bArr3);
                            z39 z39Var = this.c;
                            if (!z39Var.y) {
                                max = z39Var.s;
                            } else {
                                max = Math.max(z39Var.E.n(true), z39Var.s);
                            }
                            long j = max;
                            int a = o58Var.a();
                            dac dacVar = z39Var.x;
                            dacVar.getClass();
                            dacVar.e(a, o58Var);
                            dacVar.a(j, 1, a, 0, null);
                            z39Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = o93Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
