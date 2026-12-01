package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class eda extends gda {
    public static List a(zca zcaVar) {
        zcaVar.getClass();
        Iterator it = zcaVar.iterator();
        if (!it.hasNext()) {
            return f44.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return wm2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
