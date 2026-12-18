package defpackage;

import android.view.View;
public final class lu implements Runnable {
    public final byte a = 0;
    public final ax b;
    public final View c;

    public lu(ax axVar, View view) {
        this.b = axVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        ax axVar = this.b;
        switch (b) {
            case 0:
                view.post(new lu(axVar, view));
                return;
            default:
                axVar.M.clear();
                axVar.O.set(null);
                view.invalidate();
                return;
        }
    }

    public lu(View view, ax axVar) {
        this.c = view;
        this.b = axVar;
    }
}
