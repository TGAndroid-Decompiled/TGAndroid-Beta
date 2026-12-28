package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class hg3 {
    public final String a;
    public final i75 b;

    public hg3(Set set, i75 i75Var) {
        this.a = b(set);
        this.b = i75Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cc0 cc0Var = (cc0) it.next();
            sb.append(cc0Var.a);
            sb.append('/');
            sb.append(cc0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        i75 i75Var = this.b;
        synchronized (((HashSet) i75Var.b)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) i75Var.b);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(i75Var.B());
    }
}
