package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class upa implements f3a, hp6 {
    public final wpa a;

    public upa(wpa wpaVar) {
        this.a = wpaVar;
    }

    @Override
    public final boolean A1(int i) {
        return true;
    }

    @Override
    public final vn6 D0() {
        return null;
    }

    @Override
    public final vn6 W0() {
        return null;
    }

    @Override
    public final boolean c(ip6 ip6Var, boolean z) {
        int intValue = ((Integer) ip6Var.getTag()).intValue();
        wpa wpaVar = this.a;
        TLObject E = wpaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = ca7.C1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return wpaVar.s.G1.g(tL_chatChannelParticipant, true, !z, ip6Var);
        }
        return false;
    }

    @Override
    public final void o(int i) {
        wpa wpaVar = this.a;
        wpaVar.f();
        if (i == 1) {
            int i2 = wpaVar.r - 1;
            wpaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    era eraVar = wpaVar.s;
                    ypa[] ypaVarArr = eraVar.n0;
                    if (i3 < ypaVarArr.length) {
                        ypa ypaVar = ypaVarArr[i3];
                        if (ypaVar.F == 7) {
                            if (wpaVar.h == 0) {
                                ypaVar.w.e(false, true);
                            } else {
                                eraVar.j(ypaVar.h, 0, null);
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
