package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class lxc implements Runnable {
    public final mxc a;

    public lxc(mxc mxcVar) {
        this.a = mxcVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        mxc mxcVar = this.a;
        WeakHashMap weakHashMap = mxcVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new oh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            mxcVar.a();
        } else {
            mxcVar.d.postDelayed(this, 250L);
        }
    }
}
