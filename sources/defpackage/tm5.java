package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class tm5 implements Runnable {
    public final um5 a;

    public tm5(um5 um5Var) {
        this.a = um5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || yg2.w(14, sharedInstance.getChat())) {
                um5 um5Var = this.a;
                an.i3(um5Var.f, 90L);
                try {
                    um5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                um5Var.c = true;
            }
        }
    }
}
