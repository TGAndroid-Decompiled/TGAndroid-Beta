package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class j9f {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            iad iadVar = (iad) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", iadVar.a);
            bundle.putLong("event_timestamp", iadVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
