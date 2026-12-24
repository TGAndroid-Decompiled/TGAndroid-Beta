package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class jja extends lja {
    public static List a(eja ejaVar) {
        ejaVar.getClass();
        Iterator it = ejaVar.iterator();
        if (!it.hasNext()) {
            return w54.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return do2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
