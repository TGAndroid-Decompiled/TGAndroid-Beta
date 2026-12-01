package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class n8d implements Runnable {
    public final byte a;
    public final o8d b;

    public n8d(o8d o8dVar, byte b) {
        this.a = b;
        this.b = o8dVar;
    }

    @Override
    public final void run() {
        e8d a;
        byte b = this.a;
        o8d o8dVar = this.b;
        switch (b) {
            case 0:
                if (o8dVar.w != 0) {
                    o8dVar.i(false);
                    return;
                }
                return;
            default:
                int i = o8dVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    o8dVar.H = i2;
                    if (i2 == 0) {
                        if (o8dVar.I) {
                            a = o8dVar.r;
                        } else {
                            View view = o8dVar.F;
                            RectF rectF = c7d.e;
                            WeakHashMap weakHashMap = lmc.a;
                            a = c7d.a(emc.a(view), view, view.getRootView());
                        }
                        o8dVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
