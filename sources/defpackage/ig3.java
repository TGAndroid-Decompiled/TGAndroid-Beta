package defpackage;

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.Set;
public final class ig3 {
    public final String a;
    public final p55 b;

    public ig3(Set set, p55 p55Var) {
        this.a = b(set);
        this.b = p55Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            jb0 jb0Var = (jb0) it.next();
            sb.append(jb0Var.a);
            sb.append('/');
            sb.append(jb0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        p55 p55Var = this.b;
        synchronized (p55Var.a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(p55Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(p55Var.b());
    }
}
