package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ng implements RequestDelegate {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public ng(int i, a61 a61Var, ky0 ky0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = a61Var;
        this.e = ky0Var;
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
                ol.d3(new oe(tLObject, this.b, (a61) obj2, (ky0) obj, this.c, tL_error));
                return;
            case 1:
                ol.d3(new uz((iu0) obj2, (hu0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                vd2 vd2Var = (vd2) obj2;
                s87 s87Var = (s87) obj;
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
                    ol.d3(new ee7(vd2Var, s87Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                ol.d3(new uz((gw6) obj2, tLObject, this.b, (pic) obj, this.c, (byte) 5));
                return;
            case 4:
                ol.d3(new oe((ca7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                return;
            case 5:
                yg7 yg7Var = (yg7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == yg7Var.p2) {
                    yg7Var.o2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs != null && !tL_messages_peerDialogs.dialogs.isEmpty()) {
                        yg7Var.getMessagesStorage().n1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        yg7Var.getMessagesStorage().e1(tL_messages_dialogs, 2);
                        ol.d3(new ee7(yg7Var, tL_help_promoData, tL_messages_peerDialogs, this.c, (byte) 1));
                    } else {
                        ol.d3(new nc7(yg7Var, (byte) 29));
                    }
                    yg7Var.n2 = false;
                    return;
                }
                return;
            case 6:
                ol.d3(new tb7((a61) obj2, (ky0[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                ol.d3(new uz((wbb) obj2, tLObject, this.b, (String) obj, this.c, (byte) 13));
                return;
        }
    }

    public ng(ca7 ca7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = ca7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public ng(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public ng(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
