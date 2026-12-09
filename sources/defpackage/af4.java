package defpackage;

import java.util.ArrayList;
public final class af4 implements Runnable {
    public final byte a;
    public final hf4 b;

    public af4(hf4 hf4Var, byte b) {
        this.a = b;
        this.b = hf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hf4 hf4Var = this.b;
        switch (b) {
            case 0:
                jf4[] jf4VarArr = hf4Var.c;
                jf4[] jf4VarArr2 = hf4Var.b;
                for (int i = 0; i < jf4VarArr2.length; i++) {
                    if (((ArrayList) jf4VarArr2[i].d).size() > 0 || ((ArrayList) jf4VarArr[i].d).size() > 0) {
                        mf4.b("download queue: dc" + (i + 1) + " account=" + hf4Var.currentAccount + " small_operations=" + ((ArrayList) jf4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) jf4VarArr[i].d).size());
                    }
                }
                if (o21.a) {
                    hf4.K.a(hf4Var.I);
                    hf4.K.c(hf4Var.I, 10000L);
                    return;
                }
                return;
            default:
                hf4Var.getNotificationCenter().k(310, new Object[0]);
                return;
        }
    }
}
