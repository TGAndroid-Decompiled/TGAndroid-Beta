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

    public final y88 getColorPalette() {
        return y88.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final uv2 getContactsController() {
        return uv2.r(this.parentAccountInstance.a);
    }

    public final vq3 getDownloadController() {
        return vq3.q(this.parentAccountInstance.a);
    }

    public final tc4 getFileLoader() {
        return tc4.H(this.parentAccountInstance.a);
    }

    public final td4 getFileRefController() {
        return td4.n(this.parentAccountInstance.a);
    }

    public final me6 getLocationController() {
        return me6.f(this.parentAccountInstance.a);
    }

    public final ot6 getMediaDataController() {
        return ot6.d0(this.parentAccountInstance.a);
    }

    public final y17 getMemberRequestsController() {
        return y17.a(this.parentAccountInstance.a);
    }

    public final ce7 getMessagesController() {
        return ce7.s1(this.parentAccountInstance.a);
    }

    public final rg7 getMessagesStorage() {
        return rg7.a0(this.parentAccountInstance.a);
    }

    public final ep7 getNotificationCenter() {
        return ep7.f(this.parentAccountInstance.a);
    }

    public final dr7 getNotificationsController() {
        return dr7.n(this.parentAccountInstance.a);
    }

    public final h0a getSecretChatHelper() {
        return h0a.i(this.parentAccountInstance.a);
    }

    public final eaa getSendMessagesHelper() {
        return eaa.B(this.parentAccountInstance.a);
    }

    public final o4b getStatsController() {
        return o4b.c(this.parentAccountInstance.a);
    }

    public final pdc getUserConfig() {
        return pdc.h(this.parentAccountInstance.a);
    }
}
