package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class el1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public el1(Object obj, Object obj2, boolean z, byte b) {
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
                cm.f3(new bn7((rl1) obj2, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, (byte) 6));
                return;
            case 1:
                cm.f3(new gh((bg2) obj2, this.b, tLObject, (TL_phone.getGroupParticipants) obj, (byte) 12));
                return;
            case 2:
                cm.f3(new bn7((mo3) obj2, tL_error, tLObject, (String) obj, this.b, (byte) 8));
                return;
            case 3:
                cm.f3(new gh((c24) obj2, tLObject, (String) obj, this.b, (byte) 16));
                return;
            case 4:
                cm.f3(new gh((rk5) obj2, tLObject, (TLRPC.ChatFull) obj, this.b, (byte) 20));
                return;
            case 5:
                fw6 fw6Var = (fw6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                cm.f3(new uv6(fw6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                cm.f3(new uv6(fw6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                return;
            case 6:
                cm.f3(new gh((l47) obj2, tL_error, tLObject, (String) obj, this.b));
                return;
            case 7:
                cm.f3(new gh((l47) obj2, tLObject, (SharedPreferences) obj, this.b, (byte) 26));
                return;
            case 8:
                ep7 ep7Var = (ep7) obj2;
                ep7Var.getClass();
                cm.f3(new gh(ep7Var, tLObject, this.b, (TLRPC.TL_contacts_getBlocked) obj, (byte) 28));
                return;
            case 9:
                cm.f3(new w37((ep7) obj2, z, (j18) obj, (byte) 2));
                return;
            case 10:
                cm.f3(new ho7((io7) obj2, (int[]) obj, tLObject, this.b, (byte) 0));
                return;
            case 11:
                cm.f3(new ho7((vz7) obj2, (String) obj, tLObject, this.b, (byte) 2));
                return;
            case 12:
                e08 e08Var = (e08) obj2;
                e08Var.getClass();
                cm.f3(new ho7((Object) e08Var, tLObject, (Object) ((so1) obj), this.b, (byte) 4));
                return;
            case 13:
                cm.f3(new bn7((p) obj2, tL_error, this.b, tLObject, (String) obj, (byte) 16));
                return;
            case 14:
                ica icaVar = (ica) obj2;
                String str = (String) obj;
                cu6 cu6Var = icaVar.h;
                ArrayList arrayList = icaVar.g;
                int i2 = icaVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    icaVar.n = str.toLowerCase();
                    ep7.s1(i2).k4(tL_channels_channelParticipants.users, false);
                    ep7.s1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    cu6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = ztc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long C1 = ug7.C1(channelParticipant.peer);
                        if (!z && C1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            cu6Var.k(C1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            default:
                cm.f3(new ho7((amb) obj2, tLObject, z, (ee) obj));
                return;
        }
    }

    public el1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
