package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class pof implements Runnable {
    public final qof a;

    public pof(qof qofVar) {
        this.a = qofVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        qof qofVar = this.a;
        WeakHashMap weakHashMap = qofVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new rf((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            qofVar.a();
        } else {
            qofVar.d.postDelayed(this, 250L);
        }
    }
}
