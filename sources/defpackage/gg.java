package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class gg implements Runnable {
    public final byte a;
    public final int b;
    public final ezc c;

    public gg(int i, ezc ezcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = ezcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ezc ezcVar = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                gj7.w1(i).f4(ezcVar, false);
                return;
            case 1:
                ConnectionsManager.lambda$onUnparsedMessageReceived$11(i, ezcVar);
                return;
            default:
                gj7.w1(i).f4(ezcVar, false);
                return;
        }
    }
}
