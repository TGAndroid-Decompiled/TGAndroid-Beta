package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class mw4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public mw4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((ow4) view).e.incrementAndGet();
                return;
            default:
                zc zcVar = (zc) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((oi9) zcVar.c).iterator();
                    while (it.hasNext()) {
                        ((v55) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    zcVar.forceLayout();
                }
        }
    }
}
