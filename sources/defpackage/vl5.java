package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class vl5 implements Runnable {
    public final wl5 a;

    public vl5(wl5 wl5Var) {
        this.a = wl5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || dg2.w(14, sharedInstance.getChat())) {
                wl5 wl5Var = this.a;
                cm.g3(wl5Var.f, 90L);
                try {
                    wl5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                wl5Var.c = true;
            }
        }
    }
}
