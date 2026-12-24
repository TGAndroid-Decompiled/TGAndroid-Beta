package defpackage;

import org.telegram.tgnet.TLRPC;
public final class am7 implements Runnable {
    public final byte a;
    public final en7 b;
    public final TLRPC.TL_chatFull c;

    public am7(en7 en7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = en7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        en7 en7Var = this.b;
        switch (b) {
            case 0:
                xw7 notificationCenter = en7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                return;
            default:
                xw7 notificationCenter2 = en7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
