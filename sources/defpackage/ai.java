package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ai implements RequestDelegate {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public ai(int i, z71 z71Var, d01 d01Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = z71Var;
        this.e = d01Var;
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
                an.h3(new cg(tLObject, this.b, (z71) obj2, (d01) obj, this.c, tL_error));
                return;
            case 1:
                an.h3(new k10((bw0) obj2, (aw0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                gg2 gg2Var = (gg2) obj2;
                vh7 vh7Var = (vh7) obj;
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
                    an.h3(new sn7(gg2Var, vh7Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                an.h3(new k10((q57) obj2, tLObject, this.b, (qhe) obj, this.c, (byte) 5));
                return;
            case 4:
                an.h3(new cg((fj7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                return;
            case 5:
                kq7 kq7Var = (kq7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == kq7Var.u2) {
                    kq7Var.t2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs != null && !tL_messages_peerDialogs.dialogs.isEmpty()) {
                        kq7Var.getMessagesStorage().r1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        kq7Var.getMessagesStorage().i1(tL_messages_dialogs, 2);
                        an.h3(new sn7(kq7Var, tL_help_promoData, tL_messages_peerDialogs, this.c, (byte) 1));
                    } else {
                        an.h3(new xn7(kq7Var, (byte) 3));
                    }
                    kq7Var.s2 = false;
                    return;
                }
                return;
            case 6:
                an.h3(new zk7((z71) obj2, (d01[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                an.h3(new k10((npb) obj2, tLObject, this.b, (String) obj, this.c, (byte) 12));
                return;
        }
    }

    public ai(fj7 fj7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = fj7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public ai(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public ai(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
