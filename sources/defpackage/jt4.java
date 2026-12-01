package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class jt4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public jt4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((lt4) view).e.incrementAndGet();
                return;
            default:
                vn4 vn4Var = (vn4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((kd9) vn4Var.b).iterator();
                    while (it.hasNext()) {
                        ((b15) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    vn4Var.forceLayout();
                }
        }
    }
}
