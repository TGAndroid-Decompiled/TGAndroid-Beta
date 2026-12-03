package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class al4 implements ne0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (cl4.k) {
            ArrayList arrayList = new ArrayList(cl4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cl4 cl4Var = (cl4) obj;
                if (cl4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = cl4Var.i.iterator();
                    while (it.hasNext()) {
                        cl4 cl4Var2 = ((zk4) it.next()).a;
                        if (!z) {
                            ((hd3) cl4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
