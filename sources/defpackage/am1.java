package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_getBlocked;
import org.telegram.tlgen.TLMethod_phone_getGroupParticipants;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class am1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public am1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i = 0;
        switch (this.a) {
            case 0:
                cn.g3(new bo7((nm1) this.c, tL_error, tLObject, (TwoStepVerificationActivity) this.d, this.b, (byte) 6));
                return;
            case 1:
                cn.g3(new gi((dh2) this.c, this.b, tLObject, (TLMethod_phone_getGroupParticipants) this.d, (byte) 12));
                return;
            case 2:
                cn.g3(new bo7((pp3) this.c, tL_error, tLObject, (String) this.d, this.b, (byte) 8));
                return;
            case 3:
                cn.g3(new gi((i34) this.c, tLObject, (String) this.d, this.b, (byte) 16));
                return;
            case 4:
                cn.g3(new gi((ul5) this.c, tLObject, (TLRPC.ChatFull) this.d, this.b, (byte) 20));
                return;
            case 5:
                nx6 nx6Var = (nx6) this.c;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                cn.g3(new cx6(nx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                cn.g3(new cx6(nx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
                return;
            case 6:
                cn.g3(new gi((i57) this.c, tL_error, tLObject, (String) this.d, this.b));
                return;
            case 7:
                cn.g3(new gi((i57) this.c, tLObject, (SharedPreferences) this.d, this.b, (byte) 26));
                return;
            case 8:
                cq7 cq7Var = (cq7) this.c;
                cq7Var.getClass();
                cn.g3(new gi(cq7Var, tLObject, this.b, (TLMethod_contacts_getBlocked) this.d, (byte) 28));
                return;
            case 9:
                cn.g3(new r47((cq7) this.c, this.b, (t18) this.d, (byte) 2));
                return;
            case 10:
                cn.g3(new fp7((gp7) this.c, (int[]) this.d, tLObject, this.b, (byte) 0));
                return;
            case 11:
                cn.g3(new fp7((u08) this.c, (String) this.d, tLObject, this.b, (byte) 2));
                return;
            case 12:
                d18 d18Var = (d18) this.c;
                boolean z2 = this.b;
                d18Var.getClass();
                cn.g3(new fp7((Object) d18Var, tLObject, (Object) ((op1) this.d), z2, (byte) 4));
                return;
            case 13:
                cn.g3(new bo7((p) this.c, tL_error, this.b, tLObject, (String) this.d, (byte) 16));
                return;
            case 14:
                wca wcaVar = (wca) this.c;
                String str = (String) this.d;
                boolean z3 = this.b;
                jv6 jv6Var = wcaVar.h;
                ArrayList arrayList = wcaVar.g;
                int i2 = wcaVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    wcaVar.n = str.toLowerCase();
                    cq7.w1(i2).p4(tL_channels_channelParticipants.users, false);
                    cq7.w1(i2).i4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    jv6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = yuc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long F1 = qh7.F1(channelParticipant.peer);
                        if (!z3 && F1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            jv6Var.k(F1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 15:
                Utilities.d.b(new bo7((k3b) this.c, this.b, tLObject, tL_error, (f3b) this.d));
                return;
            default:
                cn.g3(new fp7((ymb) this.c, tLObject, this.b, (ef) this.d));
                return;
        }
    }

    public am1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
