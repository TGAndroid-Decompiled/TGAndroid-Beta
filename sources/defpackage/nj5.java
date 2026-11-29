package defpackage;

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;
public final class nj5 implements y4c {
    public static final np4 f;
    public static final np4 g;
    public final y4c a;
    public final np4 b;
    public np4 c;
    public byte[] d;
    public int e;

    static {
        mp4 mp4Var = new mp4();
        mp4Var.s = hi7.n("application/id3");
        f = new np4(mp4Var);
        mp4 mp4Var2 = new mp4();
        mp4Var2.s = hi7.n("application/x-emsg");
        g = new np4(mp4Var2);
    }

    public nj5(y4c y4cVar, int i) {
        this.a = y4cVar;
        if (i != 1) {
            if (i == 3) {
                this.b = g;
            } else {
                no5.i(mk9.k(i, "Unknown metadataType: "));
                throw null;
            }
        } else {
            this.b = f;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, x4c x4cVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        n08 n08Var = new n08(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        np4 np4Var = this.b;
        String str2 = np4Var.t;
        String str3 = np4Var.t;
        if (!Objects.equals(str, str2)) {
            if ("application/x-emsg".equals(this.c.t)) {
                j64 c = qs.c(n08Var);
                np4 a = c.a();
                if (a != null && Objects.equals(str3, a.t)) {
                    byte[] c2 = c.c();
                    c2.getClass();
                    n08Var = new n08(c2);
                } else {
                    np4 a2 = c.a();
                    rid.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + a2);
                    return;
                }
            } else {
                rid.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
        }
        int a3 = n08Var.a();
        y4c y4cVar = this.a;
        y4cVar.e(a3, n08Var);
        y4cVar.a(j, i, a3, 0, x4cVar);
    }

    @Override
    public final void b(n08 n08Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        n08Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override
    public final int c(h83 h83Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = h83Var.read(bArr, this.e, i);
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
    public final void e(int i, n08 n08Var) {
        yqb.b(this, n08Var, i);
    }

    @Override
    public final int f(h83 h83Var, int i, boolean z) {
        return c(h83Var, i, z);
    }

    @Override
    public final void g(np4 np4Var) {
        this.c = np4Var;
        this.a.g(this.b);
    }

    @Override
    public final void d(long j) {
    }
}
