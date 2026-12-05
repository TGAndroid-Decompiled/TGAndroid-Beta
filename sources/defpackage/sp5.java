package defpackage;

import android.net.Uri;
import java.util.Map;
public final class sp5 implements g93 {
    public final g93 a;
    public final int b;
    public final q29 c;
    public final byte[] d;
    public int e;

    public sp5(g93 g93Var, int i, q29 q29Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        this.a = g93Var;
        this.b = i;
        this.c = q29Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(hac hacVar) {
        hacVar.getClass();
        this.a.addTransferListener(hacVar);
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
    public final long open(m93 m93Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        g93 g93Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (g93Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = g93Var.read(bArr3, i4, i6);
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
                            l48 l48Var = new l48(i5, bArr3);
                            q29 q29Var = this.c;
                            if (!q29Var.y) {
                                max = q29Var.s;
                            } else {
                                max = Math.max(q29Var.E.m(true), q29Var.s);
                            }
                            long j = max;
                            int a = l48Var.a();
                            j9c j9cVar = q29Var.x;
                            j9cVar.getClass();
                            j9cVar.e(a, l48Var);
                            j9cVar.a(j, 1, a, 0, null);
                            q29Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = g93Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
