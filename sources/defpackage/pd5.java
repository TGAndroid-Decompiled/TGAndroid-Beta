package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class pd5 implements Runnable {
    public final qd5 a;

    public pd5(qd5 qd5Var) {
        this.a = qd5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ae2.w(14, sharedInstance.getChat())) {
                qd5 qd5Var = this.a;
                gl.e3(qd5Var.f, 90L);
                try {
                    qd5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                qd5Var.c = true;
            }
        }
    }
}
