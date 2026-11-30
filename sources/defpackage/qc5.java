package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class qc5 implements Runnable {
    public final rc5 a;

    public qc5(rc5 rc5Var) {
        this.a = rc5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || gd2.w(14, sharedInstance.getChat())) {
                rc5 rc5Var = this.a;
                hl.e3(rc5Var.f, 90L);
                try {
                    rc5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                rc5Var.c = true;
            }
        }
    }
}
