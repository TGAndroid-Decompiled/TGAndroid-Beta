package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class gn5 implements jac {
    public static final ur4 f;
    public static final ur4 g;
    public final jac a;
    public final ur4 b;
    public ur4 c;
    public byte[] d;
    public int e;

    static {
        tr4 tr4Var = new tr4();
        tr4Var.s = gm7.n("application/id3");
        f = new ur4(tr4Var);
        tr4 tr4Var2 = new tr4();
        tr4Var2.s = gm7.n("application/x-emsg");
        g = new ur4(tr4Var2);
    }

    public gn5(jac jacVar, int i) {
        this.a = jacVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                jh6.j(op9.k(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, iac iacVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        z58 z58Var = new z58(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        ur4 ur4Var = this.b;
        String str2 = ur4Var.t;
        String str3 = ur4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                o74 c = ps.c(z58Var);
                ur4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    z58Var = new z58(c2);
                } else {
                    ur4 a2 = c.a();
                    ood.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                ood.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = z58Var.a();
        jac jacVar = this.a;
        jacVar.e(a3, z58Var);
        jacVar.a(j, i, a3, 0, iacVar);
    }

    @Override
    public final void b(z58 z58Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        z58Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(i93 i93Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = i93Var.read(bArr, this.e, i);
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
    public final void e(int i, z58 z58Var) {
        kwb.b(this, z58Var, i);
    }

    @Override
    public final int f(i93 i93Var, int i, boolean z) {
        return c(i93Var, i, z);
    }

    @Override
    public final void g(ur4 ur4Var) {
        this.c = ur4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
