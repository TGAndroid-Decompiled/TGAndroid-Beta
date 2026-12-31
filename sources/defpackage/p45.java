package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class p45 {
    public static volatile p45 b;
    public final HashSet a;

    public p45(byte b2) {
        switch (b2) {
            case 1:
                this.a = new HashSet();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public final void a(wd9 wd9Var) {
        for (int i = 0; i < wd9Var.d; i++) {
            this.a.add(new zca(((Integer) wd9Var.get(i)).intValue()));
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
