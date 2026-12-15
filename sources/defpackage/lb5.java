package defpackage;

import org.telegram.ui.Wallet.c;
public final class lb5 implements qv7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                hb5 hb5Var = (hb5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.A() >= hb5Var.c) {
                    runnableArr[0].run();
                    return;
                }
                return;
            default:
                uv7 uv7Var = (uv7) obj3;
                qv7[] qv7VarArr = (qv7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((o95) obj4).b() != null) {
                    uv7Var.n(qv7VarArr[0], 258);
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
