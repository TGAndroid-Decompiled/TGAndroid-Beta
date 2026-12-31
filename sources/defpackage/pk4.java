package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class pk4 implements hf0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (rk4.k) {
            ArrayList arrayList = new ArrayList(rk4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                rk4 rk4Var = (rk4) obj;
                if (rk4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = rk4Var.i.iterator();
                    while (it.hasNext()) {
                        rk4 rk4Var2 = ((ok4) it.next()).a;
                        if (!z) {
                            ((jc3) rk4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
