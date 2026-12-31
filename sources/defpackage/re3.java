package defpackage;

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.Set;
public final class re3 {
    public final String a;
    public final p45 b;

    public re3(Set set, p45 p45Var) {
        this.a = b(set);
        this.b = p45Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            xb0 xb0Var = (xb0) it.next();
            sb.append(xb0Var.a);
            sb.append('/');
            sb.append(xb0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        p45 p45Var = this.b;
        synchronized (p45Var.a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(p45Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(p45Var.b());
    }
}
