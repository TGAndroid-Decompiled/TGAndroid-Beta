package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ig implements Runnable {
    public final byte a;
    public final int b;
    public final TLRPC.Updates c;

    public ig(int i, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = i;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                kq7.w1(i).f4(updates, false);
                return;
            case 1:
                ConnectionsManager.lambda$onUnparsedMessageReceived$11(i, updates);
                return;
            default:
                kq7.w1(i).f4(updates, false);
                return;
        }
    }
}
