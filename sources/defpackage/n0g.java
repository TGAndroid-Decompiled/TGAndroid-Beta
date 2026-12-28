package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class n0g implements Runnable {
    public final byte a;
    public final o0g b;

    public n0g(o0g o0gVar, byte b) {
        this.a = b;
        this.b = o0gVar;
    }

    @Override
    public final void run() {
        g0g a;
        byte b = this.a;
        o0g o0gVar = this.b;
        switch (b) {
            case 0:
                if (o0gVar.w != 0) {
                    o0gVar.i(false);
                    return;
                }
                return;
            default:
                int i = o0gVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    o0gVar.K = i2;
                    if (i2 == 0) {
                        if (o0gVar.L) {
                            a = o0gVar.r;
                        } else {
                            View view = o0gVar.I;
                            RectF rectF = ezf.e;
                            WeakHashMap weakHashMap = fef.a;
                            a = ezf.a(ydf.a(view), view, view.getRootView());
                        }
                        o0gVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
