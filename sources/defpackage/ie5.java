package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class ie5 implements Runnable {
    public final je5 a;

    public ie5(je5 je5Var) {
        this.a = je5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ne2.w(14, sharedInstance.getChat())) {
                je5 je5Var = this.a;
                ol.e3(je5Var.f, 90L);
                try {
                    je5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                je5Var.c = true;
            }
        }
    }
}
