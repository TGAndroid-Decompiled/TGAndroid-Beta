package defpackage;

import java.util.ArrayList;
public final class lha extends kha {
    public final ArrayList j;

    public lha(dk9 dk9Var, long j, long j2, long j3, long j4, ArrayList arrayList, long j5, ArrayList arrayList2, long j6, long j7) {
        super(dk9Var, j, j2, j3, j4, arrayList, j5, j6, j7);
        this.j = arrayList2;
    }

    @Override
    public final pha a() {
        return new lha(this.a, this.b, 0L, this.d, this.e, this.f, this.i, this.j, this.g, this.h);
    }

    @Override
    public final long e(long j) {
        return this.j.size();
    }

    @Override
    public final dk9 i(et9 et9Var, long j) {
        return (dk9) this.j.get((int) (j - this.d));
    }

    @Override
    public final boolean j() {
        return true;
    }
}
