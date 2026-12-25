package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class ppd implements Runnable {
    public final byte a;
    public final qpd b;

    public ppd(qpd qpdVar, byte b) {
        this.a = b;
        this.b = qpdVar;
    }

    @Override
    public final void run() {
        ipd a;
        byte b = this.a;
        qpd qpdVar = this.b;
        switch (b) {
            case 0:
                if (qpdVar.w != 0) {
                    qpdVar.i(false);
                    return;
                }
                return;
            default:
                int i = qpdVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    qpdVar.K = i2;
                    if (i2 == 0) {
                        if (qpdVar.L) {
                            a = qpdVar.r;
                        } else {
                            View view = qpdVar.I;
                            RectF rectF = fod.e;
                            WeakHashMap weakHashMap = b3d.a;
                            a = fod.a(u2d.a(view), view, view.getRootView());
                        }
                        qpdVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
