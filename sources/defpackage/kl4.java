package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class kl4 implements ne0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (ml4.k) {
            ArrayList arrayList = new ArrayList(ml4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ml4 ml4Var = (ml4) obj;
                if (ml4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = ml4Var.i.iterator();
                    while (it.hasNext()) {
                        ml4 ml4Var2 = ((jl4) it.next()).a;
                        if (!z) {
                            ((gd3) ml4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
