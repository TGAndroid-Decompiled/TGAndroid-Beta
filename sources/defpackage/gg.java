package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class gg implements Runnable {
    public final byte a;
    public final int b;
    public final y1d c;

    public gg(int i, y1d y1dVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = y1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y1d y1dVar = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                mk7.w1(i).d4(y1dVar, false);
                return;
            case 1:
                ConnectionsManager.lambda$onUnparsedMessageReceived$11(i, y1dVar);
                return;
            default:
                mk7.w1(i).d4(y1dVar, false);
                return;
        }
    }
}
