package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class og implements Runnable {
    public final byte a;
    public final int b;
    public final g8d c;

    public og(int i, g8d g8dVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = g8dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g8d g8dVar = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                gg7.w1(i).d4(g8dVar, false);
                return;
            case 1:
                ConnectionsManager.lambda$onUnparsedMessageReceived$11(i, g8dVar);
                return;
            default:
                gg7.w1(i).d4(g8dVar, false);
                return;
        }
    }
}
