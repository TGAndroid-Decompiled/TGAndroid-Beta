package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class uu4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public uu4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((wu4) view).e.incrementAndGet();
                return;
            default:
                ep4 ep4Var = (ep4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((ug9) ep4Var.b).iterator();
                    while (it.hasNext()) {
                        ((p35) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    ep4Var.forceLayout();
                }
        }
    }
}
