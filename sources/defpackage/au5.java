package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class au5 implements llc {
    public static final gx4 f;
    public static final gx4 g;
    public final llc a;
    public final gx4 b;
    public gx4 c;
    public byte[] d;
    public int e;

    static {
        fx4 fx4Var = new fx4();
        fx4Var.s = lt7.n("application/id3");
        f = new gx4(fx4Var);
        fx4 fx4Var2 = new fx4();
        fx4Var2.s = lt7.n("application/x-emsg");
        g = new gx4(fx4Var2);
    }

    public au5(llc llcVar, int i) {
        this.a = llcVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                to6.k(bxb.i(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, klc klcVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        yd8 yd8Var = new yd8(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        gx4 gx4Var = this.b;
        String str2 = gx4Var.t;
        String str3 = gx4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                fc4 c = st.c(yd8Var);
                gx4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    yd8Var = new yd8(c2);
                } else {
                    gx4 a2 = c.a();
                    b2e.g("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                b2e.g("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = yd8Var.a();
        llc llcVar = this.a;
        llcVar.e(a3, yd8Var);
        llcVar.a(j, i, a3, 0, klcVar);
    }

    @Override
    public final void b(yd8 yd8Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        yd8Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(cc3 cc3Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = cc3Var.read(bArr, this.e, i);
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
    public final void e(int i, yd8 yd8Var) {
        bxb.e(this, yd8Var, i);
    }

    @Override
    public final int f(cc3 cc3Var, int i, boolean z) {
        return c(cc3Var, i, z);
    }

    @Override
    public final void g(gx4 gx4Var) {
        this.c = gx4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
