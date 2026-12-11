package defpackage;

import android.view.View;
public final class iu implements Runnable {
    public final byte a = 0;
    public final xw b;
    public final View c;

    public iu(xw xwVar, View view) {
        this.b = xwVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        xw xwVar = this.b;
        switch (b) {
            case 0:
                view.post(new iu(xwVar, view));
                return;
            default:
                xwVar.J.clear();
                xwVar.L.set(null);
                view.invalidate();
                return;
        }
    }

    public iu(View view, xw xwVar) {
        this.c = view;
        this.b = xwVar;
    }
}
