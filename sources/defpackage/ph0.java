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

    public final nf8 getColorPalette() {
        return nf8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final hx2 getContactsController() {
        return hx2.r(this.parentAccountInstance.a);
    }

    public final au3 getDownloadController() {
        return au3.q(this.parentAccountInstance.a);
    }

    public final og4 getFileLoader() {
        return og4.I(this.parentAccountInstance.a);
    }

    public final qh4 getFileRefController() {
        return qh4.n(this.parentAccountInstance.a);
    }

    public final ek6 getLocationController() {
        return ek6.f(this.parentAccountInstance.a);
    }

    public final sy6 getMediaDataController() {
        return sy6.e0(this.parentAccountInstance.a);
    }

    public final a77 getMemberRequestsController() {
        return a77.a(this.parentAccountInstance.a);
    }

    public final gj7 getMessagesController() {
        return gj7.w1(this.parentAccountInstance.a);
    }

    public final xl7 getMessagesStorage() {
        return xl7.b0(this.parentAccountInstance.a);
    }

    public final yv7 getNotificationCenter() {
        return yv7.f(this.parentAccountInstance.a);
    }

    public final xx7 getNotificationsController() {
        return xx7.n(this.parentAccountInstance.a);
    }

    public final y5a getSecretChatHelper() {
        return y5a.i(this.parentAccountInstance.a);
    }

    public final vfa getSendMessagesHelper() {
        return vfa.B(this.parentAccountInstance.a);
    }

    public final bab getStatsController() {
        return bab.c(this.parentAccountInstance.a);
    }

    public final b6f getUserConfig() {
        return b6f.h(this.parentAccountInstance.a);
    }
}
