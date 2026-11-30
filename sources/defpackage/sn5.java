package defpackage;

import android.net.Uri;
import java.util.Map;
public final class sn5 implements t73 {
    public final t73 a;
    public final int b;
    public final oz8 c;
    public final byte[] d;
    public int e;

    public sn5(t73 t73Var, int i, oz8 oz8Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        this.a = t73Var;
        this.b = i;
        this.c = oz8Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(t6c t6cVar) {
        t6cVar.getClass();
        this.a.addTransferListener(t6cVar);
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
    public final long open(z73 z73Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        t73 t73Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (t73Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = t73Var.read(bArr3, i4, i6);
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
                            i18 i18Var = new i18(i5, bArr3);
                            oz8 oz8Var = this.c;
                            if (!oz8Var.y) {
                                max = oz8Var.s;
                            } else {
                                max = Math.max(oz8Var.E.j(true), oz8Var.s);
                            }
                            long j = max;
                            int a = i18Var.a();
                            v5c v5cVar = oz8Var.x;
                            v5cVar.getClass();
                            v5cVar.e(a, i18Var);
                            v5cVar.a(j, 1, a, 0, null);
                            oz8Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = t73Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
