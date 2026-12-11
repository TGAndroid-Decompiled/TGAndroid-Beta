package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class uzc implements Runnable {
    public final vzc a;

    public uzc(vzc vzcVar) {
        this.a = vzcVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        vzc vzcVar = this.a;
        WeakHashMap weakHashMap = vzcVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new ai((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            vzcVar.a();
        } else {
            vzcVar.d.postDelayed(this, 250L);
        }
    }
}
