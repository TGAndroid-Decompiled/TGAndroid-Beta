package defpackage;

import org.telegram.ui.Wallet.c;
public final class na5 implements nu7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public na5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                ka5 ka5Var = (ka5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.A() >= ka5Var.c) {
                    runnableArr[0].run();
                    return;
                }
                return;
            default:
                ru7 ru7Var = (ru7) obj3;
                nu7[] nu7VarArr = (nu7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((s85) obj4).b() != null) {
                    ru7Var.n(nu7VarArr[0], 258);
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
