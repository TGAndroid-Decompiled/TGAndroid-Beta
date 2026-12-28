package defpackage;

import android.view.View;
public final class vu implements Runnable {
    public final byte a = 0;
    public final kx b;
    public final View c;

    public vu(kx kxVar, View view) {
        this.b = kxVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        kx kxVar = this.b;
        switch (b) {
            case 0:
                view.post(new vu(kxVar, view));
                return;
            default:
                kxVar.M.clear();
                kxVar.O.set(null);
                view.invalidate();
                return;
        }
    }

    public vu(View view, kx kxVar) {
        this.c = view;
        this.b = kxVar;
    }
}
