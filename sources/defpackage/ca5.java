package defpackage;

import org.telegram.ui.Wallet.c;
public final class ca5 implements ss7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ca5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                z95 z95Var = (z95) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= z95Var.c) {
                    runnableArr[0].run();
                    return;
                }
                return;
            default:
                ws7 ws7Var = (ws7) obj3;
                ss7[] ss7VarArr = (ss7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((h85) obj4).d() != null) {
                    ws7Var.n(ss7VarArr[0], 262);
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
