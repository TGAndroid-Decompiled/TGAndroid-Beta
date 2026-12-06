package defpackage;

import android.view.View;
public final class du implements Runnable {
    public final byte a = 0;
    public final tw b;
    public final View c;

    public du(tw twVar, View view) {
        this.b = twVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        tw twVar = this.b;
        switch (b) {
            case 0:
                view.post(new du(twVar, view));
                return;
            default:
                twVar.J.clear();
                twVar.L.set(null);
                view.invalidate();
                return;
        }
    }

    public du(View view, tw twVar) {
        this.c = view;
        this.b = twVar;
    }
}
