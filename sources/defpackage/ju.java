package defpackage;

import android.view.View;
public final class ju implements Runnable {
    public final byte a = 0;
    public final yw b;
    public final View c;

    public ju(yw ywVar, View view) {
        this.b = ywVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        yw ywVar = this.b;
        switch (b) {
            case 0:
                view.post(new ju(ywVar, view));
                return;
            default:
                ywVar.J.clear();
                ywVar.L.set(null);
                view.invalidate();
                return;
        }
    }

    public ju(View view, yw ywVar) {
        this.c = view;
        this.b = ywVar;
    }
}
