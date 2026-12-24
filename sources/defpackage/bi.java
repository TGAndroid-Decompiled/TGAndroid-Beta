package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class bi implements RequestDelegate {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public bi(int i, f81 f81Var, i01 i01Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = f81Var;
        this.e = i01Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                cn.g3(new dg(tLObject, this.b, (f81) obj2, (i01) obj, this.c, tL_error));
                return;
            case 1:
                cn.g3(new m10((gw0) obj2, (fw0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                pg2 pg2Var = (pg2) obj2;
                fi7 fi7Var = (fi7) obj;
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    if (tL_stories_stories.stories.size() > 0) {
                        storyItem = tL_stories_stories.stories.get(0);
                    } else {
                        storyItem = null;
                    }
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    cn.g3(new qn7(pg2Var, fi7Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                cn.g3(new m10((x57) obj2, tLObject, this.b, (kyc) obj, this.c, (byte) 5));
                return;
            case 4:
                cn.g3(new dg((oj7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                return;
            case 5:
                pq7 pq7Var = (pq7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == pq7Var.u2) {
                    pq7Var.t2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs != null && !tL_messages_peerDialogs.dialogs.isEmpty()) {
                        pq7Var.getMessagesStorage().q1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        pq7Var.getMessagesStorage().h1(tL_messages_dialogs, 2);
                        cn.g3(new qn7(pq7Var, tL_help_promoData, tL_messages_peerDialogs, this.c, (byte) 1));
                    } else {
                        cn.g3(new co7(pq7Var, (byte) 3));
                    }
                    pq7Var.s2 = false;
                    return;
                }
                return;
            case 6:
                cn.g3(new ll7((f81) obj2, (i01[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                cn.g3(new m10((upb) obj2, tLObject, this.b, (String) obj, this.c, (byte) 12));
                return;
        }
    }

    public bi(oj7 oj7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = oj7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public bi(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public bi(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
