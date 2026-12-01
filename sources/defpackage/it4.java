package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class it4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public it4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((kt4) view).e.incrementAndGet();
                return;
            default:
                un4 un4Var = (un4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((hd9) un4Var.b).iterator();
                    while (it.hasNext()) {
                        ((a15) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    un4Var.forceLayout();
                }
        }
    }
}
