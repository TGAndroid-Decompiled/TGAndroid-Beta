package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class sbd implements Runnable {
    public final byte a;
    public final tbd b;

    public sbd(tbd tbdVar, byte b) {
        this.a = b;
        this.b = tbdVar;
    }

    @Override
    public final void run() {
        kbd a;
        byte b = this.a;
        tbd tbdVar = this.b;
        switch (b) {
            case 0:
                if (tbdVar.w != 0) {
                    tbdVar.i(false);
                    return;
                }
                return;
            default:
                int i = tbdVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    tbdVar.H = i2;
                    if (i2 == 0) {
                        if (tbdVar.I) {
                            a = tbdVar.r;
                        } else {
                            View view = tbdVar.F;
                            RectF rectF = iad.e;
                            WeakHashMap weakHashMap = qpc.a;
                            a = iad.a(jpc.a(view), view, view.getRootView());
                        }
                        tbdVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
