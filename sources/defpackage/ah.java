package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ah implements RequestDelegate {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public ah(int i, o61 o61Var, vy0 vy0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = o61Var;
        this.e = vy0Var;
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
                bm.f3(new bf(tLObject, this.b, (o61) obj2, (vy0) obj, this.c, tL_error));
                return;
            case 1:
                bm.f3(new g00((tu0) obj2, (su0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                ie2 ie2Var = (ie2) obj2;
                ab7 ab7Var = (ab7) obj;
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
                    bm.f3(new rg7(ie2Var, ab7Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                bm.f3(new g00((py6) obj2, tLObject, this.b, (xmc) obj, this.c, (byte) 5));
                return;
            case 4:
                bm.f3(new bf((lc7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                return;
            case 5:
                lj7 lj7Var = (lj7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == lj7Var.r2) {
                    lj7Var.q2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs != null && !tL_messages_peerDialogs.dialogs.isEmpty()) {
                        lj7Var.getMessagesStorage().q1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        lj7Var.getMessagesStorage().h1(tL_messages_dialogs, 2);
                        bm.f3(new rg7(lj7Var, tL_help_promoData, tL_messages_peerDialogs, this.c, (byte) 1));
                    } else {
                        bm.f3(new xg7(lj7Var, (byte) 1));
                    }
                    lj7Var.p2 = false;
                    return;
                }
                return;
            case 6:
                bm.f3(new ge7((o61) obj2, (vy0[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                bm.f3(new g00((bgb) obj2, tLObject, this.b, (String) obj, this.c, (byte) 12));
                return;
        }
    }

    public ah(lc7 lc7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = lc7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public ah(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public ah(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
