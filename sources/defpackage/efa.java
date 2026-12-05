package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class efa extends gfa {
    public static List a(zea zeaVar) {
        zeaVar.getClass();
        Iterator it = zeaVar.iterator();
        if (!it.hasNext()) {
            return b54.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kn2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
