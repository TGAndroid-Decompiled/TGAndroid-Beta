package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public abstract class qbi {
    public static ylc a(urc urcVar) {
        ?? tLObject = new TLObject();
        tLObject.text = urcVar;
        tLObject.credit = new urc();
        return tLObject;
    }

    public static ArrayList b(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) instanceof ukc) {
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                c(arrayList, arrayList2);
                return arrayList2;
            }
        }
        return arrayList;
    }

    public static void c(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                wjc wjcVar = (wjc) arrayList.get(i);
                if (wjcVar instanceof ukc) {
                    c(((ukc) wjcVar).blocks, arrayList2);
                } else if (wjcVar != null) {
                    arrayList2.add(wjcVar);
                }
            }
        }
    }
}
