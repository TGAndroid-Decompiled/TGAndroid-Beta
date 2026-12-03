package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class ke5 implements Runnable {
    public final le5 a;

    public ke5(le5 le5Var) {
        this.a = le5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || oe2.w(14, sharedInstance.getChat())) {
                le5 le5Var = this.a;
                pl.f3(le5Var.f, 90L);
                try {
                    le5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                le5Var.c = true;
            }
        }
    }
}
