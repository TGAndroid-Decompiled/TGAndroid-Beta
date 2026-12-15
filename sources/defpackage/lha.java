package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class lha extends nha {
    public static List a(gha ghaVar) {
        ghaVar.getClass();
        Iterator it = ghaVar.iterator();
        if (!it.hasNext()) {
            return y54.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return fo2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
