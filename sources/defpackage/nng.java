package defpackage;

import android.content.Context;
public final class nng implements Runnable {
    public final byte a;
    public final jog b;

    public nng(jog jogVar, byte b) {
        this.a = b;
        this.b = jogVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jog jogVar = this.b;
        switch (b) {
            case 0:
                mqg mqgVar = jogVar.e;
                zz6 zz6Var = (zz6) mqgVar.b;
                if (zz6Var == null) {
                    zz6Var = zz6.d((Context) mqgVar.a);
                    mqgVar.b = zz6Var;
                }
                zz6Var.h(jogVar);
                return;
            default:
                jogVar.n();
                return;
        }
    }
}
