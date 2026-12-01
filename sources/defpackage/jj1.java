package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class jj1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public jj1(Object obj, Object obj2, boolean z, byte b) {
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
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                gl.d3(new ge7((wj1) obj2, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, (byte) 6));
                return;
            case 1:
                gl.d3(new kg((yd2) obj2, this.b, tLObject, (TL_phone.getGroupParticipants) obj, (byte) 12));
                return;
            case 2:
                gl.d3(new ge7((jk3) obj2, tL_error, tLObject, (String) obj, this.b, (byte) 8));
                return;
            case 3:
                gl.d3(new kg((px3) obj2, tLObject, (String) obj, this.b, (byte) 16));
                return;
            case 4:
                gl.d3(new kg((jc5) obj2, tLObject, (TLRPC.ChatFull) obj, this.b, (byte) 20));
                return;
            case 5:
                in6 in6Var = (in6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                gl.d3(new xm6(in6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                gl.d3(new xm6(in6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                return;
            case 6:
                gl.d3(new kg((nv6) obj2, tL_error, tLObject, (String) obj, this.b));
                return;
            case 7:
                gl.d3(new kg((nv6) obj2, tLObject, (SharedPreferences) obj, this.b, (byte) 27));
                return;
            case 8:
                fg7 fg7Var = (fg7) obj2;
                fg7Var.getClass();
                gl.d3(new kg(fg7Var, tLObject, this.b, (TLRPC.TL_contacts_getBlocked) obj, (byte) 29));
                return;
            case 9:
                gl.d3(new we7((jf7) obj2, (int[]) obj, tLObject, this.b, (byte) 1));
                return;
            case 10:
                qq7 qq7Var = (qq7) obj2;
                qq7Var.getClass();
                gl.d3(new we7(qq7Var, tLObject, (dn1) obj, this.b, (byte) 3));
                return;
            case 11:
                gl.d3(new ge7((p) obj2, tL_error, this.b, tLObject, (String) obj, (byte) 16));
                return;
            case 12:
                m0a m0aVar = (m0a) obj2;
                String str = (String) obj;
                fl6 fl6Var = m0aVar.h;
                ArrayList arrayList = m0aVar.g;
                int i2 = m0aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    m0aVar.n = str.toLowerCase();
                    fg7.s1(i2).j4(tL_channels_channelParticipants.users, false);
                    fg7.s1(i2).c4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    fl6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = dgc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long B1 = z77.B1(channelParticipant.peer);
                        if (!this.b && B1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            fl6Var.k(B1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 13:
                gl.d3(new we7((a2b) obj2, (int[]) obj, tLObject, this.b, (byte) 15));
                return;
            default:
                gl.d3(new we7((j9b) obj2, tLObject, this.b, (hd) obj, (byte) 16));
                return;
        }
    }

    public jj1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
