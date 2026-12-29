package defpackage;
public final class dw5 implements b9a {
    public final ne a;
    public final ne b;
    public long c;

    public dw5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        ne neVar;
        ne neVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            neVar = new ne(i, (byte) 8);
            this.a = neVar;
            neVar2 = new ne(i, (byte) 8);
            this.b = neVar2;
            neVar.l(0L);
            neVar2.l(0L);
        } else {
            neVar = new ne(length, (byte) 8);
            this.a = neVar;
            neVar2 = new ne(length, (byte) 8);
            this.b = neVar2;
        }
        neVar.n(jArr);
        neVar2.n(jArr2);
        this.c = j;
    }

    @Override
    public final boolean d() {
        if (this.b.b > 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final a9a f(long j) {
        ne neVar = this.b;
        if (neVar.b == 0) {
            d9a d9aVar = d9a.c;
            return new a9a(d9aVar, d9aVar);
        }
        int c = lbf.c(neVar, j);
        long H = neVar.H(c);
        ne neVar2 = this.a;
        d9a d9aVar2 = new d9a(H, neVar2.H(c));
        if (H != j && c != neVar.b - 1) {
            int i = c + 1;
            return new a9a(d9aVar2, new d9a(neVar.H(i), neVar2.H(i)));
        }
        return new a9a(d9aVar2, d9aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        ne neVar = this.b;
        int i = neVar.b;
        ne neVar2 = this.a;
        if (i == 0 && j > 0) {
            neVar2.l(0L);
            neVar.l(0L);
        }
        neVar2.l(j2);
        neVar.l(j);
    }
}
