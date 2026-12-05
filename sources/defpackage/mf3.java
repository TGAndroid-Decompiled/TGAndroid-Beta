package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class mf3 {
    public final String a;
    public final p35 b;

    public mf3(Set set, p35 p35Var) {
        this.a = b(set);
        this.b = p35Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ya0 ya0Var = (ya0) it.next();
            sb.append(ya0Var.a);
            sb.append('/');
            sb.append(ya0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        p35 p35Var = this.b;
        synchronized (((HashSet) p35Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) p35Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(p35Var.P());
    }
}
