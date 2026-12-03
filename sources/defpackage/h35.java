package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class h35 {
    public static volatile h35 b;
    public final HashSet a;

    public h35(byte b2) {
        switch (b2) {
            case 1:
                this.a = new HashSet();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public final void a(te9 te9Var) {
        for (int i = 0; i < te9Var.d; i++) {
            this.a.add(new uea(((Integer) te9Var.get(i)).intValue()));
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
