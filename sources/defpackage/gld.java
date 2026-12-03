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
                jpb jpbVar = cmdVar.e;
                i07 i07Var = (i07) jpbVar.c;
                if (i07Var == null) {
                    i07Var = i07.d((Context) jpbVar.b);
                    jpbVar.c = i07Var;
                }
                i07Var.h(cmdVar);
                return;
            default:
                cmdVar.n();
                return;
        }
    }
}
