package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class fr4 implements jg0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (hr4.k) {
            ArrayList arrayList = new ArrayList(hr4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hr4 hr4Var = (hr4) obj;
                if (hr4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = hr4Var.i.iterator();
                    while (it.hasNext()) {
                        hr4 hr4Var2 = ((er4) it.next()).a;
                        if (!z) {
                            ((ch3) hr4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
