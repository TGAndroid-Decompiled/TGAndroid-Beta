package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public abstract class bg0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public bg0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final fr getAppGlobalConfig() {
        return getMessagesController().l4;
    }

    public final gb8 getColorPalette() {
        return gb8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final pw2 getContactsController() {
        return pw2.r(this.parentAccountInstance.a);
    }

    public final sr3 getDownloadController() {
        return sr3.q(this.parentAccountInstance.a);
    }

    public final ud4 getFileLoader() {
        return ud4.H(this.parentAccountInstance.a);
    }

    public final ue4 getFileRefController() {
        return ue4.n(this.parentAccountInstance.a);
    }

    public final og6 getLocationController() {
        return og6.f(this.parentAccountInstance.a);
    }

    public final nv6 getMediaDataController() {
        return nv6.d0(this.parentAccountInstance.a);
    }

    public final y37 getMemberRequestsController() {
        return y37.a(this.parentAccountInstance.a);
    }

    public final fg7 getMessagesController() {
        return fg7.s1(this.parentAccountInstance.a);
    }

    public final ui7 getMessagesStorage() {
        return ui7.a0(this.parentAccountInstance.a);
    }

    public final kr7 getNotificationCenter() {
        return kr7.f(this.parentAccountInstance.a);
    }

    public final lt7 getNotificationsController() {
        return lt7.n(this.parentAccountInstance.a);
    }

    public final n2a getSecretChatHelper() {
        return n2a.i(this.parentAccountInstance.a);
    }

    public final kca getSendMessagesHelper() {
        return kca.B(this.parentAccountInstance.a);
    }

    public final w6b getStatsController() {
        return w6b.c(this.parentAccountInstance.a);
    }

    public final yfc getUserConfig() {
        return yfc.h(this.parentAccountInstance.a);
    }
}
