package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class ch5 implements Runnable {
    public final dh5 a;

    public ch5(dh5 dh5Var) {
        this.a = dh5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || bf2.w(14, sharedInstance.getChat())) {
                dh5 dh5Var = this.a;
                bm.g3(dh5Var.f, 90L);
                try {
                    dh5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                dh5Var.c = true;
            }
        }
    }
}
