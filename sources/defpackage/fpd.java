package defpackage;

import android.content.Context;
public final class fpd implements Runnable {
    public final byte a;
    public final bqd b;

    public fpd(bqd bqdVar, byte b) {
        this.a = b;
        this.b = bqdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bqd bqdVar = this.b;
        switch (b) {
            case 0:
                jgc jgcVar = bqdVar.e;
                l27 l27Var = (l27) jgcVar.c;
                if (l27Var == null) {
                    l27Var = l27.d((Context) jgcVar.b);
                    jgcVar.c = l27Var;
                }
                l27Var.h(bqdVar);
                return;
            default:
                bqdVar.n();
                return;
        }
    }
}
