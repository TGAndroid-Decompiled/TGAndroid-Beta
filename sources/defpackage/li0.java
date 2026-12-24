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

    public final vn8 getColorPalette() {
        return vn8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final j03 getContactsController() {
        return j03.r(this.parentAccountInstance.a);
    }

    public final ix3 getDownloadController() {
        return ix3.q(this.parentAccountInstance.a);
    }

    public final ok4 getFileLoader() {
        return ok4.I(this.parentAccountInstance.a);
    }

    public final ql4 getFileRefController() {
        return ql4.n(this.parentAccountInstance.a);
    }

    public final sq6 getLocationController() {
        return sq6.f(this.parentAccountInstance.a);
    }

    public final x57 getMediaDataController() {
        return x57.e0(this.parentAccountInstance.a);
    }

    public final ge7 getMemberRequestsController() {
        return ge7.a(this.parentAccountInstance.a);
    }

    public final pq7 getMessagesController() {
        return pq7.v1(this.parentAccountInstance.a);
    }

    public final et7 getMessagesStorage() {
        return et7.a0(this.parentAccountInstance.a);
    }

    public final j38 getNotificationCenter() {
        return j38.f(this.parentAccountInstance.a);
    }

    public final h58 getNotificationsController() {
        return h58.n(this.parentAccountInstance.a);
    }

    public final bga getSecretChatHelper() {
        return bga.i(this.parentAccountInstance.a);
    }

    public final eqa getSendMessagesHelper() {
        return eqa.B(this.parentAccountInstance.a);
    }

    public final plb getStatsController() {
        return plb.c(this.parentAccountInstance.a);
    }

    public final hwc getUserConfig() {
        return hwc.h(this.parentAccountInstance.a);
    }
}
