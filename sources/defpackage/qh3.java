package defpackage;

import java.util.ArrayList;
public final class qh3 implements dl3, vu2 {
    public final uh3 a;

    public qh3(uh3 uh3Var) {
        this.a = uh3Var;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void b(s8d s8dVar) {
        this.a.x0(s8dVar);
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        if (!arrayList.isEmpty()) {
            long j = ((vi7) arrayList.get(0)).a;
            if (nth.D(j)) {
                uh3 uh3Var = this.a;
                uh3Var.x0(uh3Var.getMessagesController().b2(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }
}
