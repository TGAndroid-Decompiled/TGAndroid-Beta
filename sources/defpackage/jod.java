package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class jod implements Runnable {
    public final byte a;
    public final kod b;

    public jod(kod kodVar, byte b) {
        this.a = b;
        this.b = kodVar;
    }

    @Override
    public final void run() {
        cod a;
        byte b = this.a;
        kod kodVar = this.b;
        switch (b) {
            case 0:
                if (kodVar.w != 0) {
                    kodVar.i(false);
                    return;
                }
                return;
            default:
                int i = kodVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    kodVar.K = i2;
                    if (i2 == 0) {
                        if (kodVar.L) {
                            a = kodVar.r;
                        } else {
                            View view = kodVar.I;
                            RectF rectF = and.e;
                            WeakHashMap weakHashMap = c2d.a;
                            a = and.a(v1d.a(view), view, view.getRootView());
                        }
                        kodVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
