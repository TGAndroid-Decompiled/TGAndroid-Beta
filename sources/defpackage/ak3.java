package defpackage;

import android.view.View;
public final class ak3 {
    public final byte a;
    public final bk3 b;
    public final View c;

    public ak3(bk3 bk3Var, View view, byte b) {
        this.a = b;
        this.b = bk3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        bk3 bk3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof ii3) {
                    bk3Var.S0.I0.i((ii3) view, false);
                    if (z) {
                        pm.i3(new ud((byte) 27), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof ii3) {
                    bk3Var.S0.I0.i((ii3) view, false);
                    if (z) {
                        pm.i3(new ud((byte) 27), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
