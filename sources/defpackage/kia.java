package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class kia extends mia {
    public static List a(cia ciaVar) {
        ciaVar.getClass();
        Iterator it = ciaVar.iterator();
        if (!it.hasNext()) {
            return d64.a;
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
