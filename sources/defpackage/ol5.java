package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class ol5 implements v7c {
    public static final dr4 f;
    public static final dr4 g;
    public final v7c a;
    public final dr4 b;
    public dr4 c;
    public byte[] d;
    public int e;

    static {
        cr4 cr4Var = new cr4();
        cr4Var.s = jk7.n("application/id3");
        f = new dr4(cr4Var);
        cr4 cr4Var2 = new cr4();
        cr4Var2.s = jk7.n("application/x-emsg");
        g = new dr4(cr4Var2);
    }

    public ol5(v7c v7cVar, int i) {
        this.a = v7cVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                of6.i(dn9.k(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        d38 d38Var = new d38(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        dr4 dr4Var = this.b;
        String str2 = dr4Var.t;
        String str3 = dr4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                g74 c = cs.c(d38Var);
                dr4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    d38Var = new d38(c2);
                } else {
                    dr4 a2 = c.a();
                    bmd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                bmd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = d38Var.a();
        v7c v7cVar = this.a;
        v7cVar.e(a3, d38Var);
        v7cVar.a(j, i, a3, 0, u7cVar);
    }

    @Override
    public final void b(d38 d38Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        d38Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(y83 y83Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = y83Var.read(bArr, this.e, i);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        this.e += read;
        return read;
    }

    @Override
    public final void e(int i, d38 d38Var) {
        utb.b(this, d38Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(dr4 dr4Var) {
        this.c = dr4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
