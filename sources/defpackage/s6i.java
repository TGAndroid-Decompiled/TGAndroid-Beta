package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class s6i {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d6g d6gVar = (d6g) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", d6gVar.a);
            bundle.putLong("event_timestamp", d6gVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
