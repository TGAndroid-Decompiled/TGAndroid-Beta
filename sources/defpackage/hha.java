package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class hha extends jha {
    public static List a(cha chaVar) {
        chaVar.getClass();
        Iterator it = chaVar.iterator();
        if (!it.hasNext()) {
            return v54.a;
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
