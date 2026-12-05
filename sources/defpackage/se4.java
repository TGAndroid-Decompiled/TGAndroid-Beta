package defpackage;

import java.util.ArrayList;
public final class se4 implements Runnable {
    public final byte a;
    public final ze4 b;

    public se4(ze4 ze4Var, byte b) {
        this.a = b;
        this.b = ze4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze4 ze4Var = this.b;
        switch (b) {
            case 0:
                bf4[] bf4VarArr = ze4Var.c;
                bf4[] bf4VarArr2 = ze4Var.b;
                for (int i = 0; i < bf4VarArr2.length; i++) {
                    if (((ArrayList) bf4VarArr2[i].d).size() > 0 || ((ArrayList) bf4VarArr[i].d).size() > 0) {
                        ef4.b("download queue: dc" + (i + 1) + " account=" + ze4Var.currentAccount + " small_operations=" + ((ArrayList) bf4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) bf4VarArr[i].d).size());
                    }
                }
                if (e21.a) {
                    ze4.K.a(ze4Var.I);
                    ze4.K.c(ze4Var.I, 10000L);
                    return;
                }
                return;
            default:
                ze4Var.getNotificationCenter().k(310, new Object[0]);
                return;
        }
    }
}
