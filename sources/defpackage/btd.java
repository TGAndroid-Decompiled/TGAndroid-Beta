package defpackage;

import android.content.Context;
public final class btd implements Runnable {
    public final byte a;
    public final xtd b;

    public btd(xtd xtdVar, byte b) {
        this.a = b;
        this.b = xtdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xtd xtdVar = this.b;
        switch (b) {
            case 0:
                awb awbVar = xtdVar.e;
                u37 u37Var = (u37) awbVar.c;
                if (u37Var == null) {
                    u37Var = u37.d((Context) awbVar.b);
                    awbVar.c = u37Var;
                }
                u37Var.h(xtdVar);
                return;
            default:
                xtdVar.n();
                return;
        }
    }
}
