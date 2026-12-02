package defpackage;

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.Set;
public final class mf3 {
    public final String a;
    public final g35 b;

    public mf3(Set set, g35 g35Var) {
        this.a = b(set);
        this.b = g35Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            xa0 xa0Var = (xa0) it.next();
            sb.append(xa0Var.a);
            sb.append('/');
            sb.append(xa0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        g35 g35Var = this.b;
        synchronized (g35Var.a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(g35Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(g35Var.b());
    }
}
