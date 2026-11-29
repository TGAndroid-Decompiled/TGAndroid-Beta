package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class luc implements Runnable {
    public final muc a;

    public luc(muc mucVar) {
        this.a = mucVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        muc mucVar = this.a;
        WeakHashMap weakHashMap = mucVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new hi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            mucVar.a();
        } else {
            mucVar.d.postDelayed(this, 250L);
        }
    }
}
