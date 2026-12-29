package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class cn4 implements nf0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (en4.k) {
            ArrayList arrayList = new ArrayList(en4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                en4 en4Var = (en4) obj;
                if (en4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = en4Var.i.iterator();
                    while (it.hasNext()) {
                        en4 en4Var2 = ((bn4) it.next()).a;
                        if (!z) {
                            ((yd3) en4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
