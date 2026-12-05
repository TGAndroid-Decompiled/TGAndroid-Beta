package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class lu4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public lu4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((nu4) view).e.incrementAndGet();
                return;
            default:
                xo4 xo4Var = (xo4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((gf9) xo4Var.b).iterator();
                    while (it.hasNext()) {
                        ((e25) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    xo4Var.forceLayout();
                }
        }
    }
}
