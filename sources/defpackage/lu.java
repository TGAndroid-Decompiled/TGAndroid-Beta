package defpackage;

import android.view.View;
public final class lu implements Runnable {
    public final byte a = 0;
    public final bx b;
    public final View c;

    public lu(bx bxVar, View view) {
        this.b = bxVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        bx bxVar = this.b;
        switch (b) {
            case 0:
                view.post(new lu(bxVar, view));
                return;
            default:
                bxVar.J.clear();
                bxVar.L.set(null);
                view.invalidate();
                return;
        }
    }

    public lu(View view, bx bxVar) {
        this.c = view;
        this.b = bxVar;
    }
}
