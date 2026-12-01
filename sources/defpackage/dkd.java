package defpackage;

import android.content.Context;
public final class dkd implements Runnable {
    public final byte a;
    public final zkd b;

    public dkd(zkd zkdVar, byte b) {
        this.a = b;
        this.b = zkdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zkd zkdVar = this.b;
        switch (b) {
            case 0:
                thb thbVar = zkdVar.e;
                oz6 oz6Var = (oz6) thbVar.c;
                if (oz6Var == null) {
                    oz6Var = oz6.d((Context) thbVar.b);
                    thbVar.c = oz6Var;
                }
                oz6Var.h(zkdVar);
                return;
            default:
                zkdVar.n();
                return;
        }
    }
}
