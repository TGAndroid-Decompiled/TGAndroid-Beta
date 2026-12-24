package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class g5d implements Runnable {
    public final h5d a;

    public g5d(h5d h5dVar) {
        this.a = h5dVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        h5d h5dVar = this.a;
        WeakHashMap weakHashMap = h5dVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            h5dVar.a();
        } else {
            h5dVar.d.postDelayed(this, 250L);
        }
    }
}
