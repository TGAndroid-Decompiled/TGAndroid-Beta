package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class rg0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public rg0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final gs getAppGlobalConfig() {
        return getMessagesController().m4;
    }

    public final j98 getColorPalette() {
        return j98.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final rw2 getContactsController() {
        return rw2.r(this.parentAccountInstance.a);
    }

    public final sr3 getDownloadController() {
        return sr3.q(this.parentAccountInstance.a);
    }

    public final ad4 getFileLoader() {
        return ad4.G(this.parentAccountInstance.a);
    }

    public final ae4 getFileRefController() {
        return ae4.n(this.parentAccountInstance.a);
    }

    public final hf6 getLocationController() {
        return hf6.f(this.parentAccountInstance.a);
    }

    public final iu6 getMediaDataController() {
        return iu6.d0(this.parentAccountInstance.a);
    }

    public final s27 getMemberRequestsController() {
        return s27.a(this.parentAccountInstance.a);
    }

    public final ye7 getMessagesController() {
        return ye7.t1(this.parentAccountInstance.a);
    }

    public final nh7 getMessagesStorage() {
        return nh7.a0(this.parentAccountInstance.a);
    }

    public final op7 getNotificationCenter() {
        return op7.f(this.parentAccountInstance.a);
    }

    public final nr7 getNotificationsController() {
        return nr7.n(this.parentAccountInstance.a);
    }

    public final p0a getSecretChatHelper() {
        return p0a.i(this.parentAccountInstance.a);
    }

    public final jaa getSendMessagesHelper() {
        return jaa.B(this.parentAccountInstance.a);
    }

    public final u4b getStatsController() {
        return u4b.c(this.parentAccountInstance.a);
    }

    public final aec getUserConfig() {
        return aec.h(this.parentAccountInstance.a);
    }
}
