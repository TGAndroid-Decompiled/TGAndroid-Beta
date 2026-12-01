package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vma implements l0a, qm6 {
    public final xma a;

    public vma(xma xmaVar) {
        this.a = xmaVar;
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    @Override
    public final boolean a(rm6 rm6Var, boolean z) {
        int intValue = ((Integer) rm6Var.getTag()).intValue();
        xma xmaVar = this.a;
        TLObject E = xmaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = z77.B1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return xmaVar.s.G1.g(tL_chatChannelParticipant, true, !z, rm6Var);
        }
        return false;
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final void o(int i) {
        xma xmaVar = this.a;
        xmaVar.f();
        if (i == 1) {
            int i2 = xmaVar.r - 1;
            xmaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    foa foaVar = xmaVar.s;
                    zma[] zmaVarArr = foaVar.n0;
                    if (i3 < zmaVarArr.length) {
                        zma zmaVar = zmaVarArr[i3];
                        if (zmaVar.F == 7) {
                            if (xmaVar.h == 0) {
                                zmaVar.w.e(false, true);
                            } else {
                                foaVar.i(zmaVar.h, 0, null);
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
    public final void a2(ArrayList arrayList) {
    }
}
