package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class mxc implements Runnable {
    public final nxc a;

    public mxc(nxc nxcVar) {
        this.a = nxcVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        nxc nxcVar = this.a;
        WeakHashMap weakHashMap = nxcVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new oh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            nxcVar.a();
        } else {
            nxcVar.d.postDelayed(this, 250L);
        }
    }
}
