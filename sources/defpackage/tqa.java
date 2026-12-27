package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class tqa extends vqa {
    public static List a(lqa lqaVar) {
        lqaVar.getClass();
        Iterator it = lqaVar.iterator();
        if (!it.hasNext()) {
            return s94.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return cq2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
