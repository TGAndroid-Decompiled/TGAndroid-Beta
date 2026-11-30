package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pla implements iz9, tl6 {
    public final rla a;

    public pla(rla rlaVar) {
        this.a = rlaVar;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final ik6 D0() {
        return null;
    }

    @Override
    public final ik6 Z0() {
        return null;
    }

    @Override
    public final boolean a(ul6 ul6Var, boolean z) {
        int intValue = ((Integer) ul6Var.getTag()).intValue();
        rla rlaVar = this.a;
        TLObject E = rlaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = a77.B1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return rlaVar.s.G1.g(tL_chatChannelParticipant, true, !z, ul6Var);
        }
        return false;
    }

    @Override
    public final void p(int i) {
        rla rlaVar = this.a;
        rlaVar.f();
        if (i == 1) {
            int i2 = rlaVar.r - 1;
            rlaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    yma ymaVar = rlaVar.s;
                    tla[] tlaVarArr = ymaVar.n0;
                    if (i3 < tlaVarArr.length) {
                        tla tlaVar = tlaVarArr[i3];
                        if (tlaVar.F == 7) {
                            if (rlaVar.h == 0) {
                                tlaVar.w.e(false, true);
                            } else {
                                ymaVar.i(tlaVar.h, 0, null);
                            }
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}
