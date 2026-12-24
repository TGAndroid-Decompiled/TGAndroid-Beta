package defpackage;

import android.net.Uri;
import java.util.Map;
public final class by5 implements mc3 {
    public final mc3 a;
    public final int b;
    public final rd9 c;
    public final byte[] d;
    public int e;

    public by5(mc3 mc3Var, int i, rd9 rd9Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        this.a = mc3Var;
        this.b = i;
        this.c = rd9Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(snc sncVar) {
        sncVar.getClass();
        this.a.addTransferListener(sncVar);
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
    public final long open(sc3 sc3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        mc3 mc3Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (mc3Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = mc3Var.read(bArr3, i4, i6);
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
                            ye8 ye8Var = new ye8(i5, bArr3);
                            rd9 rd9Var = this.c;
                            if (!rd9Var.y) {
                                max = rd9Var.s;
                            } else {
                                max = Math.max(rd9Var.H.o(true), rd9Var.s);
                            }
                            long j = max;
                            int a = ye8Var.a();
                            vmc vmcVar = rd9Var.x;
                            vmcVar.getClass();
                            vmcVar.e(a, ye8Var);
                            vmcVar.a(j, 1, a, 0, null);
                            rd9Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = mc3Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
