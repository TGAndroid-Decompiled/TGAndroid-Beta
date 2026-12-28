package defpackage;

import android.content.Context;
public final class ecg implements Runnable {
    public final byte a;
    public final adg b;

    public ecg(adg adgVar, byte b) {
        this.a = b;
        this.b = adgVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        adg adgVar = this.b;
        switch (b) {
            case 0:
                ck9 ck9Var = adgVar.e;
                q27 q27Var = (q27) ck9Var.c;
                if (q27Var == null) {
                    q27Var = q27.d((Context) ck9Var.b);
                    ck9Var.c = q27Var;
                }
                q27Var.h(adgVar);
                return;
            default:
                adgVar.n();
                return;
        }
    }
}
