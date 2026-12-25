package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class bqa extends dqa {
    public static List a(tpa tpaVar) {
        tpaVar.getClass();
        Iterator it = tpaVar.iterator();
        if (!it.hasNext()) {
            return w94.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return iq2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
