package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class co5 implements dcc {
    public static final hs4 f;
    public static final hs4 g;
    public final dcc a;
    public final hs4 b;
    public hs4 c;
    public byte[] d;
    public int e;

    static {
        gs4 gs4Var = new gs4();
        gs4Var.s = tm7.n("application/id3");
        f = new hs4(gs4Var);
        gs4 gs4Var2 = new gs4();
        gs4Var2.s = tm7.n("application/x-emsg");
        g = new hs4(gs4Var2);
    }

    public co5(dcc dccVar, int i) {
        this.a = dccVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                gi6.j(ps9.j(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, ccc cccVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        s68 s68Var = new s68(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        hs4 hs4Var = this.b;
        String str2 = hs4Var.t;
        String str3 = hs4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                d84 c = qs.c(s68Var);
                hs4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    s68Var = new s68(c2);
                } else {
                    hs4 a2 = c.a();
                    jqd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                jqd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = s68Var.a();
        dcc dccVar = this.a;
        dccVar.e(a3, s68Var);
        dccVar.a(j, i, a3, 0, cccVar);
    }

    @Override
    public final void b(s68 s68Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        s68Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = u93Var.read(bArr, this.e, i);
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
    public final void e(int i, s68 s68Var) {
        j4c.b(this, s68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(hs4 hs4Var) {
        this.c = hs4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
