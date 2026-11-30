package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class hs4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public hs4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((js4) view).e.incrementAndGet();
                return;
            default:
                sm4 sm4Var = (sm4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((za9) sm4Var.b).iterator();
                    while (it.hasNext()) {
                        ((jz4) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    sm4Var.forceLayout();
                }
        }
    }
}
