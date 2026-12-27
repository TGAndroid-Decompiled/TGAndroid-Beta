package defpackage;

import android.view.View;
public final class jv implements Runnable {
    public final byte a = 0;
    public final yx b;
    public final View c;

    public jv(yx yxVar, View view) {
        this.b = yxVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        yx yxVar = this.b;
        switch (b) {
            case 0:
                view.post(new jv(yxVar, view));
                return;
            default:
                yxVar.M.clear();
                yxVar.O.set(null);
                view.invalidate();
                return;
        }
    }

    public jv(View view, yx yxVar) {
        this.c = view;
        this.b = yxVar;
    }
}
