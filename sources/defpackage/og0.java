package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class og0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public og0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final sr getAppGlobalConfig() {
        return getMessagesController().l4;
    }

    public final ac8 getColorPalette() {
        return ac8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final ix2 getContactsController() {
        return ix2.r(this.parentAccountInstance.a);
    }

    public final ms3 getDownloadController() {
        return ms3.q(this.parentAccountInstance.a);
    }

    public final qe4 getFileLoader() {
        return qe4.H(this.parentAccountInstance.a);
    }

    public final qf4 getFileRefController() {
        return qf4.n(this.parentAccountInstance.a);
    }

    public final jh6 getLocationController() {
        return jh6.f(this.parentAccountInstance.a);
    }

    public final hw6 getMediaDataController() {
        return hw6.d0(this.parentAccountInstance.a);
    }

    public final s47 getMemberRequestsController() {
        return s47.a(this.parentAccountInstance.a);
    }

    public final zg7 getMessagesController() {
        return zg7.s1(this.parentAccountInstance.a);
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
