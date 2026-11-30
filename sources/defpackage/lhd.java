package defpackage;

import android.content.Context;
public final class lhd implements Runnable {
    public final byte a;
    public final hid b;

    public lhd(hid hidVar, byte b) {
        this.a = b;
        this.b = hidVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hid hidVar = this.b;
        switch (b) {
            case 0:
                z9b z9bVar = hidVar.e;
                px6 px6Var = (px6) z9bVar.c;
                if (px6Var == null) {
                    px6Var = px6.d((Context) z9bVar.b);
                    z9bVar.c = px6Var;
                }
                px6Var.h(hidVar);
                return;
            default:
                hidVar.n();
                return;
        }
    }
}
