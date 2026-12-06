package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class pfa extends rfa {
    public static List a(kfa kfaVar) {
        kfaVar.getClass();
        Iterator it = kfaVar.iterator();
        if (!it.hasNext()) {
            return f54.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return on2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
