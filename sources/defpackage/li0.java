package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class li0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public li0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final ht getAppGlobalConfig() {
        return getMessagesController().r4;
    }

    public final vm8 getColorPalette() {
        return vm8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final h03 getContactsController() {
        return h03.r(this.parentAccountInstance.a);
    }

    public final gx3 getDownloadController() {
        return gx3.q(this.parentAccountInstance.a);
    }

    public final mk4 getFileLoader() {
        return mk4.I(this.parentAccountInstance.a);
    }

    public final ol4 getFileRefController() {
        return ol4.n(this.parentAccountInstance.a);
    }

    public final pq6 getLocationController() {
        return pq6.f(this.parentAccountInstance.a);
    }

    public final i57 getMediaDataController() {
        return i57.e0(this.parentAccountInstance.a);
    }

    public final qd7 getMemberRequestsController() {
        return qd7.a(this.parentAccountInstance.a);
    }

    public final cq7 getMessagesController() {
        return cq7.w1(this.parentAccountInstance.a);
    }

    public final qs7 getMessagesStorage() {
        return qs7.a0(this.parentAccountInstance.a);
    }

    public final v28 getNotificationCenter() {
        return v28.f(this.parentAccountInstance.a);
    }

    public final t48 getNotificationsController() {
        return t48.n(this.parentAccountInstance.a);
    }

    public final bfa getSecretChatHelper() {
        return bfa.i(this.parentAccountInstance.a);
    }

    public final epa getSendMessagesHelper() {
        return epa.B(this.parentAccountInstance.a);
    }

    public final qkb getStatsController() {
        return qkb.c(this.parentAccountInstance.a);
    }

    public final yuc getUserConfig() {
        return yuc.h(this.parentAccountInstance.a);
    }
}
