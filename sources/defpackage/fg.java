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

    public fg(int i, d51 d51Var, nx0 nx0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = d51Var;
        this.e = nx0Var;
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
                gl.d3(new ge(tLObject, this.b, (d51) obj2, (nx0) obj, this.c, tL_error));
                return;
            case 1:
                gl.d3(new vy((kt0) obj2, (jt0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                oc2 oc2Var = (oc2) obj2;
                y57 y57Var = (y57) obj;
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
                    gl.d3(new jb7(oc2Var, y57Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                gl.d3(new vy((ot6) obj2, tLObject, this.b, (gfc) obj, this.c, (byte) 5));
                return;
            case 4:
                gl.d3(new ge((h77) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                return;
            case 5:
                ce7 ce7Var = (ce7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == ce7Var.p2) {
                    ce7Var.o2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs != null && !tL_messages_peerDialogs.dialogs.isEmpty()) {
                        ce7Var.getMessagesStorage().n1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        ce7Var.getMessagesStorage().e1(tL_messages_dialogs, 2);
                        gl.d3(new jb7(ce7Var, tL_help_promoData, tL_messages_peerDialogs, this.c, (byte) 1));
                    } else {
                        gl.d3(new s97(ce7Var, (byte) 29));
                    }
                    ce7Var.n2 = false;
                    return;
                }
                return;
            case 6:
                gl.d3(new y87((d51) obj2, (nx0[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                gl.d3(new vy((s8b) obj2, tLObject, this.b, (String) obj, this.c, (byte) 13));
                return;
        }
    }

    public fg(h77 h77Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = h77Var;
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
