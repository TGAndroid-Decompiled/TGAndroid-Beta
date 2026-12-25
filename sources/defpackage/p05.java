package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class p05 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public p05(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((r05) view).e.incrementAndGet();
                return;
            default:
                dd ddVar = (dd) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((hp9) ddVar.c).iterator();
                    while (it.hasNext()) {
                        ((aa5) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    ddVar.forceLayout();
                }
        }
    }
}
