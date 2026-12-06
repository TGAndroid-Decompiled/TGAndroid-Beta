package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class pu4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public pu4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((ru4) view).e.incrementAndGet();
                return;
            default:
                yo4 yo4Var = (yo4) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((qf9) yo4Var.b).iterator();
                    while (it.hasNext()) {
                        ((k25) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    yo4Var.forceLayout();
                }
        }
    }
}
