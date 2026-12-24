package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class qo5 implements wec {
    public static final is4 f;
    public static final is4 g;
    public final wec a;
    public final is4 b;
    public is4 c;
    public byte[] d;
    public int e;

    static {
        hs4 hs4Var = new hs4();
        hs4Var.s = yn7.n("application/id3");
        f = new is4(hs4Var);
        hs4 hs4Var2 = new hs4();
        hs4Var2.s = yn7.n("application/x-emsg");
        g = new is4(hs4Var2);
    }

    public qo5(wec wecVar, int i) {
        this.a = wecVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                vi6.i(nu9.k(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, vec vecVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        m88 m88Var = new m88(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        is4 is4Var = this.b;
        String str2 = is4Var.t;
        String str3 = is4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                b84 c = qs.c(m88Var);
                is4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    m88Var = new m88(c2);
                } else {
                    is4 a2 = c.a();
                    rtd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                rtd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = m88Var.a();
        wec wecVar = this.a;
        wecVar.e(a3, m88Var);
        wecVar.a(j, i, a3, 0, vecVar);
    }

    @Override
    public final void b(m88 m88Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        m88Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(p93 p93Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = p93Var.read(bArr, this.e, i);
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
    public final void e(int i, m88 m88Var) {
        m0c.b(this, m88Var, i);
    }

    @Override
    public final int f(p93 p93Var, int i, boolean z) {
        return c(p93Var, i, z);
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
