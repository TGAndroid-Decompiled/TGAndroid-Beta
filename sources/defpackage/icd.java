package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class icd implements Runnable {
    public final jcd a;

    public icd(jcd jcdVar) {
        this.a = jcdVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        jcd jcdVar = this.a;
        WeakHashMap weakHashMap = jcdVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new ci((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            jcdVar.a();
        } else {
            jcdVar.d.postDelayed(this, 250L);
        }
    }
}
