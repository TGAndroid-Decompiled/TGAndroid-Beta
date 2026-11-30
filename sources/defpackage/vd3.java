package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class vd3 {
    public final String a;
    public final t05 b;

    public vd3(Set set, t05 t05Var) {
        this.a = b(set);
        this.b = t05Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            aa0 aa0Var = (aa0) it.next();
            sb.append(aa0Var.a);
            sb.append('/');
            sb.append(aa0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        t05 t05Var = this.b;
        synchronized (((HashSet) t05Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) t05Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(t05Var.F());
    }
}
