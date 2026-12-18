package defpackage;

import android.net.Uri;
import java.util.Map;
public final class uw5 implements ib3 {
    public final ib3 a;
    public final int b;
    public final zb9 c;
    public final byte[] d;
    public int e;

    public uw5(ib3 ib3Var, int i, zb9 zb9Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        this.a = ib3Var;
        this.b = i;
        this.c = zb9Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(olc olcVar) {
        olcVar.getClass();
        this.a.addTransferListener(olcVar);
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
    public final long open(ob3 ob3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        ib3 ib3Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (ib3Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = ib3Var.read(bArr3, i4, i6);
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
                            jd8 jd8Var = new jd8(i5, bArr3);
                            zb9 zb9Var = this.c;
                            if (!zb9Var.y) {
                                max = zb9Var.s;
                            } else {
                                max = Math.max(zb9Var.H.k(true), zb9Var.s);
                            }
                            long j = max;
                            int a = jd8Var.a();
                            rkc rkcVar = zb9Var.x;
                            rkcVar.getClass();
                            rkcVar.e(a, jd8Var);
                            rkcVar.a(j, 1, a, 0, null);
                            zb9Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = ib3Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
