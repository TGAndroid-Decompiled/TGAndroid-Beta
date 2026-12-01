package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class od5 implements Runnable {
    public final pd5 a;

    public od5(pd5 pd5Var) {
        this.a = pd5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ae2.w(14, sharedInstance.getChat())) {
                pd5 pd5Var = this.a;
                gl.e3(pd5Var.f, 90L);
                try {
                    pd5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                pd5Var.c = true;
            }
        }
    }
}
