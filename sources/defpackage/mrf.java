package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class mrf {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            krd krdVar = (krd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", krdVar.a);
            bundle.putLong("event_timestamp", krdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
