package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class si5 implements o4c {
    public static final ip4 f;
    public static final ip4 g;
    public final o4c a;
    public final ip4 b;
    public ip4 c;
    public byte[] d;
    public int e;

    static {
        hp4 hp4Var = new hp4();
        hp4Var.s = lh7.n("application/id3");
        f = new ip4(hp4Var);
        hp4 hp4Var2 = new hp4();
        hp4Var2.s = lh7.n("application/x-emsg");
        g = new ip4(hp4Var2);
    }

    public si5(o4c o4cVar, int i) {
        this.a = o4cVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                kr5.i(ck9.k(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, n4c n4cVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        b08 b08Var = new b08(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        ip4 ip4Var = this.b;
        String str2 = ip4Var.t;
        String str3 = ip4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                o54 c = qr.c(b08Var);
                ip4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    b08Var = new b08(c2);
                } else {
                    ip4 a2 = c.a();
                    bid.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                bid.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = b08Var.a();
        o4c o4cVar = this.a;
        o4cVar.e(a3, b08Var);
        o4cVar.a(j, i, a3, 0, n4cVar);
    }

    @Override
    public final void b(b08 b08Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        b08Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(i73 i73Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = i73Var.read(bArr, this.e, i);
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
    public final void e(int i, b08 b08Var) {
        mqb.b(this, b08Var, i);
    }

    @Override
    public final int f(i73 i73Var, int i, boolean z) {
        return c(i73Var, i, z);
    }

    @Override
    public final void g(ip4 ip4Var) {
        this.c = ip4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
