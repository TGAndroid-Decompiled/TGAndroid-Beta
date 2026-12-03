package defpackage;

import java.util.ArrayList;
public final class ie4 implements Runnable {
    public final byte a;
    public final pe4 b;

    public ie4(pe4 pe4Var, byte b) {
        this.a = b;
        this.b = pe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pe4 pe4Var = this.b;
        switch (b) {
            case 0:
                re4[] re4VarArr = pe4Var.c;
                re4[] re4VarArr2 = pe4Var.b;
                for (int i = 0; i < re4VarArr2.length; i++) {
                    if (((ArrayList) re4VarArr2[i].d).size() > 0 || ((ArrayList) re4VarArr[i].d).size() > 0) {
                        ue4.b("download queue: dc" + (i + 1) + " account=" + pe4Var.currentAccount + " small_operations=" + ((ArrayList) re4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) re4VarArr[i].d).size());
                    }
                }
                if (d21.a) {
                    pe4.K.a(pe4Var.I);
                    pe4.K.d(pe4Var.I, 10000L);
                    return;
                }
                return;
            default:
                pe4Var.getNotificationCenter().k(308, new Object[0]);
                return;
        }
    }
}
