package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class o8d implements Runnable {
    public final byte a;
    public final p8d b;

    public o8d(p8d p8dVar, byte b) {
        this.a = b;
        this.b = p8dVar;
    }

    @Override
    public final void run() {
        f8d a;
        byte b = this.a;
        p8d p8dVar = this.b;
        switch (b) {
            case 0:
                if (p8dVar.w != 0) {
                    p8dVar.i(false);
                    return;
                }
                return;
            default:
                int i = p8dVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    p8dVar.H = i2;
                    if (i2 == 0) {
                        if (p8dVar.I) {
                            a = p8dVar.r;
                        } else {
                            View view = p8dVar.F;
                            RectF rectF = d7d.e;
                            WeakHashMap weakHashMap = pmc.a;
                            a = d7d.a(imc.a(view), view, view.getRootView());
                        }
                        p8dVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
