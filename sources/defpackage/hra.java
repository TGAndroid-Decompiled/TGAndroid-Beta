package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hra implements p5a, er6 {
    public final jra a;

    public hra(jra jraVar) {
        this.a = jraVar;
    }

    @Override
    public final sp6 X0() {
        return null;
    }

    @Override
    public final boolean b(fr6 fr6Var, boolean z) {
        int intValue = ((Integer) fr6Var.getTag()).intValue();
        jra jraVar = this.a;
        TLObject E = jraVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = dc7.G1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return jraVar.s.s1.h(tL_chatChannelParticipant, true, !z, fr6Var);
        }
        return false;
    }

    @Override
    public final void q(int i) {
        jra jraVar = this.a;
        jraVar.f();
        if (i == 1) {
            int i2 = jraVar.r - 1;
            jraVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    nsa nsaVar = jraVar.s;
                    lra[] lraVarArr = nsaVar.b0;
                    if (i3 < lraVarArr.length) {
                        lra lraVar = lraVarArr[i3];
                        if (lraVar.y == 7) {
                            if (jraVar.h == 0) {
                                lraVar.r.e(false, true);
                            } else {
                                nsaVar.j(lraVar.h, 0, null);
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
    public final boolean q1(int i) {
        return true;
    }

    @Override
    public final sp6 t0() {
        return null;
    }

    @Override
    public final void H1(ArrayList arrayList) {
    }
}
