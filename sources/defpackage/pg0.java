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

    public final ac8 getColorPalette() {
        return ac8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final jx2 getContactsController() {
        return jx2.r(this.parentAccountInstance.a);
    }

    public final ns3 getDownloadController() {
        return ns3.q(this.parentAccountInstance.a);
    }

    public final qe4 getFileLoader() {
        return qe4.H(this.parentAccountInstance.a);
    }

    public final rf4 getFileRefController() {
        return rf4.n(this.parentAccountInstance.a);
    }

    public final kh6 getLocationController() {
        return kh6.f(this.parentAccountInstance.a);
    }

    public final iw6 getMediaDataController() {
        return iw6.d0(this.parentAccountInstance.a);
    }

    public final t47 getMemberRequestsController() {
        return t47.a(this.parentAccountInstance.a);
    }

    public final ah7 getMessagesController() {
        return ah7.s1(this.parentAccountInstance.a);
    }

    public final pj7 getMessagesStorage() {
        return pj7.a0(this.parentAccountInstance.a);
    }

    public final es7 getNotificationCenter() {
        return es7.f(this.parentAccountInstance.a);
    }

    public final fu7 getNotificationsController() {
        return fu7.n(this.parentAccountInstance.a);
    }

    public final h3a getSecretChatHelper() {
        return h3a.i(this.parentAccountInstance.a);
    }

    public final dda getSendMessagesHelper() {
        return dda.B(this.parentAccountInstance.a);
    }

    public final t7b getStatsController() {
        return t7b.c(this.parentAccountInstance.a);
    }

    public final ygc getUserConfig() {
        return ygc.h(this.parentAccountInstance.a);
    }
}
