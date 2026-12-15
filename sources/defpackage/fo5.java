package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class fo5 implements hcc {
    public static final is4 f;
    public static final is4 g;
    public final hcc a;
    public final is4 b;
    public is4 c;
    public byte[] d;
    public int e;

    static {
        hs4 hs4Var = new hs4();
        hs4Var.s = wm7.n("application/id3");
        f = new is4(hs4Var);
        hs4 hs4Var2 = new hs4();
        hs4Var2.s = wm7.n("application/x-emsg");
        g = new is4(hs4Var2);
    }

    public fo5(hcc hccVar, int i) {
        this.a = hccVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                ji6.j(ss9.j(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, gcc gccVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        v68 v68Var = new v68(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        is4 is4Var = this.b;
        String str2 = is4Var.t;
        String str3 = is4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                e84 c = qs.c(v68Var);
                is4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    v68Var = new v68(c2);
                } else {
                    is4 a2 = c.a();
                    nqd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                nqd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = v68Var.a();
        hcc hccVar = this.a;
        hccVar.e(a3, v68Var);
        hccVar.a(j, i, a3, 0, gccVar);
    }

    @Override
    public final void b(v68 v68Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        v68Var.k(this.e, i, bArr);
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
    public final void e(int i, v68 v68Var) {
        n4c.b(this, v68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(is4 is4Var) {
        this.c = is4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
