package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class nh5 implements Runnable {
    public final oh5 a;

    public nh5(oh5 oh5Var) {
        this.a = oh5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || bf2.w(14, sharedInstance.getChat())) {
                oh5 oh5Var = this.a;
                bm.h3(oh5Var.f, 90L);
                try {
                    oh5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                oh5Var.c = true;
            }
        }
    }
}
