package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class bm4 implements ye0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (dm4.k) {
            ArrayList arrayList = new ArrayList(dm4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dm4 dm4Var = (dm4) obj;
                if (dm4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = dm4Var.i.iterator();
                    while (it.hasNext()) {
                        dm4 dm4Var2 = ((am4) it.next()).a;
                        if (!z) {
                            ((xd3) dm4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
