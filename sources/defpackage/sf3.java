package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class sf3 {
    public final String a;
    public final v35 b;

    public sf3(Set set, v35 v35Var) {
        this.a = b(set);
        this.b = v35Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            db0 db0Var = (db0) it.next();
            sb.append(db0Var.a);
            sb.append('/');
            sb.append(db0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        v35 v35Var = this.b;
        synchronized (((HashSet) v35Var.b)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) v35Var.b);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(v35Var.N0());
    }
}
