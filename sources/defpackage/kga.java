package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class kga extends mga {
    public static List a(fga fgaVar) {
        fgaVar.getClass();
        Iterator it = fgaVar.iterator();
        if (!it.hasNext()) {
            return j54.a;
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
