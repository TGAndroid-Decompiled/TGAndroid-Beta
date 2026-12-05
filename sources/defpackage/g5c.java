package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class g5c extends d6 {
    public final k5c a;

    public g5c(k5c k5cVar) {
        this.a = k5cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        gsb gsbVar;
        gsb gsbVar2;
        int i3;
        String obj;
        int i4;
        k5c k5cVar = this.a;
        if (i == -1) {
            k5cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (k5cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = k5cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) k5cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                pl.B3(k5cVar.e);
            } else if (!k5cVar.r) {
                qd qdVar = new qd(3, null, k5cVar.getParentActivity());
                qdVar.q(500L);
                k5cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = k5cVar.getMessagesController().j1(k5cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = k5cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = k5cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) k5cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new du8(this, obj, qdVar, (byte) 27));
            }
        } else if (i == 2) {
            if (k5cVar.e.getText() != null) {
                str = k5cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) k5cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                pl.B3(k5cVar.e);
                return;
            }
            if (!k5cVar.x.title.equals(str) || k5cVar.x.icon_emoji_id != k5cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = k5cVar.getMessagesController().j1(k5cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = k5cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = k5cVar.x.icon_emoji_id;
                long j3 = k5cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) k5cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new ng2((byte) 0));
            }
            if (k5cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = k5cVar.x;
                if (tL_forumTopic2.id == 1 && (!gsbVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = k5cVar.getMessagesController().j1(k5cVar.a);
                    tL_messages_editForumTopic2.topic_id = k5cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !k5cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) k5cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new ng2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = k5cVar.x;
            long j4 = k5cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (k5cVar.d != null) {
                tL_forumTopic3.hidden = !gsbVar2.d.h;
            }
            e6c e6cVar = k5cVar.getMessagesController().j4;
            long j5 = k5cVar.a;
            e6cVar.getMessagesStorage().i2(j5, k5cVar.x, 35);
            e6cVar.y(-j5, true);
            k5cVar.finishFragment();
        }
    }
}
