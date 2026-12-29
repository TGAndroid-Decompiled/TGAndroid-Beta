package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class iz8 implements Runnable {
    public final byte a;
    public final ProfileActivity b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final utd e;

    public iz8(ProfileActivity profileActivity, TLRPC.TL_error tL_error, TLObject tLObject, utd utdVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = tL_error;
        this.d = tLObject;
        this.e = utdVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                ProfileActivity profileActivity = this.b;
                if (this.c == null) {
                    g9d g9dVar = (g9d) this.d;
                    profileActivity.getMessagesController().o4(g9dVar.users, false);
                    profileActivity.getMessagesController().h4(g9dVar.chats, false);
                    if (g9dVar.users.size() < 200) {
                        profileActivity.G1 = true;
                    }
                    if (this.e.offset == 0) {
                        profileActivity.F1.b();
                        profileActivity.y2.participants = new tyb();
                        profileActivity.getMessagesStorage().s1(g9dVar.users, g9dVar.chats, true, true);
                        cn7 messagesStorage = profileActivity.getMessagesStorage();
                        messagesStorage.a.b(new im7(messagesStorage, profileActivity.i1, g9dVar.participants, (byte) 6));
                    }
                    for (int i = 0; i < g9dVar.participants.size(); i++) {
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                        TLRPC.ChannelParticipant channelParticipant = g9dVar.participants.get(i);
                        tL_chatChannelParticipant.channelParticipant = channelParticipant;
                        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
                        long G1 = dc7.G1(channelParticipant.peer);
                        tL_chatChannelParticipant.user_id = G1;
                        tL_chatChannelParticipant.date = tL_chatChannelParticipant.channelParticipant.date;
                        if (profileActivity.F1.h(G1) < 0) {
                            dxb dxbVar = profileActivity.y2;
                            if (dxbVar.participants == null) {
                                dxbVar.participants = new tyb();
                            }
                            profileActivity.y2.participants.participants.add(tL_chatChannelParticipant);
                            profileActivity.F1.k(tL_chatChannelParticipant.user_id, tL_chatChannelParticipant);
                        }
                    }
                }
                profileActivity.E1 = false;
                profileActivity.G3();
                profileActivity.w4(true, false);
                return;
            default:
                RectF rectF2 = ProfileActivity.o7;
                ProfileActivity profileActivity2 = this.b;
                profileActivity2.getNotificationCenter().d(new iz8(profileActivity2, this.c, this.d, this.e, (byte) 0));
                return;
        }
    }
}
