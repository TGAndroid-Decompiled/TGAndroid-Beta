package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class jj3 {
    public final String a;
    public final ob5 b;

    public jj3(Set set, ob5 ob5Var) {
        this.a = b(set);
        this.b = ob5Var;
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
        ob5 ob5Var = this.b;
        synchronized (((HashSet) ob5Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) ob5Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(ob5Var.B());
    }
}
