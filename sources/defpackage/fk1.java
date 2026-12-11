package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class fk1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public fk1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        byte b = this.a;
        int i = 0;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                am.f3(new ig7((sk1) obj2, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, (byte) 6));
                return;
            case 1:
                am.f3(new eh((te2) obj2, this.b, tLObject, (TL_phone.getGroupParticipants) obj, (byte) 12));
                return;
            case 2:
                am.f3(new ig7((ll3) obj2, tL_error, tLObject, (String) obj, this.b, (byte) 8));
                return;
            case 3:
                am.f3(new eh((ry3) obj2, tLObject, (String) obj, this.b, (byte) 16));
                return;
            case 4:
                am.f3(new eh((xe5) obj2, tLObject, (TLRPC.ChatFull) obj, this.b, (byte) 20));
                return;
            case 5:
                zp6 zp6Var = (zp6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                am.f3(new op6(zp6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                am.f3(new op6(zp6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                return;
            case 6:
                am.f3(new eh((rx6) obj2, tL_error, tLObject, (String) obj, this.b));
                return;
            case 7:
                am.f3(new eh((rx6) obj2, tLObject, (SharedPreferences) obj, this.b, (byte) 26));
                return;
            case 8:
                li7 li7Var = (li7) obj2;
                li7Var.getClass();
                am.f3(new eh(li7Var, tLObject, this.b, (TLRPC.TL_contacts_getBlocked) obj, (byte) 28));
                return;
            case 9:
                am.f3(new jx6((li7) obj2, z, (m38) obj, (byte) 1));
                return;
            case 10:
                am.f3(new nh7((oh7) obj2, (int[]) obj, tLObject, this.b, (byte) 0));
                return;
            case 11:
                am.f3(new nh7((ss7) obj2, (String) obj, tLObject, this.b, (byte) 2));
                return;
            case 12:
                bt7 bt7Var = (bt7) obj2;
                bt7Var.getClass();
                am.f3(new nh7((Object) bt7Var, tLObject, (Object) ((yn1) obj), this.b, (byte) 4));
                return;
            case 13:
                am.f3(new ig7((p) obj2, tL_error, this.b, tLObject, (String) obj, (byte) 16));
                return;
            case 14:
                g3a g3aVar = (g3a) obj2;
                String str = (String) obj;
                vn6 vn6Var = g3aVar.h;
                ArrayList arrayList = g3aVar.g;
                int i2 = g3aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    g3aVar.n = str.toLowerCase();
                    li7.s1(i2).k4(tL_channels_channelParticipants.users, false);
                    li7.s1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    vn6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = djc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long C1 = ca7.C1(channelParticipant.peer);
                        if (!z && C1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            vn6Var.k(C1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            default:
                am.f3(new nh7((pcb) obj2, tLObject, z, (ce) obj));
                return;
        }
    }

    public fk1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
