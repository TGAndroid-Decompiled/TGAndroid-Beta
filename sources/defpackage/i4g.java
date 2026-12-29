package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class i4g implements Runnable {
    public final byte a;
    public final j4g b;

    public i4g(j4g j4gVar, byte b) {
        this.a = b;
        this.b = j4gVar;
    }

    @Override
    public final void run() {
        b4g a;
        byte b = this.a;
        j4g j4gVar = this.b;
        switch (b) {
            case 0:
                if (j4gVar.w != 0) {
                    j4gVar.i(false);
                    return;
                }
                return;
            default:
                int i = j4gVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    j4gVar.K = i2;
                    if (i2 == 0) {
                        if (j4gVar.L) {
                            a = j4gVar.r;
                        } else {
                            View view = j4gVar.I;
                            RectF rectF = y2g.e;
                            WeakHashMap weakHashMap = cif.a;
                            a = y2g.a(vhf.a(view), view, view.getRootView());
                        }
                        j4gVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
