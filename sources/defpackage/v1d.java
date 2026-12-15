package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class v1d implements Runnable {
    public final w1d a;

    public v1d(w1d w1dVar) {
        this.a = w1dVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        w1d w1dVar = this.a;
        WeakHashMap weakHashMap = w1dVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            w1dVar.a();
        } else {
            w1dVar.d.postDelayed(this, 250L);
        }
    }
}
