package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class ldd implements Runnable {
    public final byte a;
    public final mdd b;

    public ldd(mdd mddVar, byte b) {
        this.a = b;
        this.b = mddVar;
    }

    @Override
    public final void run() {
        edd a;
        byte b = this.a;
        mdd mddVar = this.b;
        switch (b) {
            case 0:
                if (mddVar.w != 0) {
                    mddVar.i(false);
                    return;
                }
                return;
            default:
                int i = mddVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    mddVar.H = i2;
                    if (i2 == 0) {
                        if (mddVar.I) {
                            a = mddVar.r;
                        } else {
                            View view = mddVar.F;
                            RectF rectF = ccd.e;
                            WeakHashMap weakHashMap = jrc.a;
                            a = ccd.a(crc.a(view), view, view.getRootView());
                        }
                        mddVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
