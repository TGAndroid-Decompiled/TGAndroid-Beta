package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class mvc implements Runnable {
    public final nvc a;

    public mvc(nvc nvcVar) {
        this.a = nvcVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        nvc nvcVar = this.a;
        WeakHashMap weakHashMap = nvcVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new hh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            nvcVar.a();
        } else {
            nvcVar.d.postDelayed(this, 250L);
        }
    }
}
