package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class jsf implements Runnable {
    public final ksf a;

    public jsf(ksf ksfVar) {
        this.a = ksfVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ksf ksfVar = this.a;
        WeakHashMap weakHashMap = ksfVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new rf((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            ksfVar.a();
        } else {
            ksfVar.d.postDelayed(this, 250L);
        }
    }
}
