package defpackage;
public final class gt5 implements k4a {
    public final md a;
    public final md b;
    public long c;

    public gt5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        md mdVar;
        md mdVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            mdVar = new md(i, (byte) 9);
            this.a = mdVar;
            mdVar2 = new md(i, (byte) 9);
            this.b = mdVar2;
            mdVar.Y(0L);
            mdVar2.Y(0L);
        } else {
            mdVar = new md(length, (byte) 9);
            this.a = mdVar;
            mdVar2 = new md(length, (byte) 9);
            this.b = mdVar2;
        }
        mdVar.Z(jArr);
        mdVar2.Z(jArr2);
        this.c = j;
    }

    @Override
    public final boolean c() {
        if (this.b.b > 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final j4a e(long j) {
        md mdVar = this.b;
        if (mdVar.b == 0) {
            m4a m4aVar = m4a.c;
            return new j4a(m4aVar, m4aVar);
        }
        int c = hic.c(mdVar, j);
        long i0 = mdVar.i0(c);
        md mdVar2 = this.a;
        m4a m4aVar2 = new m4a(i0, mdVar2.i0(c));
        if (i0 != j && c != mdVar.b - 1) {
            int i = c + 1;
            return new j4a(m4aVar2, new m4a(mdVar.i0(i), mdVar2.i0(i)));
        }
        return new j4a(m4aVar2, m4aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        md mdVar = this.b;
        int i = mdVar.b;
        md mdVar2 = this.a;
        if (i == 0 && j > 0) {
            mdVar2.Y(0L);
            mdVar.Y(0L);
        }
        mdVar2.Y(j2);
        mdVar.Y(j);
    }
}
