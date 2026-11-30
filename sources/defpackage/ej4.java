package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class ej4 implements pd0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (gj4.k) {
            ArrayList arrayList = new ArrayList(gj4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                gj4 gj4Var = (gj4) obj;
                if (gj4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = gj4Var.i.iterator();
                    while (it.hasNext()) {
                        gj4 gj4Var2 = ((dj4) it.next()).a;
                        if (!z) {
                            ((qb3) gj4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
