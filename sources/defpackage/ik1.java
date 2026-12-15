package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class ik1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ik1(Object obj, Object obj2, boolean z, byte b) {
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
                bm.f3(new ih7((vk1) obj2, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, (byte) 6));
                return;
            case 1:
                bm.f3(new fh((ze2) obj2, this.b, tLObject, (TL_phone.getGroupParticipants) obj, (byte) 12));
                return;
            case 2:
                bm.f3(new ih7((zl3) obj2, tL_error, tLObject, (String) obj, this.b, (byte) 8));
                return;
            case 3:
                bm.f3(new fh((hz3) obj2, tLObject, (String) obj, this.b, (byte) 16));
                return;
            case 4:
                bm.f3(new fh((uf5) obj2, tLObject, (TLRPC.ChatFull) obj, this.b, (byte) 20));
                return;
            case 5:
                vq6 vq6Var = (vq6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                bm.f3(new kq6(vq6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                bm.f3(new kq6(vq6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                return;
            case 6:
                bm.f3(new fh((py6) obj2, tL_error, tLObject, (String) obj, this.b));
                return;
            case 7:
                bm.f3(new fh((py6) obj2, tLObject, (SharedPreferences) obj, this.b, (byte) 26));
                return;
            case 8:
                lj7 lj7Var = (lj7) obj2;
                lj7Var.getClass();
                bm.f3(new fh(lj7Var, tLObject, this.b, (TLRPC.TL_contacts_getBlocked) obj, (byte) 28));
                return;
            case 9:
                bm.f3(new hy6((lj7) obj2, z, (g28) obj, (byte) 1));
                return;
            case 10:
                bm.f3(new ni7((oi7) obj2, (int[]) obj, tLObject, this.b, (byte) 0));
                return;
            case 11:
                bm.f3(new ni7((st7) obj2, (String) obj, tLObject, this.b, (byte) 2));
                return;
            case 12:
                bu7 bu7Var = (bu7) obj2;
                bu7Var.getClass();
                bm.f3(new ni7((Object) bu7Var, tLObject, (Object) ((xn1) obj), this.b, (byte) 4));
                return;
            case 13:
                bm.f3(new ih7((p) obj2, tL_error, this.b, tLObject, (String) obj, (byte) 16));
                return;
            case 14:
                p4a p4aVar = (p4a) obj2;
                String str = (String) obj;
                to6 to6Var = p4aVar.h;
                ArrayList arrayList = p4aVar.g;
                int i2 = p4aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    p4aVar.n = str.toLowerCase();
                    lj7.s1(i2).k4(tL_channels_channelParticipants.users, false);
                    lj7.s1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    to6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = dlc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long C1 = ab7.C1(channelParticipant.peer);
                        if (!z && C1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            to6Var.k(C1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            default:
                bm.f3(new ni7((eeb) obj2, tLObject, z, (de) obj));
                return;
        }
    }

    public ik1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
