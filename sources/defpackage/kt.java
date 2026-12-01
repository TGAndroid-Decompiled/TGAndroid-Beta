package defpackage;

import android.view.View;
public final class kt implements Runnable {
    public final byte a = 0;
    public final aw b;
    public final View c;

    public kt(aw awVar, View view) {
        this.b = awVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        aw awVar = this.b;
        switch (b) {
            case 0:
                view.post(new kt(awVar, view));
                return;
            default:
                awVar.J.clear();
                awVar.L.set(null);
                view.invalidate();
                return;
        }
    }

    public kt(View view, aw awVar) {
        this.c = view;
        this.b = awVar;
    }
}
