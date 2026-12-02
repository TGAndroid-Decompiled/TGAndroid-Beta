package defpackage;

import android.content.Context;
public final class hld implements Runnable {
    public final byte a;
    public final dmd b;

    public hld(dmd dmdVar, byte b) {
        this.a = b;
        this.b = dmdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dmd dmdVar = this.b;
        switch (b) {
            case 0:
                jpb jpbVar = dmdVar.e;
                i07 i07Var = (i07) jpbVar.c;
                if (i07Var == null) {
                    i07Var = i07.d((Context) jpbVar.b);
                    jpbVar.c = i07Var;
                }
                i07Var.h(dmdVar);
                return;
            default:
                dmdVar.n();
                return;
        }
    }
}
