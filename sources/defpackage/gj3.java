package defpackage;

import java.util.ArrayList;
public final class gj3 implements tm3, jw2 {
    public final kj3 a;

    public gj3(kj3 kj3Var) {
        this.a = kj3Var;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void b(qzc qzcVar) {
        this.a.y0(qzcVar);
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        if (!arrayList.isEmpty()) {
            long j = ((wl7) arrayList.get(0)).a;
            if (fj3.D(j)) {
                kj3 kj3Var = this.a;
                kj3Var.y0(kj3Var.getMessagesController().b2(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        return false;
    }
}
