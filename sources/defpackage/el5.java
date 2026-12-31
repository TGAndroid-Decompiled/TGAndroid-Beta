package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class el5 implements m8f {
    public static final qq4 f;
    public static final qq4 g;
    public final m8f a;
    public final qq4 b;
    public qq4 c;
    public byte[] d;
    public int e;

    static {
        pq4 pq4Var = new pq4();
        pq4Var.s = rj7.n("application/id3");
        f = new qq4(pq4Var);
        pq4 pq4Var2 = new pq4();
        pq4Var2.s = rj7.n("application/x-emsg");
        g = new qq4(pq4Var2);
    }

    public el5(m8f m8fVar, int i) {
        this.a = m8fVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                qf6.j(loa.k(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, l8f l8fVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        h48 h48Var = new h48(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        qq4 qq4Var = this.b;
        String str2 = qq4Var.t;
        String str3 = qq4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                l64 c = et.c(h48Var);
                qq4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    h48Var = new h48(c2);
                } else {
                    qq4 a2 = c.a();
                    log.g("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                log.g("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = h48Var.a();
        m8f m8fVar = this.a;
        m8fVar.e(a3, h48Var);
        m8fVar.a(j, i, a3, 0, l8fVar);
    }

    @Override
    public final void b(h48 h48Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        h48Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(l73 l73Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = l73Var.read(bArr, this.e, i);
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
    public final void e(int i, h48 h48Var) {
        loa.f(this, h48Var, i);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override
    public final void g(qq4 qq4Var) {
        this.c = qq4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
