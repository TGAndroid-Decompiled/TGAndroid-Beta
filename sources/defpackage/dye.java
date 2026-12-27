package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class dye implements Runnable {
    public final eye a;

    public dye(eye eyeVar) {
        this.a = eyeVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        eye eyeVar = this.a;
        WeakHashMap weakHashMap = eyeVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new bj((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            eyeVar.a();
        } else {
            eyeVar.d.postDelayed(this, 250L);
        }
    }
}
