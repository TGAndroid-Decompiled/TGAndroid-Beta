package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class tk5 implements c7c {
    public static final jq4 f;
    public static final jq4 g;
    public final c7c a;
    public final jq4 b;
    public jq4 c;
    public byte[] d;
    public int e;

    static {
        iq4 iq4Var = new iq4();
        iq4Var.s = pj7.n("application/id3");
        f = new jq4(iq4Var);
        iq4 iq4Var2 = new iq4();
        iq4Var2.s = pj7.n("application/x-emsg");
        g = new jq4(iq4Var2);
    }

    public tk5(c7c c7cVar, int i) {
        this.a = c7cVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                te6.i(nm9.j(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, b7c b7cVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        n28 n28Var = new n28(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        jq4 jq4Var = this.b;
        String str2 = jq4Var.t;
        String str3 = jq4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                l64 c = pr.c(n28Var);
                jq4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    n28Var = new n28(c2);
                } else {
                    jq4 a2 = c.a();
                    bld.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                bld.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = n28Var.a();
        c7c c7cVar = this.a;
        c7cVar.e(a3, n28Var);
        c7cVar.a(j, i, a3, 0, b7cVar);
    }

    @Override
    public final void b(n28 n28Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        n28Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = f83Var.read(bArr, this.e, i);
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
    public final void e(int i, n28 n28Var) {
        psb.b(this, n28Var, i);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override
    public final void g(jq4 jq4Var) {
        this.c = jq4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
