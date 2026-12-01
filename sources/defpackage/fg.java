package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class fg implements RequestDelegate {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public fg(int i, o51 o51Var, yx0 yx0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = o51Var;
        this.e = yx0Var;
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
                gl.d3(new ge(tLObject, this.b, (o51) obj2, (yx0) obj, this.c, tL_error));
                return;
            case 1:
                gl.d3(new hz((wt0) obj2, (vt0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                id2 id2Var = (id2) obj2;
                z77 z77Var = (z77) obj;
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
                    gl.d3(new md7(id2Var, z77Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                gl.d3(new hz((nv6) obj2, tLObject, this.b, (vhc) obj, this.c, (byte) 5));
                return;
            case 4:
                gl.d3(new ge((j97) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                return;
            case 5:
                fg7 fg7Var = (fg7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == fg7Var.p2) {
                    fg7Var.o2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs != null && !tL_messages_peerDialogs.dialogs.isEmpty()) {
                        fg7Var.getMessagesStorage().n1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        fg7Var.getMessagesStorage().e1(tL_messages_dialogs, 2);
                        gl.d3(new md7(fg7Var, tL_help_promoData, tL_messages_peerDialogs, this.c, (byte) 1));
                    } else {
                        gl.d3(new vb7(fg7Var, (byte) 29));
                    }
                    fg7Var.n2 = false;
                    return;
                }
                return;
            case 6:
                gl.d3(new bb7((o51) obj2, (yx0[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                gl.d3(new hz((ebb) obj2, tLObject, this.b, (String) obj, this.c, (byte) 13));
                return;
        }
    }

    public fg(j97 j97Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = j97Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public fg(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public fg(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
