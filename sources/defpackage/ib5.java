package defpackage;

import org.telegram.ui.Wallet.c;
public final class ib5 implements ov7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ib5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                eb5 eb5Var = (eb5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.A() >= eb5Var.c) {
                    runnableArr[0].run();
                    return;
                }
                return;
            default:
                sv7 sv7Var = (sv7) obj3;
                ov7[] ov7VarArr = (ov7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((m95) obj4).b() != null) {
                    sv7Var.n(ov7VarArr[0], 258);
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
