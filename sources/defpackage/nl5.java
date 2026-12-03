package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class nl5 implements u7c {
    public static final cr4 f;
    public static final cr4 g;
    public final u7c a;
    public final cr4 b;
    public cr4 c;
    public byte[] d;
    public int e;

    static {
        br4 br4Var = new br4();
        br4Var.s = ik7.n("application/id3");
        f = new cr4(br4Var);
        br4 br4Var2 = new br4();
        br4Var2.s = ik7.n("application/x-emsg");
        g = new cr4(br4Var2);
    }

    public nl5(u7c u7cVar, int i) {
        this.a = u7cVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                nf6.i(cn9.k(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, t7c t7cVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        c38 c38Var = new c38(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        cr4 cr4Var = this.b;
        String str2 = cr4Var.t;
        String str3 = cr4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                g74 c = cs.c(c38Var);
                cr4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    c38Var = new c38(c2);
                } else {
                    cr4 a2 = c.a();
                    amd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                amd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = c38Var.a();
        u7c u7cVar = this.a;
        u7cVar.e(a3, c38Var);
        u7cVar.a(j, i, a3, 0, t7cVar);
    }

    @Override
    public final void b(c38 c38Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        c38Var.k(this.e, i, bArr);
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
    public final void e(int i, c38 c38Var) {
        ttb.b(this, c38Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(cr4 cr4Var) {
        this.c = cr4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
