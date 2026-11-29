package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class dba extends fba {
    public static List a(yaa yaaVar) {
        yaaVar.getClass();
        Iterator it = yaaVar.iterator();
        if (!it.hasNext()) {
            return c44.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return an2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
