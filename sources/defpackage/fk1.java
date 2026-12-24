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
        int i = 0;
        switch (this.a) {
            case 0:
                bm.g3(new oi7((sk1) this.c, tL_error, tLObject, (TwoStepVerificationActivity) this.d, this.b, (byte) 6));
                return;
            case 1:
                bm.g3(new fh((ze2) this.c, this.b, tLObject, (TLMethod_phone_getGroupParticipants) this.d, (byte) 12));
                return;
            case 2:
                bm.g3(new oi7((yl3) this.c, tL_error, tLObject, (String) this.d, this.b, (byte) 8));
                return;
            case 3:
                bm.g3(new fh((hz3) this.c, tLObject, (String) this.d, this.b, (byte) 16));
                return;
            case 4:
                bm.g3(new fh((jg5) this.c, tLObject, (TLRPC.ChatFull) this.d, this.b, (byte) 20));
                return;
            case 5:
                or6 or6Var = (or6) this.c;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                bm.g3(new dr6(or6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                bm.g3(new dr6(or6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
                return;
            case 6:
                bm.g3(new fh((uz6) this.c, tL_error, tLObject, (String) this.d, this.b));
                return;
            case 7:
                bm.g3(new fh((uz6) this.c, tLObject, (SharedPreferences) this.d, this.b, (byte) 26));
                return;
            case 8:
                pk7 pk7Var = (pk7) this.c;
                pk7Var.getClass();
                bm.g3(new fh(pk7Var, tLObject, this.b, (TLMethod_contacts_getBlocked) this.d, (byte) 28));
                return;
            case 9:
                bm.g3(new kz6((pk7) this.c, this.b, (b08) this.d, (byte) 1));
                return;
            case 10:
                bm.g3(new sj7((tj7) this.c, (int[]) this.d, tLObject, this.b, (byte) 0));
                return;
            case 11:
                bm.g3(new sj7((yu7) this.c, (String) this.d, tLObject, this.b, (byte) 2));
                return;
            case 12:
                hv7 hv7Var = (hv7) this.c;
                boolean z2 = this.b;
                hv7Var.getClass();
                bm.g3(new sj7((Object) hv7Var, tLObject, (Object) ((tn1) this.d), z2, (byte) 4));
                return;
            case 13:
                bm.g3(new oi7((p) this.c, tL_error, this.b, tLObject, (String) this.d, (byte) 16));
                return;
            case 14:
                m6a m6aVar = (m6a) this.c;
                String str = (String) this.d;
                boolean z3 = this.b;
                kp6 kp6Var = m6aVar.h;
                ArrayList arrayList = m6aVar.g;
                int i2 = m6aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    m6aVar.n = str.toLowerCase();
                    pk7.u1(i2).m4(tL_channels_channelParticipants.users, false);
                    pk7.u1(i2).f4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    kp6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = znc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long F1 = fc7.F1(channelParticipant.peer);
                        if (!z3 && F1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            kp6Var.k(F1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 15:
                Utilities.d.b(new oi7((swa) this.c, this.b, tLObject, tL_error, (owa) this.d));
                return;
            default:
                bm.g3(new sj7((cgb) this.c, tLObject, this.b, (de) this.d));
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
