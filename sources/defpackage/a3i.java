package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class a3i {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j2g j2gVar = (j2g) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", j2gVar.a);
            bundle.putLong("event_timestamp", j2gVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
