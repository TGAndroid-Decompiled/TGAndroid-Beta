package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class j0g implements Runnable {
    public final k0g a;

    public j0g(k0g k0gVar) {
        this.a = k0gVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        k0g k0gVar = this.a;
        WeakHashMap weakHashMap = k0gVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new uf((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            k0gVar.a();
        } else {
            k0gVar.d.postDelayed(this, 250L);
        }
    }
}
