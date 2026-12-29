package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class ig3 {
    public final String a;
    public final j75 b;

    public ig3(Set set, j75 j75Var) {
        this.a = b(set);
        this.b = j75Var;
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
        j75 j75Var = this.b;
        synchronized (((HashSet) j75Var.b)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) j75Var.b);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(j75Var.B());
    }
}
