package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class te3 {
    public final String a;
    public final m25 b;

    public te3(Set set, m25 m25Var) {
        this.a = b(set);
        this.b = m25Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ka0 ka0Var = (ka0) it.next();
            sb.append(ka0Var.a);
            sb.append('/');
            sb.append(ka0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        m25 m25Var = this.b;
        synchronized (((HashSet) m25Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) m25Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(m25Var.O());
    }
}
