package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class cg5 implements Runnable {
    public final dg5 a;

    public cg5(dg5 dg5Var) {
        this.a = dg5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || we2.w(14, sharedInstance.getChat())) {
                dg5 dg5Var = this.a;
                bm.g3(dg5Var.f, 90L);
                try {
                    dg5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                dg5Var.c = true;
            }
        }
    }
}
