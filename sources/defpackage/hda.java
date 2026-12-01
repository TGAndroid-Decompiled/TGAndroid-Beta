package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class hda extends jda {
    public static List a(cda cdaVar) {
        cdaVar.getClass();
        Iterator it = cdaVar.iterator();
        if (!it.hasNext()) {
            return g44.a;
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
