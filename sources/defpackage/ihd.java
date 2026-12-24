package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class ihd implements Runnable {
    public final byte a;
    public final jhd b;

    public ihd(jhd jhdVar, byte b) {
        this.a = b;
        this.b = jhdVar;
    }

    @Override
    public final void run() {
        bhd a;
        byte b = this.a;
        jhd jhdVar = this.b;
        switch (b) {
            case 0:
                if (jhdVar.w != 0) {
                    jhdVar.i(false);
                    return;
                }
                return;
            default:
                int i = jhdVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    jhdVar.H = i2;
                    if (i2 == 0) {
                        if (jhdVar.I) {
                            a = jhdVar.r;
                        } else {
                            View view = jhdVar.F;
                            RectF rectF = yfd.e;
                            WeakHashMap weakHashMap = cvc.a;
                            a = yfd.a(vuc.a(view), view, view.getRootView());
                        }
                        jhdVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
