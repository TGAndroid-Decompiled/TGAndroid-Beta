package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class m9d implements Runnable {
    public final byte a;
    public final n9d b;

    public m9d(n9d n9dVar, byte b) {
        this.a = b;
        this.b = n9dVar;
    }

    @Override
    public final void run() {
        d9d a;
        byte b = this.a;
        n9d n9dVar = this.b;
        switch (b) {
            case 0:
                if (n9dVar.w != 0) {
                    n9dVar.i(false);
                    return;
                }
                return;
            default:
                int i = n9dVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    n9dVar.H = i2;
                    if (i2 == 0) {
                        if (n9dVar.I) {
                            a = n9dVar.r;
                        } else {
                            View view = n9dVar.F;
                            RectF rectF = b8d.e;
                            WeakHashMap weakHashMap = knc.a;
                            a = b8d.a(dnc.a(view), view, view.getRootView());
                        }
                        n9dVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
