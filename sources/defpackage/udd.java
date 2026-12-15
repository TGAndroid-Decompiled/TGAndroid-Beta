package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class udd implements Runnable {
    public final byte a;
    public final vdd b;

    public udd(vdd vddVar, byte b) {
        this.a = b;
        this.b = vddVar;
    }

    @Override
    public final void run() {
        ndd a;
        byte b = this.a;
        vdd vddVar = this.b;
        switch (b) {
            case 0:
                if (vddVar.w != 0) {
                    vddVar.i(false);
                    return;
                }
                return;
            default:
                int i = vddVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    vddVar.H = i2;
                    if (i2 == 0) {
                        if (vddVar.I) {
                            a = vddVar.r;
                        } else {
                            View view = vddVar.F;
                            RectF rectF = lcd.e;
                            WeakHashMap weakHashMap = rrc.a;
                            a = lcd.a(krc.a(view), view, view.getRootView());
                        }
                        vddVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
