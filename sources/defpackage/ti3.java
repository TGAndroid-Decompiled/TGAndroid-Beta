package defpackage;

import android.view.View;
public final class ti3 {
    public final byte a;
    public final ui3 b;
    public final View c;

    public ti3(ui3 ui3Var, View view, byte b) {
        this.a = b;
        this.b = ui3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        ui3 ui3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof ah3) {
                    ui3Var.P0.F0.i((ah3) view, false);
                    if (z) {
                        hl.e3(new kc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof ah3) {
                    ui3Var.P0.F0.i((ah3) view, false);
                    if (z) {
                        hl.e3(new kc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
