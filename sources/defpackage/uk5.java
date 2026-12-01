package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class uk5 implements a7c {
    public static final kq4 f;
    public static final kq4 g;
    public final a7c a;
    public final kq4 b;
    public kq4 c;
    public byte[] d;
    public int e;

    static {
        jq4 jq4Var = new jq4();
        jq4Var.s = pj7.n("application/id3");
        f = new kq4(jq4Var);
        jq4 jq4Var2 = new jq4();
        jq4Var2.s = pj7.n("application/x-emsg");
        g = new kq4(jq4Var2);
    }

    public uk5(a7c a7cVar, int i) {
        this.a = a7cVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                ue6.j(mm9.j(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, z6c z6cVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        m28 m28Var = new m28(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        kq4 kq4Var = this.b;
        String str2 = kq4Var.t;
        String str3 = kq4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                m64 c = pr.c(m28Var);
                kq4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    m28Var = new m28(c2);
                } else {
                    kq4 a2 = c.a();
                    ald.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                ald.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = m28Var.a();
        a7c a7cVar = this.a;
        a7cVar.e(a3, m28Var);
        a7cVar.a(j, i, a3, 0, z6cVar);
    }

    @Override
    public final void b(m28 m28Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        m28Var.k(this.e, i, bArr);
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
    public final void e(int i, m28 m28Var) {
        nsb.b(this, m28Var, i);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override
    public final void g(kq4 kq4Var) {
        this.c = kq4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
