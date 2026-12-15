package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class lv4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public lv4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((nv4) view).e.incrementAndGet();
                return;
            default:
                ls1 ls1Var = (ls1) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((th9) ls1Var.b).iterator();
                    while (it.hasNext()) {
                        ((g45) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    ls1Var.forceLayout();
                }
        }
    }
}
