package defpackage;

import org.telegram.ui.Wallet.c;
public final class dh5 implements r28 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dh5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                ah5 ah5Var = (ah5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= ah5Var.c) {
                    runnableArr[0].run();
                    return;
                }
                return;
            default:
                v28 v28Var = (v28) obj3;
                r28[] r28VarArr = (r28[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((hf5) obj4).d() != null) {
                    v28Var.n(r28VarArr[0], 262);
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
