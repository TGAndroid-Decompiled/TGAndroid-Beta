package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class ck1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ck1(Object obj, Object obj2, boolean z, byte b) {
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
                ul.e3(new pf7((pk1) obj2, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, (byte) 6));
                return;
            case 1:
                ul.e3(new zg((qe2) obj2, this.b, tLObject, (TL_phone.getGroupParticipants) obj, (byte) 12));
                return;
            case 2:
                ul.e3(new pf7((il3) obj2, tL_error, tLObject, (String) obj, this.b, (byte) 8));
                return;
            case 3:
                ul.e3(new zg((py3) obj2, tLObject, (String) obj, this.b, (byte) 16));
                return;
            case 4:
                ul.e3(new zg((td5) obj2, tLObject, (TLRPC.ChatFull) obj, this.b, (byte) 20));
                return;
            case 5:
                to6 to6Var = (to6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                ul.e3(new io6(to6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                ul.e3(new io6(to6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                return;
            case 6:
                ul.e3(new zg((yw6) obj2, tL_error, tLObject, (String) obj, this.b));
                return;
            case 7:
                ul.e3(new zg((yw6) obj2, tLObject, (SharedPreferences) obj, this.b, (byte) 27));
                return;
            case 8:
                qh7 qh7Var = (qh7) obj2;
                qh7Var.getClass();
                ul.e3(new zg(qh7Var, tLObject, this.b, (TLRPC.TL_contacts_getBlocked) obj, (byte) 29));
                return;
            case 9:
                ul.e3(new jw6((qh7) obj2, z, (b58) obj, (byte) 2));
                return;
            case 10:
                ul.e3(new hg7((ug7) obj2, (int[]) obj, tLObject, this.b, (byte) 1));
                return;
            case 11:
                ul.e3(new hg7((yr7) obj2, (String) obj, tLObject, this.b, (byte) 3));
                return;
            case 12:
                hs7 hs7Var = (hs7) obj2;
                hs7Var.getClass();
                ul.e3(new hg7(hs7Var, tLObject, (wn1) obj, this.b, (byte) 5));
                return;
            case 13:
                ul.e3(new pf7((p) obj2, tL_error, this.b, tLObject, (String) obj, (byte) 16));
                return;
            case 14:
                u2a u2aVar = (u2a) obj2;
                String str = (String) obj;
                qm6 qm6Var = u2aVar.h;
                ArrayList arrayList = u2aVar.g;
                int i2 = u2aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    u2aVar.n = str.toLowerCase();
                    qh7.s1(i2).k4(tL_channels_channelParticipants.users, false);
                    qh7.s1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    qm6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = uic.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long C1 = k97.C1(channelParticipant.peer);
                        if (!z && C1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            qm6Var.k(C1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            default:
                ul.e3(new hg7((xbb) obj2, tLObject, this.b, (wd) obj, (byte) 17));
                return;
        }
    }

    public ck1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
