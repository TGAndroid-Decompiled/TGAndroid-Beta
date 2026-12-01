package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class g9f {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fad fadVar = (fad) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", fadVar.a);
            bundle.putLong("event_timestamp", fadVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
