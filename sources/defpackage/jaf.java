package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class jaf {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hbd hbdVar = (hbd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", hbdVar.a);
            bundle.putLong("event_timestamp", hbdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
