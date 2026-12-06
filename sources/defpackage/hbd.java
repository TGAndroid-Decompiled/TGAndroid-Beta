package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class hbd implements Runnable {
    public final byte a;
    public final ibd b;

    public hbd(ibd ibdVar, byte b) {
        this.a = b;
        this.b = ibdVar;
    }

    @Override
    public final void run() {
        zad a;
        byte b = this.a;
        ibd ibdVar = this.b;
        switch (b) {
            case 0:
                if (ibdVar.w != 0) {
                    ibdVar.i(false);
                    return;
                }
                return;
            default:
                int i = ibdVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    ibdVar.H = i2;
                    if (i2 == 0) {
                        if (ibdVar.I) {
                            a = ibdVar.r;
                        } else {
                            View view = ibdVar.F;
                            RectF rectF = x9d.e;
                            WeakHashMap weakHashMap = gpc.a;
                            a = x9d.a(zoc.a(view), view, view.getRootView());
                        }
                        ibdVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
