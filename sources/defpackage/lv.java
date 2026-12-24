package defpackage;

import android.view.View;
public final class lv implements Runnable {
    public final byte a = 0;
    public final ay b;
    public final View c;

    public lv(ay ayVar, View view) {
        this.b = ayVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        ay ayVar = this.b;
        switch (b) {
            case 0:
                view.post(new lv(ayVar, view));
                return;
            default:
                ayVar.M.clear();
                ayVar.O.set(null);
                view.invalidate();
                return;
        }
    }

    public lv(View view, ay ayVar) {
        this.c = view;
        this.b = ayVar;
    }
}
