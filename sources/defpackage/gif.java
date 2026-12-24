package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class gif {
    public static zhf a;

    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            djd djdVar = (djd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", djdVar.a);
            bundle.putLong("event_timestamp", djdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static synchronized vgf b(jff jffVar) {
        vgf vgfVar;
        synchronized (gif.class) {
            zhf zhfVar = a;
            if (zhfVar == null) {
                zhfVar = new zhf((byte) 0);
                a = zhfVar;
            }
            vgfVar = (vgf) zhfVar.c(jffVar);
        }
        return vgfVar;
    }
}
