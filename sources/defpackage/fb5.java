package defpackage;

import org.telegram.ui.Wallet.c;
public final class fb5 implements kv7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                bb5 bb5Var = (bb5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.A() >= bb5Var.c) {
                    runnableArr[0].run();
                    return;
                }
                return;
            default:
                ov7 ov7Var = (ov7) obj3;
                kv7[] kv7VarArr = (kv7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((j95) obj4).b() != null) {
                    ov7Var.n(kv7VarArr[0], 258);
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
