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

    public final zb8 getColorPalette() {
        return zb8.e(this.parentAccountInstance.a);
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

    public final pe4 getFileLoader() {
        return pe4.H(this.parentAccountInstance.a);
    }

    public final pf4 getFileRefController() {
        return pf4.n(this.parentAccountInstance.a);
    }

    public final ih6 getLocationController() {
        return ih6.f(this.parentAccountInstance.a);
    }

    public final gw6 getMediaDataController() {
        return gw6.d0(this.parentAccountInstance.a);
    }

    public final r47 getMemberRequestsController() {
        return r47.a(this.parentAccountInstance.a);
    }

    public final yg7 getMessagesController() {
        return yg7.s1(this.parentAccountInstance.a);
    }

    public final oj7 getMessagesStorage() {
        return oj7.a0(this.parentAccountInstance.a);
    }

    public final ds7 getNotificationCenter() {
        return ds7.f(this.parentAccountInstance.a);
    }

    public final eu7 getNotificationsController() {
        return eu7.n(this.parentAccountInstance.a);
    }

    public final g3a getSecretChatHelper() {
        return g3a.i(this.parentAccountInstance.a);
    }

    public final cda getSendMessagesHelper() {
        return cda.B(this.parentAccountInstance.a);
    }

    public final s7b getStatsController() {
        return s7b.c(this.parentAccountInstance.a);
    }

    public final xgc getUserConfig() {
        return xgc.h(this.parentAccountInstance.a);
    }
}
