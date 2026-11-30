package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class j7d implements Runnable {
    public final byte a;
    public final k7d b;

    public j7d(k7d k7dVar, byte b) {
        this.a = b;
        this.b = k7dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k7d k7dVar = this.b;
        switch (b) {
            case 0:
                if (k7dVar.w != 0) {
                    k7dVar.i(false);
                    return;
                }
                return;
            default:
                int i = k7dVar.H - 1;
                k7dVar.H = i;
                if (i == 0) {
                    View view = k7dVar.F;
                    RectF rectF = y5d.e;
                    WeakHashMap weakHashMap = hlc.a;
                    k7dVar.k(y5d.a(alc.a(view), view, view.getRootView()), false);
                    return;
                }
                return;
        }
    }
}
