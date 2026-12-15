package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class hm4 implements ye0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (jm4.k) {
            ArrayList arrayList = new ArrayList(jm4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                jm4 jm4Var = (jm4) obj;
                if (jm4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = jm4Var.i.iterator();
                    while (it.hasNext()) {
                        jm4 jm4Var2 = ((gm4) it.next()).a;
                        if (!z) {
                            ((de3) jm4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
