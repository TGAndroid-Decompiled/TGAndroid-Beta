package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class bcf {
    public static ubf a;

    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wcd wcdVar = (wcd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", wcdVar.a);
            bundle.putLong("event_timestamp", wcdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static synchronized qaf b(e9f e9fVar) {
        qaf qafVar;
        synchronized (bcf.class) {
            ubf ubfVar = a;
            if (ubfVar == null) {
                ubfVar = new ubf((byte) 0);
                a = ubfVar;
            }
            qafVar = (qaf) ubfVar.c(e9fVar);
        }
        return qafVar;
    }
}
