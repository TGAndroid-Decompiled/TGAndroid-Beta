package defpackage;

import android.content.Context;
public final class rpd implements Runnable {
    public final byte a;
    public final nqd b;

    public rpd(nqd nqdVar, byte b) {
        this.a = b;
        this.b = nqdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nqd nqdVar = this.b;
        switch (b) {
            case 0:
                fza fzaVar = nqdVar.e;
                p27 p27Var = (p27) fzaVar.c;
                if (p27Var == null) {
                    p27Var = p27.d((Context) fzaVar.b);
                    fzaVar.c = p27Var;
                }
                p27Var.h(nqdVar);
                return;
            default:
                nqdVar.n();
                return;
        }
    }
}
