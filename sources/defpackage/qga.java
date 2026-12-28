package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class qga extends sga {
    public static List a(iga igaVar) {
        igaVar.getClass();
        Iterator it = igaVar.iterator();
        if (!it.hasNext()) {
            return c64.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return nn2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
