package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class ms4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public ms4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((os4) view).e.incrementAndGet();
                return;
            default:
                xm4 xm4Var = (xm4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((gc9) xm4Var.b).iterator();
                    while (it.hasNext()) {
                        ((e05) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    xm4Var.forceLayout();
                }
        }
    }
}
