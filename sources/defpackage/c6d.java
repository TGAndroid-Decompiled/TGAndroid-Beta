package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class c6d implements Runnable {
    public final byte a;
    public final d6d b;

    public c6d(d6d d6dVar, byte b) {
        this.a = b;
        this.b = d6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d6d d6dVar = this.b;
        switch (b) {
            case 0:
                if (d6dVar.w != 0) {
                    d6dVar.i(false);
                    return;
                }
                return;
            default:
                int i = d6dVar.H - 1;
                d6dVar.H = i;
                if (i == 0) {
                    View view = d6dVar.F;
                    RectF rectF = r4d.e;
                    WeakHashMap weakHashMap = lkc.a;
                    d6dVar.k(r4d.a(ekc.a(view), view, view.getRootView()), false);
                    return;
                }
                return;
        }
    }
}
