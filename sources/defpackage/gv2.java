package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class gv2 implements Runnable {
    public final byte a;
    public final ConnectionsManager b;
    public final int c;

    public gv2(ConnectionsManager connectionsManager, int i, byte b) {
        this.a = b;
        this.b = connectionsManager;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ConnectionsManager connectionsManager = this.b;
        switch (b) {
            case 0:
                connectionsManager.lambda$cancelRequestsForGuid$10(i);
                return;
            case 1:
                connectionsManager.lambda$failNotRunningRequest$0(i);
                return;
            case 2:
                connectionsManager.cancelRequest(i, true);
                return;
            case 3:
                connectionsManager.cancelRequest(i, true);
                return;
            case 4:
                connectionsManager.cancelRequest(i, true);
                return;
            default:
                connectionsManager.cancelRequest(i, true);
                return;
        }
    }
}
