package defpackage;
public final class or5 implements r2a {
    public final ed a;
    public final ed b;
    public long c;

    public or5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        ed edVar;
        ed edVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            edVar = new ed(i, (byte) 9);
            this.a = edVar;
            edVar2 = new ed(i, (byte) 9);
            this.b = edVar2;
            edVar.X(0L);
            edVar2.X(0L);
        } else {
            edVar = new ed(length, (byte) 9);
            this.a = edVar;
            edVar2 = new ed(length, (byte) 9);
            this.b = edVar2;
        }
        edVar.Y(jArr);
        edVar2.Y(jArr2);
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
    public final q2a e(long j) {
        ed edVar = this.b;
        if (edVar.b == 0) {
            t2a t2aVar = t2a.c;
            return new q2a(t2aVar, t2aVar);
        }
        int c = egc.c(edVar, j);
        long h0 = edVar.h0(c);
        ed edVar2 = this.a;
        t2a t2aVar2 = new t2a(h0, edVar2.h0(c));
        if (h0 != j && c != edVar.b - 1) {
            int i = c + 1;
            return new q2a(t2aVar2, new t2a(edVar.h0(i), edVar2.h0(i)));
        }
        return new q2a(t2aVar2, t2aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        ed edVar = this.b;
        int i = edVar.b;
        ed edVar2 = this.a;
        if (i == 0 && j > 0) {
            edVar2.X(0L);
            edVar.X(0L);
        }
        edVar2.X(j2);
        edVar.X(j);
    }
}
