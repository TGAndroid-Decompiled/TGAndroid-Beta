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

    public final jb8 getColorPalette() {
        return jb8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final pw2 getContactsController() {
        return pw2.r(this.parentAccountInstance.a);
    }

    public final tr3 getDownloadController() {
        return tr3.q(this.parentAccountInstance.a);
    }

    public final vd4 getFileLoader() {
        return vd4.H(this.parentAccountInstance.a);
    }

    public final ve4 getFileRefController() {
        return ve4.n(this.parentAccountInstance.a);
    }

    public final pg6 getLocationController() {
        return pg6.f(this.parentAccountInstance.a);
    }

    public final ov6 getMediaDataController() {
        return ov6.d0(this.parentAccountInstance.a);
    }

    public final z37 getMemberRequestsController() {
        return z37.a(this.parentAccountInstance.a);
    }

    public final fg7 getMessagesController() {
        return fg7.s1(this.parentAccountInstance.a);
    }

    public final vi7 getMessagesStorage() {
        return vi7.a0(this.parentAccountInstance.a);
    }

    public final nr7 getNotificationCenter() {
        return nr7.f(this.parentAccountInstance.a);
    }

    public final ot7 getNotificationsController() {
        return ot7.n(this.parentAccountInstance.a);
    }

    public final q2a getSecretChatHelper() {
        return q2a.i(this.parentAccountInstance.a);
    }

    public final nca getSendMessagesHelper() {
        return nca.B(this.parentAccountInstance.a);
    }

    public final z6b getStatsController() {
        return z6b.c(this.parentAccountInstance.a);
    }

    public final bgc getUserConfig() {
        return bgc.h(this.parentAccountInstance.a);
    }
}
