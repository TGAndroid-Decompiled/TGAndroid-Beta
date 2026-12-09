package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class acd implements Runnable {
    public final byte a;
    public final bcd b;

    public acd(bcd bcdVar, byte b) {
        this.a = b;
        this.b = bcdVar;
    }

    @Override
    public final void run() {
        sbd a;
        byte b = this.a;
        bcd bcdVar = this.b;
        switch (b) {
            case 0:
                if (bcdVar.w != 0) {
                    bcdVar.i(false);
                    return;
                }
                return;
            default:
                int i = bcdVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    bcdVar.H = i2;
                    if (i2 == 0) {
                        if (bcdVar.I) {
                            a = bcdVar.r;
                        } else {
                            View view = bcdVar.F;
                            RectF rectF = qad.e;
                            WeakHashMap weakHashMap = aqc.a;
                            a = qad.a(tpc.a(view), view, view.getRootView());
                        }
                        bcdVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
