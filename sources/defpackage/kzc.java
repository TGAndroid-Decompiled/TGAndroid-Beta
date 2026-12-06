package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class kzc implements Runnable {
    public final lzc a;

    public kzc(lzc lzcVar) {
        this.a = lzcVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        lzc lzcVar = this.a;
        WeakHashMap weakHashMap = lzcVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new vh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            lzcVar.a();
        } else {
            lzcVar.d.postDelayed(this, 250L);
        }
    }
}
