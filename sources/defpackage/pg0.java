package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class pg0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public pg0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final tr getAppGlobalConfig() {
        return getMessagesController().n4;
    }

    public final id8 getColorPalette() {
        return id8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final ix2 getContactsController() {
        return ix2.r(this.parentAccountInstance.a);
    }

    public final os3 getDownloadController() {
        return os3.q(this.parentAccountInstance.a);
    }

    public final ze4 getFileLoader() {
        return ze4.H(this.parentAccountInstance.a);
    }

    public final ag4 getFileRefController() {
        return ag4.n(this.parentAccountInstance.a);
    }

    public final uh6 getLocationController() {
        return uh6.f(this.parentAccountInstance.a);
    }

    public final sw6 getMediaDataController() {
        return sw6.d0(this.parentAccountInstance.a);
    }

    public final d57 getMemberRequestsController() {
        return d57.a(this.parentAccountInstance.a);
    }

    public final kh7 getMessagesController() {
        return kh7.s1(this.parentAccountInstance.a);
    }

    public final ak7 getMessagesStorage() {
        return ak7.a0(this.parentAccountInstance.a);
    }

    public final rt7 getNotificationCenter() {
        return rt7.f(this.parentAccountInstance.a);
    }

    public final qv7 getNotificationsController() {
        return qv7.n(this.parentAccountInstance.a);
    }

    public final p4a getSecretChatHelper() {
        return p4a.i(this.parentAccountInstance.a);
    }

    public final kea getSendMessagesHelper() {
        return kea.B(this.parentAccountInstance.a);
    }

    public final g9b getStatsController() {
        return g9b.c(this.parentAccountInstance.a);
    }

    public final nic getUserConfig() {
        return nic.h(this.parentAccountInstance.a);
    }
}
