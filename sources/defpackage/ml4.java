package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class ml4 implements se0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (ol4.k) {
            ArrayList arrayList = new ArrayList(ol4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ol4 ol4Var = (ol4) obj;
                if (ol4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = ol4Var.i.iterator();
                    while (it.hasNext()) {
                        ol4 ol4Var2 = ((ll4) it.next()).a;
                        if (!z) {
                            ((md3) ol4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
