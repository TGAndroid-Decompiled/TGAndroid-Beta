package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class dr4 implements jg0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (fr4.k) {
            ArrayList arrayList = new ArrayList(fr4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fr4 fr4Var = (fr4) obj;
                if (fr4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = fr4Var.i.iterator();
                    while (it.hasNext()) {
                        fr4 fr4Var2 = ((cr4) it.next()).a;
                        if (!z) {
                            ((ah3) fr4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
