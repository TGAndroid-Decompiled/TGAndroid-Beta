package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class rf0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public rf0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final gr getAppGlobalConfig() {
        return getMessagesController().l4;
    }

    public final fa8 getColorPalette() {
        return fa8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final wv2 getContactsController() {
        return wv2.r(this.parentAccountInstance.a);
    }

    public final yq3 getDownloadController() {
        return yq3.q(this.parentAccountInstance.a);
    }

    public final zc4 getFileLoader() {
        return zc4.H(this.parentAccountInstance.a);
    }

    public final zd4 getFileRefController() {
        return zd4.n(this.parentAccountInstance.a);
    }

    public final rf6 getLocationController() {
        return rf6.f(this.parentAccountInstance.a);
    }

    public final qu6 getMediaDataController() {
        return qu6.d0(this.parentAccountInstance.a);
    }

    public final a37 getMemberRequestsController() {
        return a37.a(this.parentAccountInstance.a);
    }

    public final ef7 getMessagesController() {
        return ef7.s1(this.parentAccountInstance.a);
    }

    public final uh7 getMessagesStorage() {
        return uh7.a0(this.parentAccountInstance.a);
    }

    public final lq7 getNotificationCenter() {
        return lq7.f(this.parentAccountInstance.a);
    }

    public final ls7 getNotificationsController() {
        return ls7.n(this.parentAccountInstance.a);
    }

    public final o1a getSecretChatHelper() {
        return o1a.i(this.parentAccountInstance.a);
    }

    public final kba getSendMessagesHelper() {
        return kba.B(this.parentAccountInstance.a);
    }

    public final u5b getStatsController() {
        return u5b.c(this.parentAccountInstance.a);
    }

    public final wec getUserConfig() {
        return wec.h(this.parentAccountInstance.a);
    }
}
