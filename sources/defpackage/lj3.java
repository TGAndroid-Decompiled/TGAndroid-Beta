package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class lj3 {
    public final String a;
    public final qb5 b;

    public lj3(Set set, qb5 qb5Var) {
        this.a = b(set);
        this.b = qb5Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            uc0 uc0Var = (uc0) it.next();
            sb.append(uc0Var.a);
            sb.append('/');
            sb.append(uc0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        qb5 qb5Var = this.b;
        synchronized (((HashSet) qb5Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) qb5Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(qb5Var.B());
    }
}
