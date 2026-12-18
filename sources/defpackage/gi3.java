package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class gi3 {
    public final String a;
    public final ha5 b;

    public gi3(Set set, ha5 ha5Var) {
        this.a = b(set);
        this.b = ha5Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ub0 ub0Var = (ub0) it.next();
            sb.append(ub0Var.a);
            sb.append('/');
            sb.append(ub0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        ha5 ha5Var = this.b;
        synchronized (((HashSet) ha5Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) ha5Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(ha5Var.z());
    }
}
