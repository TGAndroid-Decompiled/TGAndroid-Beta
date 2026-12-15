package defpackage;

import android.util.Log;
public final class ctd implements Runnable {
    public final byte a;
    public final qtd b;

    public ctd(qtd qtdVar, byte b) {
        this.a = b;
        this.b = qtdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qtd qtdVar = this.b;
        switch (b) {
            case 0:
                bl6 bl6Var = qtd.i;
                Log.i(bl6Var.a, bl6Var.d("transfer with type = %d has timed out", Integer.valueOf(qtdVar.e)));
                qtdVar.b(101);
                return;
            default:
                zz8 zz8Var = new zz8(qtdVar, (byte) 29);
                gja gjaVar = qtdVar.f;
                j7f.h(gjaVar);
                gjaVar.a(zz8Var);
                return;
        }
    }
}
