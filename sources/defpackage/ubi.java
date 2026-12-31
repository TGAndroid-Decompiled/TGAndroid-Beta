package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public abstract class ubi {
    public static ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(b(((Integer) obj).intValue()));
        }
        return arrayList2;
    }

    public static wnc b(long j) {
        ?? tLObject = new TLObject();
        tLObject.user_id = j;
        return tLObject;
    }
}
