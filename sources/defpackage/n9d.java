package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class n9d implements Runnable {
    public final byte a;
    public final o9d b;

    public n9d(o9d o9dVar, byte b) {
        this.a = b;
        this.b = o9dVar;
    }

    @Override
    public final void run() {
        e9d a;
        byte b = this.a;
        o9d o9dVar = this.b;
        switch (b) {
            case 0:
                if (o9dVar.w != 0) {
                    o9dVar.i(false);
                    return;
                }
                return;
            default:
                int i = o9dVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    o9dVar.H = i2;
                    if (i2 == 0) {
                        if (o9dVar.I) {
                            a = o9dVar.r;
                        } else {
                            View view = o9dVar.F;
                            RectF rectF = c8d.e;
                            WeakHashMap weakHashMap = knc.a;
                            a = c8d.a(dnc.a(view), view, view.getRootView());
                        }
                        o9dVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
