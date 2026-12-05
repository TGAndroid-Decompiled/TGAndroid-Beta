package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class og implements RequestDelegate {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public og(int i, b61 b61Var, ly0 ly0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = b61Var;
        this.e = ly0Var;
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
                pl.e3(new pe(tLObject, this.b, (b61) obj2, (ly0) obj, this.c, tL_error));
                return;
            case 1:
                pl.e3(new vz((ju0) obj2, (iu0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                vd2 vd2Var = (vd2) obj2;
                e97 e97Var = (e97) obj;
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
                    pl.e3(new ke7(vd2Var, e97Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                pl.e3(new vz((sw6) obj2, tLObject, this.b, (fkc) obj, this.c, (byte) 5));
                return;
            case 4:
                pl.e3(new pe((oa7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                return;
            case 5:
                kh7 kh7Var = (kh7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == kh7Var.r2) {
                    kh7Var.q2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs != null && !tL_messages_peerDialogs.dialogs.isEmpty()) {
                        kh7Var.getMessagesStorage().o1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        kh7Var.getMessagesStorage().f1(tL_messages_dialogs, 2);
                        pl.e3(new ke7(kh7Var, tL_help_promoData, tL_messages_peerDialogs, this.c, (byte) 1));
                    } else {
                        pl.e3(new ye7(kh7Var, (byte) 1));
                    }
                    kh7Var.p2 = false;
                    return;
                }
                return;
            case 6:
                pl.e3(new fc7((b61) obj2, (ly0[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                pl.e3(new vz((mdb) obj2, tLObject, this.b, (String) obj, this.c, (byte) 13));
                return;
        }
    }

    public og(oa7 oa7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = oa7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public og(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public og(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
