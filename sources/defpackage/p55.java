package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class p55 {
    public static volatile p55 b;
    public final HashSet a;

    public p55(byte b2) {
        switch (b2) {
            case 1:
                this.a = new HashSet();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public final void a(fi9 fi9Var) {
        for (int i = 0; i < fi9Var.d; i++) {
            this.a.add(new jia(((Integer) fi9Var.get(i)).intValue()));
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
