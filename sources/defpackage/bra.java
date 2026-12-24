package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class bra extends dra {
    public static List a(tqa tqaVar) {
        tqaVar.getClass();
        Iterator it = tqaVar.iterator();
        if (!it.hasNext()) {
            return y94.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kq2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
