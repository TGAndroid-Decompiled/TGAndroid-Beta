package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class s55 {
    public static volatile s55 b;
    public final HashSet a;

    public s55(byte b2) {
        switch (b2) {
            case 1:
                this.a = new HashSet();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public final void a(ji9 ji9Var) {
        for (int i = 0; i < ji9Var.d; i++) {
            this.a.add(new nia(((Integer) ji9Var.get(i)).intValue()));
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
