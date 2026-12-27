package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class vt5 implements z5e {
    public static final cx4 f;
    public static final cx4 g;
    public final z5e a;
    public final cx4 b;
    public cx4 c;
    public byte[] d;
    public int e;

    static {
        bx4 bx4Var = new bx4();
        bx4Var.s = vt7.n("application/id3");
        f = new cx4(bx4Var);
        bx4 bx4Var2 = new bx4();
        bx4Var2.s = vt7.n("application/x-emsg");
        g = new cx4(bx4Var2);
    }

    public vt5(z5e z5eVar, int i) {
        this.a = z5eVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                po6.j(ayb.i(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, y5e y5eVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        te8 te8Var = new te8(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        cx4 cx4Var = this.b;
        String str2 = cx4Var.t;
        String str3 = cx4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                ac4 c = qt.c(te8Var);
                cx4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    te8Var = new te8(c2);
                } else {
                    cx4 a2 = c.a();
                    rmf.g("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                rmf.g("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = te8Var.a();
        z5e z5eVar = this.a;
        z5eVar.e(a3, te8Var);
        z5eVar.a(j, i, a3, 0, y5eVar);
    }

    @Override
    public final void b(te8 te8Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        te8Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(wb3 wb3Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = wb3Var.read(bArr, this.e, i);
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
    public final void e(int i, te8 te8Var) {
        ayb.e(this, te8Var, i);
    }

    @Override
    public final int f(wb3 wb3Var, int i, boolean z) {
        return c(wb3Var, i, z);
    }

    @Override
    public final void g(cx4 cx4Var) {
        this.c = cx4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
