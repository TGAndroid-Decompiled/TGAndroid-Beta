package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class qv4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public qv4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((sv4) view).e.incrementAndGet();
                return;
            default:
                es1 es1Var = (es1) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((oj9) es1Var.b).iterator();
                    while (it.hasNext()) {
                        ((p45) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    es1Var.forceLayout();
                }
        }
    }
}
