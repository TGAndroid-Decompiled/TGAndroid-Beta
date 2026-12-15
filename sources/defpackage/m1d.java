package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class m1d implements Runnable {
    public final n1d a;

    public m1d(n1d n1dVar) {
        this.a = n1dVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        n1d n1dVar = this.a;
        WeakHashMap weakHashMap = n1dVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            n1dVar.a();
        } else {
            n1dVar.d.postDelayed(this, 250L);
        }
    }
}
