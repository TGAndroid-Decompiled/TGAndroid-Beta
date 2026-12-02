package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class je5 implements Runnable {
    public final ke5 a;

    public je5(ke5 ke5Var) {
        this.a = ke5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ne2.w(14, sharedInstance.getChat())) {
                ke5 ke5Var = this.a;
                ol.e3(ke5Var.f, 90L);
                try {
                    ke5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                ke5Var.c = true;
            }
        }
    }
}
