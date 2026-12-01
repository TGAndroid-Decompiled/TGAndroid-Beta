package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class ida extends kda {
    public static List a(dda ddaVar) {
        ddaVar.getClass();
        Iterator it = ddaVar.iterator();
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
