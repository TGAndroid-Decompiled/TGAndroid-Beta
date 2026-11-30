package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class dca extends fca {
    public static List a(yba ybaVar) {
        ybaVar.getClass();
        Iterator it = ybaVar.iterator();
        if (!it.hasNext()) {
            return j34.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return dm2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
