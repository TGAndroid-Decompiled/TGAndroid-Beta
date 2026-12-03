package defpackage;

import android.content.Context;
public final class gld implements Runnable {
    public final byte a;
    public final cmd b;

    public gld(cmd cmdVar, byte b) {
        this.a = b;
        this.b = cmdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cmd cmdVar = this.b;
        switch (b) {
            case 0:
                ipb ipbVar = cmdVar.e;
                h07 h07Var = (h07) ipbVar.c;
                if (h07Var == null) {
                    h07Var = h07.d((Context) ipbVar.b);
                    ipbVar.c = h07Var;
                }
                h07Var.h(cmdVar);
                return;
            default:
                cmdVar.n();
                return;
        }
    }
}
