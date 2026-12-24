package defpackage;
public final class hw5 implements v9a {
    public final qd a;
    public final qd b;
    public long c;

    public hw5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        qd qdVar;
        qd qdVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        uaf.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            qdVar = new qd(i, (byte) 8);
            this.a = qdVar;
            qdVar2 = new qd(i, (byte) 8);
            this.b = qdVar2;
            qdVar.X(0L);
            qdVar2.X(0L);
        } else {
            qdVar = new qd(length, (byte) 8);
            this.a = qdVar;
            qdVar2 = new qd(length, (byte) 8);
            this.b = qdVar2;
        }
        qdVar.Y(jArr);
        qdVar2.Y(jArr2);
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
    public final u9a f(long j) {
        qd qdVar = this.b;
        if (qdVar.b == 0) {
            x9a x9aVar = x9a.c;
            return new u9a(x9aVar, x9aVar);
        }
        int c = spc.c(qdVar, j);
        long h0 = qdVar.h0(c);
        qd qdVar2 = this.a;
        x9a x9aVar2 = new x9a(h0, qdVar2.h0(c));
        if (h0 != j && c != qdVar.b - 1) {
            int i = c + 1;
            return new u9a(x9aVar2, new x9a(qdVar.h0(i), qdVar2.h0(i)));
        }
        return new u9a(x9aVar2, x9aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        qd qdVar = this.b;
        int i = qdVar.b;
        qd qdVar2 = this.a;
        if (i == 0 && j > 0) {
            qdVar2.X(0L);
            qdVar.X(0L);
        }
        qdVar2.X(j2);
        qdVar.X(j);
    }
}
