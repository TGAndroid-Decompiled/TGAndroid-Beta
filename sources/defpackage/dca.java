package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class dca extends fca {
    public static List a(vba vbaVar) {
        vbaVar.getClass();
        Iterator it = vbaVar.iterator();
        if (!it.hasNext()) {
            return f44.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return am2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
