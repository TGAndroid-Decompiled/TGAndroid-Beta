package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class dzc implements Runnable {
    public final ezc a;

    public dzc(ezc ezcVar) {
        this.a = ezcVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ezc ezcVar = this.a;
        WeakHashMap weakHashMap = ezcVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new ph((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            ezcVar.a();
        } else {
            ezcVar.d.postDelayed(this, 250L);
        }
    }
}
