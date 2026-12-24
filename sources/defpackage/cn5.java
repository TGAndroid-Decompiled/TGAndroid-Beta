package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class cn5 implements Runnable {
    public final dn5 a;

    public cn5(dn5 dn5Var) {
        this.a = dn5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || hh2.w(14, sharedInstance.getChat())) {
                dn5 dn5Var = this.a;
                cn.h3(dn5Var.f, 90L);
                try {
                    dn5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                dn5Var.c = true;
            }
        }
    }
}
