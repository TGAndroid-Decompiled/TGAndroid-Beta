package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class kj4 implements pd0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (mj4.k) {
            ArrayList arrayList = new ArrayList(mj4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mj4 mj4Var = (mj4) obj;
                if (mj4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = mj4Var.i.iterator();
                    while (it.hasNext()) {
                        mj4 mj4Var2 = ((jj4) it.next()).a;
                        if (!z) {
                            ((tb3) mj4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
