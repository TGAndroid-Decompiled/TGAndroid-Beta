package defpackage;

import android.net.Uri;
import java.util.Map;
public final class om5 implements q73 {
    public final q73 a;
    public final int b;
    public final fy8 c;
    public final byte[] d;
    public int e;

    public om5(q73 q73Var, int i, fy8 fy8Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        this.a = q73Var;
        this.b = i;
        this.c = fy8Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(m5c m5cVar) {
        m5cVar.getClass();
        this.a.addTransferListener(m5cVar);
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
    public final long open(w73 w73Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        q73 q73Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (q73Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = q73Var.read(bArr3, i4, i6);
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
                            b08 b08Var = new b08(i5, bArr3);
                            fy8 fy8Var = this.c;
                            if (!fy8Var.y) {
                                max = fy8Var.s;
                            } else {
                                max = Math.max(fy8Var.E.k(true), fy8Var.s);
                            }
                            long j = max;
                            int a = b08Var.a();
                            o4c o4cVar = fy8Var.x;
                            o4cVar.getClass();
                            o4cVar.e(a, b08Var);
                            o4cVar.a(j, 1, a, 0, null);
                            fy8Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = q73Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
