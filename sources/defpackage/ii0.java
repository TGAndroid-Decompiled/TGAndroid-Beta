package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class ii0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public ii0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final ft getAppGlobalConfig() {
        return getMessagesController().r4;
    }

    public final rn8 getColorPalette() {
        return rn8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final b03 getContactsController() {
        return b03.r(this.parentAccountInstance.a);
    }

    public final cx3 getDownloadController() {
        return cx3.q(this.parentAccountInstance.a);
    }

    public final hk4 getFileLoader() {
        return hk4.I(this.parentAccountInstance.a);
    }

    public final jl4 getFileRefController() {
        return jl4.n(this.parentAccountInstance.a);
    }

    public final lq6 getLocationController() {
        return lq6.f(this.parentAccountInstance.a);
    }

    public final q57 getMediaDataController() {
        return q57.e0(this.parentAccountInstance.a);
    }

    public final yd7 getMemberRequestsController() {
        return yd7.a(this.parentAccountInstance.a);
    }

    public final kq7 getMessagesController() {
        return kq7.w1(this.parentAccountInstance.a);
    }

    public final at7 getMessagesStorage() {
        return at7.b0(this.parentAccountInstance.a);
    }

    public final e38 getNotificationCenter() {
        return e38.f(this.parentAccountInstance.a);
    }

    public final c58 getNotificationsController() {
        return c58.n(this.parentAccountInstance.a);
    }

    public final tfa getSecretChatHelper() {
        return tfa.i(this.parentAccountInstance.a);
    }

    public final wpa getSendMessagesHelper() {
        return wpa.B(this.parentAccountInstance.a);
    }

    public final ilb getStatsController() {
        return ilb.c(this.parentAccountInstance.a);
    }

    public final mfe getUserConfig() {
        return mfe.h(this.parentAccountInstance.a);
    }
}
