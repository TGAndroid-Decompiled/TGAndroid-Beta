package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class jc5 implements Runnable {
    public final kc5 a;

    public jc5(kc5 kc5Var) {
        this.a = kc5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || de2.w(14, sharedInstance.getChat())) {
                kc5 kc5Var = this.a;
                hm.d3(kc5Var.f, 90L);
                try {
                    kc5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                kc5Var.c = true;
            }
        }
    }
}
