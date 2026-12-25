package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sza implements vca, vw6 {
    public final uza a;

    public sza(uza uzaVar) {
        this.a = uzaVar;
    }

    @Override
    public final jv6 G0() {
        return null;
    }

    @Override
    public final boolean c(ww6 ww6Var, boolean z) {
        int intValue = ((Integer) ww6Var.getTag()).intValue();
        uza uzaVar = this.a;
        TLObject E = uzaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = qh7.F1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return uzaVar.s.s1.h(tL_chatChannelParticipant, true, !z, ww6Var);
        }
        return false;
    }

    @Override
    public final boolean h1(int i) {
        return true;
    }

    @Override
    public final void l(int i) {
        uza uzaVar = this.a;
        uzaVar.f();
        if (i == 1) {
            int i2 = uzaVar.r - 1;
            uzaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    a1b a1bVar = uzaVar.s;
                    wza[] wzaVarArr = a1bVar.b0;
                    if (i3 < wzaVarArr.length) {
                        wza wzaVar = wzaVarArr[i3];
                        if (wzaVar.y == 7) {
                            if (uzaVar.h == 0) {
                                wzaVar.r.e(false, true);
                            } else {
                                a1bVar.j(wzaVar.h, 0, null);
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
    public final jv6 t0() {
        return null;
    }

    @Override
    public final void k1(ArrayList arrayList) {
    }
}
