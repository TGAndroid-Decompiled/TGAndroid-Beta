package defpackage;

import java.util.ArrayList;
public final class a4a extends z3a {
    public final ArrayList j;

    public a4a(a79 a79Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(a79Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override
    public final e4a a() {
        return new a4a(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override
    public final long e(long j) {
        return this.j.size();
    }

    @Override
    public final a79 i(kg9 kg9Var, long j) {
        return (a79) this.j.get((int) (j - this.d));
    }

    @Override
    public final boolean j() {
        return true;
    }
}
