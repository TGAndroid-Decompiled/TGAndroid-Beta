package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class pwc implements Runnable {
    public final qwc a;

    public pwc(qwc qwcVar) {
        this.a = qwcVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        qwc qwcVar = this.a;
        WeakHashMap weakHashMap = qwcVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new gh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            qwcVar.a();
        } else {
            qwcVar.d.postDelayed(this, 250L);
        }
    }
}
