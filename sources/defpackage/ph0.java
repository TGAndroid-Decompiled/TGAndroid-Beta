package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class ph0 {
    protected final int currentAccount;
    private j5 parentAccountInstance;

    public ph0(int i) {
        this.parentAccountInstance = j5.a(i);
        this.currentAccount = i;
    }

    public final j5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final ss getAppGlobalConfig() {
        return getMessagesController().r4;
    }

    public final fh8 getColorPalette() {
        return fh8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final jx2 getContactsController() {
        return jx2.r(this.parentAccountInstance.a);
    }

    public final bu3 getDownloadController() {
        return bu3.q(this.parentAccountInstance.a);
    }

    public final pg4 getFileLoader() {
        return pg4.I(this.parentAccountInstance.a);
    }

    public final rh4 getFileRefController() {
        return rh4.n(this.parentAccountInstance.a);
    }

    public final zk6 getLocationController() {
        return zk6.f(this.parentAccountInstance.a);
    }

    public final zz6 getMediaDataController() {
        return zz6.e0(this.parentAccountInstance.a);
    }

    public final h87 getMemberRequestsController() {
        return h87.a(this.parentAccountInstance.a);
    }

    public final mk7 getMessagesController() {
        return mk7.w1(this.parentAccountInstance.a);
    }

    public final cn7 getMessagesStorage() {
        return cn7.c0(this.parentAccountInstance.a);
    }

    public final ex7 getNotificationCenter() {
        return ex7.f(this.parentAccountInstance.a);
    }

    public final dz7 getNotificationsController() {
        return dz7.n(this.parentAccountInstance.a);
    }

    public final t7a getSecretChatHelper() {
        return t7a.i(this.parentAccountInstance.a);
    }

    public final oha getSendMessagesHelper() {
        return oha.B(this.parentAccountInstance.a);
    }

    public final ubb getStatsController() {
        return ubb.c(this.parentAccountInstance.a);
    }

    public final t9f getUserConfig() {
        return t9f.h(this.parentAccountInstance.a);
    }
}
