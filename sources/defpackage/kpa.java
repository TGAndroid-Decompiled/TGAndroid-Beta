package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class kpa extends mpa {
    public static List a(cpa cpaVar) {
        cpaVar.getClass();
        Iterator it = cpaVar.iterator();
        if (!it.hasNext()) {
            return r84.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return ip2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
