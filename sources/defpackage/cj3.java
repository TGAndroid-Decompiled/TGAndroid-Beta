package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class cj3 {
    public final String a;
    public final kb5 b;

    public cj3(Set set, kb5 kb5Var) {
        this.a = b(set);
        this.b = kb5Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sc0 sc0Var = (sc0) it.next();
            sb.append(sc0Var.a);
            sb.append('/');
            sb.append(sc0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        kb5 kb5Var = this.b;
        synchronized (((HashSet) kb5Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) kb5Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(kb5Var.R0());
    }
}
