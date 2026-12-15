package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class nha extends pha {
    public static List a(iha ihaVar) {
        ihaVar.getClass();
        Iterator it = ihaVar.iterator();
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
