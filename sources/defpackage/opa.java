package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class opa implements u3a, jq6 {
    public final qpa a;

    public opa(qpa qpaVar) {
        this.a = qpaVar;
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    @Override
    public final boolean b(kq6 kq6Var, boolean z) {
        int intValue = ((Integer) kq6Var.getTag()).intValue();
        qpa qpaVar = this.a;
        TLObject E = qpaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = xa7.G1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return qpaVar.s.s1.h(tL_chatChannelParticipant, true, !z, kq6Var);
        }
        return false;
    }

    @Override
    public final boolean l1(int i) {
        return true;
    }

    @Override
    public final void q(int i) {
        qpa qpaVar = this.a;
        qpaVar.f();
        if (i == 1) {
            int i2 = qpaVar.r - 1;
            qpaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    uqa uqaVar = qpaVar.s;
                    spa[] spaVarArr = uqaVar.b0;
                    if (i3 < spaVarArr.length) {
                        spa spaVar = spaVarArr[i3];
                        if (spaVar.y == 7) {
                            if (qpaVar.h == 0) {
                                spaVar.r.e(false, true);
                            } else {
                                uqaVar.j(spaVar.h, 0, null);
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
    public final xo6 r0() {
        return null;
    }

    @Override
    public final void F1(ArrayList arrayList) {
    }
}
