package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class qwc implements Runnable {
    public final rwc a;

    public qwc(rwc rwcVar) {
        this.a = rwcVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        rwc rwcVar = this.a;
        WeakHashMap weakHashMap = rwcVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new gh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            rwcVar.a();
        } else {
            rwcVar.d.postDelayed(this, 250L);
        }
    }
}
