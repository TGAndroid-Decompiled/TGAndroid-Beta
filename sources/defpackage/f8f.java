package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class f8f {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f9d f9dVar = (f9d) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", f9dVar.a);
            bundle.putLong("event_timestamp", f9dVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
