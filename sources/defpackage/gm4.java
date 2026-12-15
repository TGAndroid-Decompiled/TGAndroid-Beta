package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class gm4 implements ye0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (im4.k) {
            ArrayList arrayList = new ArrayList(im4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                im4 im4Var = (im4) obj;
                if (im4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = im4Var.i.iterator();
                    while (it.hasNext()) {
                        im4 im4Var2 = ((fm4) it.next()).a;
                        if (!z) {
                            ((de3) im4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
