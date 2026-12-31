package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sf2 implements zd2 {
    public final int a;
    public final long b;
    public final int c;
    public final boolean d;
    public final boolean[] e;
    public final ig2 f;

    public sf2(ig2 ig2Var, int i, long j, int i2, boolean z, boolean[] zArr) {
        this.f = ig2Var;
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = z;
        this.e = zArr;
    }

    @Override
    public final void a(s8d s8dVar) {
        this.f.D0(s8dVar);
    }

    @Override
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ?? r8;
        TLRPC.ChannelParticipant tL_channelParticipant;
        ig2 ig2Var = this.f;
        ArrayList arrayList = ig2Var.I;
        long j = this.b;
        int i2 = this.a;
        if (i2 == 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                }
                TLObject tLObject = (TLObject) arrayList.get(i3);
                if (tLObject instanceof TLRPC.ChannelParticipant) {
                    if (z77.G1(((TLRPC.ChannelParticipant) tLObject).peer) == j) {
                        if (i == 1) {
                            tL_channelParticipant = new TLRPC.TL_channelParticipantAdmin();
                        } else {
                            tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        }
                        tL_channelParticipant.admin_rights = jqbVar;
                        tL_channelParticipant.banned_rights = tL_chatBannedRights;
                        tL_channelParticipant.inviter_id = ig2Var.getUserConfig().e();
                        if (j > 0) {
                            ?? tLObject2 = new TLObject();
                            tL_channelParticipant.peer = tLObject2;
                            tLObject2.user_id = j;
                        } else {
                            ?? tLObject3 = new TLObject();
                            tL_channelParticipant.peer = tLObject3;
                            tLObject3.channel_id = -j;
                        }
                        tL_channelParticipant.date = this.c;
                        tL_channelParticipant.flags |= 4;
                        tL_channelParticipant.rank = str;
                        arrayList.set(i3, tL_channelParticipant);
                    }
                } else if (tLObject instanceof ksb) {
                    ksb ksbVar = (ksb) tLObject;
                    if (i == 1) {
                        r8 = new TLObject();
                    } else {
                        r8 = new TLObject();
                    }
                    r8.user_id = ksbVar.user_id;
                    r8.date = ksbVar.date;
                    r8.inviter_id = ksbVar.inviter_id;
                    int indexOf = ig2Var.r.participants.participants.indexOf(ksbVar);
                    if (indexOf >= 0) {
                        ig2Var.r.participants.participants.set(indexOf, r8);
                    }
                    ig2Var.B0();
                }
                i3++;
            }
            if (i == 1 && !this.d) {
                this.e[0] = true;
            }
        } else if (i2 == 1 && i == 0) {
            ig2Var.H0(j);
        }
    }
}
