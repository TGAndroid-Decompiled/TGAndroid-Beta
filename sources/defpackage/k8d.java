package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class k8d implements Runnable {
    public final byte a;
    public final l8d b;

    public k8d(l8d l8dVar, byte b) {
        this.a = b;
        this.b = l8dVar;
    }

    @Override
    public final void run() {
        b8d a;
        byte b = this.a;
        l8d l8dVar = this.b;
        switch (b) {
            case 0:
                if (l8dVar.w != 0) {
                    l8dVar.i(false);
                    return;
                }
                return;
            default:
                int i = l8dVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    l8dVar.H = i2;
                    if (i2 == 0) {
                        if (l8dVar.I) {
                            a = l8dVar.r;
                        } else {
                            View view = l8dVar.F;
                            RectF rectF = z6d.e;
                            WeakHashMap weakHashMap = imc.a;
                            a = z6d.a(bmc.a(view), view, view.getRootView());
                        }
                        l8dVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
