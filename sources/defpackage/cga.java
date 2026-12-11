package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class cga extends ega {
    public static List a(xfa xfaVar) {
        xfaVar.getClass();
        Iterator it = xfaVar.iterator();
        if (!it.hasNext()) {
            return h54.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return tn2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
