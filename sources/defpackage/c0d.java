package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class c0d implements Runnable {
    public final d0d a;

    public c0d(d0d d0dVar) {
        this.a = d0dVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        d0d d0dVar = this.a;
        WeakHashMap weakHashMap = d0dVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            d0dVar.a();
        } else {
            d0dVar.d.postDelayed(this, 250L);
        }
    }
}
