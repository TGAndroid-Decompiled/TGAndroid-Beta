package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class bh implements RequestDelegate {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public bh(int i, f71 f71Var, jz0 jz0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = f71Var;
        this.e = jz0Var;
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
                cm.f3(new cf(tLObject, this.b, (f71) obj2, (jz0) obj, this.c, tL_error));
                return;
            case 1:
                cm.f3(new m00((hv0) obj2, (gv0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                lf2 lf2Var = (lf2) obj2;
                ug7 ug7Var = (ug7) obj;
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
                    cm.f3(new jm7(lf2Var, ug7Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                cm.f3(new m00((l47) obj2, tLObject, this.b, (yvc) obj, this.c, (byte) 5));
                return;
            case 4:
                cm.f3(new cf((di7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                return;
            case 5:
                ep7 ep7Var = (ep7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == ep7Var.u2) {
                    ep7Var.t2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs != null && !tL_messages_peerDialogs.dialogs.isEmpty()) {
                        ep7Var.getMessagesStorage().q1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        ep7Var.getMessagesStorage().h1(tL_messages_dialogs, 2);
                        cm.f3(new jm7(ep7Var, tL_help_promoData, tL_messages_peerDialogs, this.c, (byte) 1));
                    } else {
                        cm.f3(new pm7(ep7Var, (byte) 1));
                    }
                    ep7Var.s2 = false;
                    return;
                }
                return;
            case 6:
                cm.f3(new zj7((f71) obj2, (jz0[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                cm.f3(new m00((vnb) obj2, tLObject, this.b, (String) obj, this.c, (byte) 12));
                return;
        }
    }

    public bh(di7 di7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = di7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public bh(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public bh(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
