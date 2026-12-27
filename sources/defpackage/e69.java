package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class e69 implements Runnable {
    public final byte a;
    public final ProfileActivity b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final wyc e;

    public e69(ProfileActivity profileActivity, TLRPC.TL_error tL_error, TLObject tLObject, wyc wycVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = tL_error;
        this.d = tLObject;
        this.e = wycVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                ProfileActivity profileActivity = this.b;
                if (this.c == null) {
                    pic picVar = (pic) this.d;
                    profileActivity.getMessagesController().q4(picVar.users, false);
                    profileActivity.getMessagesController().j4(picVar.chats, false);
                    if (picVar.users.size() < 200) {
                        profileActivity.G1 = true;
                    }
                    if (this.e.offset == 0) {
                        profileActivity.F1.b();
                        profileActivity.y2.participants = new TLRPC.TL_chatParticipants();
                        profileActivity.getMessagesStorage().r1(picVar.users, picVar.chats, true, true);
                        at7 messagesStorage = profileActivity.getMessagesStorage();
                        messagesStorage.a.b(new hs7(messagesStorage, profileActivity.i1, picVar.participants, (byte) 6));
                    }
                    for (int i = 0; i < picVar.participants.size(); i++) {
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                        TLRPC.ChannelParticipant channelParticipant = picVar.participants.get(i);
                        tL_chatChannelParticipant.channelParticipant = channelParticipant;
                        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
                        long F1 = vh7.F1(channelParticipant.peer);
                        tL_chatChannelParticipant.user_id = F1;
                        tL_chatChannelParticipant.date = tL_chatChannelParticipant.channelParticipant.date;
                        if (profileActivity.F1.h(F1) < 0) {
                            TLRPC.ChatFull chatFull = profileActivity.y2;
                            if (chatFull.participants == null) {
                                chatFull.participants = new TLRPC.TL_chatParticipants();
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
                profileActivity2.getNotificationCenter().d(new e69(profileActivity2, this.c, this.d, this.e, (byte) 0));
                return;
        }
    }
}
