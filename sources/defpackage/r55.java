package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class r55 {
    public static volatile r55 b;
    public final HashSet a;

    public r55(byte b2) {
        switch (b2) {
            case 1:
                this.a = new HashSet();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public final void a(ii9 ii9Var) {
        for (int i = 0; i < ii9Var.d; i++) {
            this.a.add(new mia(((Integer) ii9Var.get(i)).intValue()));
        }
    }

    public final Set b() {
        Set unmodifiableSet;
        synchronized (this.a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(this.a);
        }
        return unmodifiableSet;
    }
}
