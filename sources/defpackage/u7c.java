package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class u7c extends d6 {
    public final y7c a;

    public u7c(y7c y7cVar) {
        this.a = y7cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        sub subVar;
        sub subVar2;
        int i3;
        String obj;
        int i4;
        y7c y7cVar = this.a;
        if (i == -1) {
            y7cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (y7cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = y7cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) y7cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                bm.C3(y7cVar.e);
            } else if (!y7cVar.r) {
                de deVar = new de(3, null, y7cVar.getParentActivity());
                deVar.r(500L);
                y7cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = y7cVar.getMessagesController().j1(y7cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = y7cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = y7cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) y7cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new ew8(this, obj, deVar, (byte) 28));
            }
        } else if (i == 2) {
            if (y7cVar.e.getText() != null) {
                str = y7cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) y7cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                bm.C3(y7cVar.e);
                return;
            }
            if (!y7cVar.x.title.equals(str) || y7cVar.x.icon_emoji_id != y7cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = y7cVar.getMessagesController().j1(y7cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = y7cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = y7cVar.x.icon_emoji_id;
                long j3 = y7cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) y7cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new eh2((byte) 0));
            }
            if (y7cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = y7cVar.x;
                if (tL_forumTopic2.id == 1 && (!subVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = y7cVar.getMessagesController().j1(y7cVar.a);
                    tL_messages_editForumTopic2.topic_id = y7cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !y7cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) y7cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new eh2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = y7cVar.x;
            long j4 = y7cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (y7cVar.d != null) {
                tL_forumTopic3.hidden = !subVar2.d.h;
            }
            s8c s8cVar = y7cVar.getMessagesController().j4;
            long j5 = y7cVar.a;
            s8cVar.getMessagesStorage().k2(j5, y7cVar.x, 35);
            s8cVar.y(-j5, true);
            y7cVar.finishFragment();
        }
    }
}
