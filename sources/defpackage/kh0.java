package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class kh0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public kh0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final hs getAppGlobalConfig() {
        return getMessagesController().q4;
    }

    public final jm8 getColorPalette() {
        return jm8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final gz2 getContactsController() {
        return gz2.r(this.parentAccountInstance.a);
    }

    public final bw3 getDownloadController() {
        return bw3.q(this.parentAccountInstance.a);
    }

    public final kj4 getFileLoader() {
        return kj4.H(this.parentAccountInstance.a);
    }

    public final mk4 getFileRefController() {
        return mk4.n(this.parentAccountInstance.a);
    }

    public final jp6 getLocationController() {
        return jp6.f(this.parentAccountInstance.a);
    }

    public final l47 getMediaDataController() {
        return l47.d0(this.parentAccountInstance.a);
    }

    public final sc7 getMemberRequestsController() {
        return sc7.a(this.parentAccountInstance.a);
    }

    public final ep7 getMessagesController() {
        return ep7.s1(this.parentAccountInstance.a);
    }

    public final sr7 getMessagesStorage() {
        return sr7.a0(this.parentAccountInstance.a);
    }

    public final v18 getNotificationCenter() {
        return v18.f(this.parentAccountInstance.a);
    }

    public final t38 getNotificationsController() {
        return t38.n(this.parentAccountInstance.a);
    }

    public final lea getSecretChatHelper() {
        return lea.i(this.parentAccountInstance.a);
    }

    public final noa getSendMessagesHelper() {
        return noa.B(this.parentAccountInstance.a);
    }

    public final rjb getStatsController() {
        return rjb.c(this.parentAccountInstance.a);
    }

    public final ztc getUserConfig() {
        return ztc.h(this.parentAccountInstance.a);
    }
}
