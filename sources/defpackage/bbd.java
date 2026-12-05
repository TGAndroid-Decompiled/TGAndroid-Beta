package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class bbd implements Runnable {
    public final byte a;
    public final cbd b;

    public bbd(cbd cbdVar, byte b) {
        this.a = b;
        this.b = cbdVar;
    }

    @Override
    public final void run() {
        tad a;
        byte b = this.a;
        cbd cbdVar = this.b;
        switch (b) {
            case 0:
                if (cbdVar.w != 0) {
                    cbdVar.i(false);
                    return;
                }
                return;
            default:
                int i = cbdVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    cbdVar.H = i2;
                    if (i2 == 0) {
                        if (cbdVar.I) {
                            a = cbdVar.r;
                        } else {
                            View view = cbdVar.F;
                            RectF rectF = r9d.e;
                            WeakHashMap weakHashMap = zoc.a;
                            a = r9d.a(soc.a(view), view, view.getRootView());
                        }
                        cbdVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
