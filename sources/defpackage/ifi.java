package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class ifi {
    public static gci a;

    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tdg tdgVar = (tdg) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", tdgVar.a);
            bundle.putLong("event_timestamp", tdgVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static synchronized nei b(sdi sdiVar) {
        nei neiVar;
        synchronized (ifi.class) {
            gci gciVar = a;
            if (gciVar == null) {
                gciVar = new gci((byte) 1);
                a = gciVar;
            }
            neiVar = (nei) gciVar.c(sdiVar);
        }
        return neiVar;
    }
}
