package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class r5d implements Runnable {
    public final byte a;
    public final s5d b;

    public r5d(s5d s5dVar, byte b) {
        this.a = b;
        this.b = s5dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s5d s5dVar = this.b;
        switch (b) {
            case 0:
                if (s5dVar.w != 0) {
                    s5dVar.i(false);
                    return;
                }
                return;
            default:
                int i = s5dVar.H - 1;
                s5dVar.H = i;
                if (i == 0) {
                    View view = s5dVar.F;
                    RectF rectF = g4d.e;
                    WeakHashMap weakHashMap = zjc.a;
                    s5dVar.k(g4d.a(sjc.a(view), view, view.getRootView()), false);
                    return;
                }
                return;
        }
    }
}
