package defpackage;

import android.net.Uri;
import java.util.Map;
public final class po5 implements n83 {
    public final n83 a;
    public final int b;
    public final o09 c;
    public final byte[] d;
    public int e;

    public po5(n83 n83Var, int i, o09 o09Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        this.a = n83Var;
        this.b = i;
        this.c = o09Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(v7c v7cVar) {
        v7cVar.getClass();
        this.a.addTransferListener(v7cVar);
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
    public final long open(t83 t83Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        n83 n83Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (n83Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = n83Var.read(bArr3, i4, i6);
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
                            j28 j28Var = new j28(i5, bArr3);
                            o09 o09Var = this.c;
                            if (!o09Var.y) {
                                max = o09Var.s;
                            } else {
                                max = Math.max(o09Var.E.m(true), o09Var.s);
                            }
                            long j = max;
                            int a = j28Var.a();
                            x6c x6cVar = o09Var.x;
                            x6cVar.getClass();
                            x6cVar.e(a, j28Var);
                            x6cVar.a(j, 1, a, 0, null);
                            o09Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = n83Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
