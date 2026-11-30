package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class mb5 implements Runnable {
    public final nb5 a;

    public mb5(nb5 nb5Var) {
        this.a = nb5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || fd2.w(14, sharedInstance.getChat())) {
                nb5 nb5Var = this.a;
                gl.e3(nb5Var.f, 90L);
                try {
                    nb5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                nb5Var.c = true;
            }
        }
    }
}
