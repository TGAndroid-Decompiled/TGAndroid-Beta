package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class em4 implements ye0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (gm4.k) {
            ArrayList arrayList = new ArrayList(gm4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                gm4 gm4Var = (gm4) obj;
                if (gm4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = gm4Var.i.iterator();
                    while (it.hasNext()) {
                        gm4 gm4Var2 = ((dm4) it.next()).a;
                        if (!z) {
                            ((de3) gm4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
