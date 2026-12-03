package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class bu4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public bu4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((du4) view).e.incrementAndGet();
                return;
            default:
                no4 no4Var = (no4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((ae9) no4Var.b).iterator();
                    while (it.hasNext()) {
                        ((u15) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    no4Var.forceLayout();
                }
        }
    }
}
