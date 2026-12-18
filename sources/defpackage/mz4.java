package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class mz4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public mz4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((oz4) view).e.incrementAndGet();
                return;
            default:
                dt1 dt1Var = (dt1) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((oo9) dt1Var.b).iterator();
                    while (it.hasNext()) {
                        ((t85) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    dt1Var.forceLayout();
                }
        }
    }
}
