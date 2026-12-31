package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class fu8 implements Runnable {
    public final byte a;
    public final ProfileActivity b;
    public final jxb c;
    public final TLObject d;
    public final w2e e;

    public fu8(ProfileActivity profileActivity, jxb jxbVar, TLObject tLObject, w2e w2eVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = jxbVar;
        this.d = tLObject;
        this.e = w2eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                ProfileActivity profileActivity = this.b;
                if (this.c == null) {
                    ihd ihdVar = (ihd) this.d;
                    profileActivity.getMessagesController().o4(ihdVar.users, false);
                    profileActivity.getMessagesController().h4(ihdVar.chats, false);
                    if (ihdVar.users.size() < 200) {
                        profileActivity.G1 = true;
                    }
                    if (this.e.offset == 0) {
                        profileActivity.F1.b();
                        profileActivity.y2.participants = new rsb();
                        profileActivity.getMessagesStorage().s1(ihdVar.users, ihdVar.chats, true, true);
                        wi7 messagesStorage = profileActivity.getMessagesStorage();
                        messagesStorage.a.b(new di7(messagesStorage, profileActivity.i1, ihdVar.participants, (byte) 6));
                    }
                    for (int i = 0; i < ihdVar.participants.size(); i++) {
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                        TLRPC.ChannelParticipant channelParticipant = ihdVar.participants.get(i);
                        tL_chatChannelParticipant.channelParticipant = channelParticipant;
                        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
                        long G1 = z77.G1(channelParticipant.peer);
                        tL_chatChannelParticipant.user_id = G1;
                        tL_chatChannelParticipant.date = tL_chatChannelParticipant.channelParticipant.date;
                        if (profileActivity.F1.h(G1) < 0) {
                            lqb lqbVar = profileActivity.y2;
                            if (lqbVar.participants == null) {
                                lqbVar.participants = new rsb();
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
                profileActivity2.getNotificationCenter().d(new fu8(profileActivity2, this.c, this.d, this.e, (byte) 0));
                return;
        }
    }
}
