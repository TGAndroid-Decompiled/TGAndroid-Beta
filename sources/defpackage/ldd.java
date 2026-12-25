package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class ldd implements Runnable {
    public final mdd a;

    public ldd(mdd mddVar) {
        this.a = mddVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        mdd mddVar = this.a;
        WeakHashMap weakHashMap = mddVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new cj((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            mddVar.a();
        } else {
            mddVar.d.postDelayed(this, 250L);
        }
    }
}
