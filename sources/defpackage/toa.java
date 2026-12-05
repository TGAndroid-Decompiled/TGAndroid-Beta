package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class toa implements i2a, vn6 {
    public final voa a;

    public toa(voa voaVar) {
        this.a = voaVar;
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final lm6 E0() {
        return null;
    }

    @Override
    public final lm6 c1() {
        return null;
    }

    @Override
    public final boolean d(wn6 wn6Var, boolean z) {
        int intValue = ((Integer) wn6Var.getTag()).intValue();
        voa voaVar = this.a;
        TLObject E = voaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = e97.C1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return voaVar.s.G1.g(tL_chatChannelParticipant, true, !z, wn6Var);
        }
        return false;
    }

    @Override
    public final void o(int i) {
        voa voaVar = this.a;
        voaVar.f();
        if (i == 1) {
            int i2 = voaVar.r - 1;
            voaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    bqa bqaVar = voaVar.s;
                    xoa[] xoaVarArr = bqaVar.n0;
                    if (i3 < xoaVarArr.length) {
                        xoa xoaVar = xoaVarArr[i3];
                        if (xoaVar.F == 7) {
                            if (voaVar.h == 0) {
                                xoaVar.w.e(false, true);
                            } else {
                                bqaVar.j(xoaVar.h, 0, null);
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
    public final void Y1(ArrayList arrayList) {
    }
}
