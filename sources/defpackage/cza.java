package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cza implements hca, nv6 {
    public final fza a;

    public cza(fza fzaVar) {
        this.a = fzaVar;
    }

    @Override
    public final cu6 A0() {
        return null;
    }

    @Override
    public final boolean B1(int i) {
        return true;
    }

    @Override
    public final boolean c(ov6 ov6Var, boolean z) {
        int intValue = ((Integer) ov6Var.getTag()).intValue();
        fza fzaVar = this.a;
        TLObject E = fzaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = ug7.C1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return fzaVar.s.q1.h(tL_chatChannelParticipant, true, !z, ov6Var);
        }
        return false;
    }

    @Override
    public final cu6 c1() {
        return null;
    }

    @Override
    public final void o(int i) {
        fza fzaVar = this.a;
        fzaVar.f();
        if (i == 1) {
            int i2 = fzaVar.r - 1;
            fzaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    m0b m0bVar = fzaVar.s;
                    hza[] hzaVarArr = m0bVar.b0;
                    if (i3 < hzaVarArr.length) {
                        hza hzaVar = hzaVarArr[i3];
                        if (hzaVar.y == 7) {
                            if (fzaVar.h == 0) {
                                hzaVar.r.e(false, true);
                            } else {
                                m0bVar.j(hzaVar.h, 0, null);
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
    public final void V1(ArrayList arrayList) {
    }
}
