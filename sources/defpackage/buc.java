package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class buc implements Runnable {
    public final cuc a;

    public buc(cuc cucVar) {
        this.a = cucVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        cuc cucVar = this.a;
        WeakHashMap weakHashMap = cucVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new gh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            cucVar.a();
        } else {
            cucVar.d.postDelayed(this, 250L);
        }
    }
}
