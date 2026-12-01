package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class mwc implements Runnable {
    public final nwc a;

    public mwc(nwc nwcVar) {
        this.a = nwcVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        nwc nwcVar = this.a;
        WeakHashMap weakHashMap = nwcVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new gh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            nwcVar.a();
        } else {
            nwcVar.d.postDelayed(this, 250L);
        }
    }
}
