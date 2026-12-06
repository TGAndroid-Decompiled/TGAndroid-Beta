package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class ug0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public ug0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final yr getAppGlobalConfig() {
        return getMessagesController().n4;
    }

    public final pd8 getColorPalette() {
        return pd8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final nx2 getContactsController() {
        return nx2.r(this.parentAccountInstance.a);
    }

    public final ss3 getDownloadController() {
        return ss3.q(this.parentAccountInstance.a);
    }

    public final df4 getFileLoader() {
        return df4.H(this.parentAccountInstance.a);
    }

    public final eg4 getFileRefController() {
        return eg4.n(this.parentAccountInstance.a);
    }

    public final zh6 getLocationController() {
        return zh6.f(this.parentAccountInstance.a);
    }

    public final yw6 getMediaDataController() {
        return yw6.d0(this.parentAccountInstance.a);
    }

    public final j57 getMemberRequestsController() {
        return j57.a(this.parentAccountInstance.a);
    }

    public final qh7 getMessagesController() {
        return qh7.s1(this.parentAccountInstance.a);
    }

    public final gk7 getMessagesStorage() {
        return gk7.a0(this.parentAccountInstance.a);
    }

    public final yt7 getNotificationCenter() {
        return yt7.f(this.parentAccountInstance.a);
    }

    public final xv7 getNotificationsController() {
        return xv7.n(this.parentAccountInstance.a);
    }

    public final z4a getSecretChatHelper() {
        return z4a.i(this.parentAccountInstance.a);
    }

    public final vea getSendMessagesHelper() {
        return vea.B(this.parentAccountInstance.a);
    }

    public final p9b getStatsController() {
        return p9b.c(this.parentAccountInstance.a);
    }

    public final uic getUserConfig() {
        return uic.h(this.parentAccountInstance.a);
    }
}
