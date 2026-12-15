package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class kha extends mha {
    public static List a(fha fhaVar) {
        fhaVar.getClass();
        Iterator it = fhaVar.iterator();
        if (!it.hasNext()) {
            return x54.a;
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
