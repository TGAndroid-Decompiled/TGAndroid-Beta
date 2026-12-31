package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class jh0 {
    protected final int currentAccount;
    private l5 parentAccountInstance;

    public jh0(int i) {
        this.parentAccountInstance = l5.a(i);
        this.currentAccount = i;
    }

    public final l5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final us getAppGlobalConfig() {
        return getMessagesController().r4;
    }

    public final jc8 getColorPalette() {
        return jc8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final uv2 getContactsController() {
        return uv2.r(this.parentAccountInstance.a);
    }

    public final ls3 getDownloadController() {
        return ls3.q(this.parentAccountInstance.a);
    }

    public final le4 getFileLoader() {
        return le4.I(this.parentAccountInstance.a);
    }

    public final nf4 getFileRefController() {
        return nf4.n(this.parentAccountInstance.a);
    }

    public final ih6 getLocationController() {
        return ih6.f(this.parentAccountInstance.a);
    }

    public final cw6 getMediaDataController() {
        return cw6.e0(this.parentAccountInstance.a);
    }

    public final j47 getMemberRequestsController() {
        return j47.a(this.parentAccountInstance.a);
    }

    public final gg7 getMessagesController() {
        return gg7.w1(this.parentAccountInstance.a);
    }

    public final wi7 getMessagesStorage() {
        return wi7.c0(this.parentAccountInstance.a);
    }

    public final ws7 getNotificationCenter() {
        return ws7.f(this.parentAccountInstance.a);
    }

    public final vu7 getNotificationsController() {
        return vu7.o(this.parentAccountInstance.a);
    }

    public final t1a getSecretChatHelper() {
        return t1a.i(this.parentAccountInstance.a);
    }

    public final hba getSendMessagesHelper() {
        return hba.B(this.parentAccountInstance.a);
    }

    public final v4b getStatsController() {
        return v4b.c(this.parentAccountInstance.a);
    }

    public final zhf getUserConfig() {
        return zhf.h(this.parentAccountInstance.a);
    }
}
