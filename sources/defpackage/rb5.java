package defpackage;

import org.telegram.ui.Wallet.c;
public final class rb5 implements tw7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                ob5 ob5Var = (ob5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= ob5Var.c) {
                    runnableArr[0].run();
                    return;
                }
                return;
            default:
                xw7 xw7Var = (xw7) obj3;
                tw7[] tw7VarArr = (tw7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((u95) obj4).d() != null) {
                    xw7Var.n(tw7VarArr[0], 261);
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
