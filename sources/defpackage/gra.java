package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gra implements o4a, dq6 {
    public final ira a;

    public gra(ira iraVar) {
        this.a = iraVar;
    }

    @Override
    public final to6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final boolean d(eq6 eq6Var, boolean z) {
        int intValue = ((Integer) eq6Var.getTag()).intValue();
        ira iraVar = this.a;
        TLObject E = iraVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = ab7.C1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return iraVar.s.G1.g(tL_chatChannelParticipant, true, !z, eq6Var);
        }
        return false;
    }

    @Override
    public final void s(int i) {
        ira iraVar = this.a;
        iraVar.f();
        if (i == 1) {
            int i2 = iraVar.r - 1;
            iraVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    qsa qsaVar = iraVar.s;
                    kra[] kraVarArr = qsaVar.n0;
                    if (i3 < kraVarArr.length) {
                        kra kraVar = kraVarArr[i3];
                        if (kraVar.F == 7) {
                            if (iraVar.h == 0) {
                                kraVar.w.e(false, true);
                            } else {
                                qsaVar.j(kraVar.h, 0, null);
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
    public final to6 u1() {
        return null;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }
}
