package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class eu5 implements vmc {
    public static final ix4 f;
    public static final ix4 g;
    public final vmc a;
    public final ix4 b;
    public ix4 c;
    public byte[] d;
    public int e;

    static {
        hx4 hx4Var = new hx4();
        hx4Var.s = zt7.n("application/id3");
        f = new ix4(hx4Var);
        hx4 hx4Var2 = new hx4();
        hx4Var2.s = zt7.n("application/x-emsg");
        g = new ix4(hx4Var2);
    }

    public eu5(vmc vmcVar, int i) {
        this.a = vmcVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                wo6.j(dg9.m(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, umc umcVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        ye8 ye8Var = new ye8(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        ix4 ix4Var = this.b;
        String str2 = ix4Var.t;
        String str3 = ix4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                hc4 c = st.c(ye8Var);
                ix4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    ye8Var = new ye8(c2);
                } else {
                    ix4 a2 = c.a();
                    j3e.g("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                j3e.g("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = ye8Var.a();
        vmc vmcVar = this.a;
        vmcVar.e(a3, ye8Var);
        vmcVar.a(j, i, a3, 0, umcVar);
    }

    @Override
    public final void b(ye8 ye8Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        ye8Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(ec3 ec3Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = ec3Var.read(bArr, this.e, i);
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
    public final void e(int i, ye8 ye8Var) {
        xyb.e(this, ye8Var, i);
    }

    @Override
    public final int f(ec3 ec3Var, int i, boolean z) {
        return c(ec3Var, i, z);
    }

    @Override
    public final void g(ix4 ix4Var) {
        this.c = ix4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
