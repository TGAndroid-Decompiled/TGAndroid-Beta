package defpackage;

import java.util.ArrayList;
public final class hj3 implements um3, kw2 {
    public final lj3 a;

    public hj3(lj3 lj3Var) {
        this.a = lj3Var;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void b(k2d k2dVar) {
        this.a.y0(k2dVar);
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        if (!arrayList.isEmpty()) {
            long j = ((bn7) arrayList.get(0)).a;
            if (gj3.D(j)) {
                lj3 lj3Var = this.a;
                lj3Var.y0(lj3Var.getMessagesController().b2(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }
}
