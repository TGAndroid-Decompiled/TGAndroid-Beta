package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class daf implements Runnable {
    public final byte a;
    public final eaf b;

    public daf(eaf eafVar, byte b) {
        this.a = b;
        this.b = eafVar;
    }

    @Override
    public final void run() {
        w9f a;
        byte b = this.a;
        eaf eafVar = this.b;
        switch (b) {
            case 0:
                if (eafVar.w != 0) {
                    eafVar.i(false);
                    return;
                }
                return;
            default:
                int i = eafVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    eafVar.K = i2;
                    if (i2 == 0) {
                        if (eafVar.L) {
                            a = eafVar.r;
                        } else {
                            View view = eafVar.I;
                            RectF rectF = u8f.e;
                            WeakHashMap weakHashMap = sne.a;
                            a = u8f.a(lne.a(view), view, view.getRootView());
                        }
                        eafVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
