package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class d8c extends d6 {
    public final h8c a;

    public d8c(h8c h8cVar) {
        this.a = h8cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        bvb bvbVar;
        bvb bvbVar2;
        int i3;
        String obj;
        int i4;
        h8c h8cVar = this.a;
        if (i == -1) {
            h8cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (h8cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = h8cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) h8cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                bm.C3(h8cVar.e);
            } else if (!h8cVar.r) {
                de deVar = new de(3, null, h8cVar.getParentActivity());
                deVar.r(500L);
                h8cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = h8cVar.getMessagesController().j1(h8cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = h8cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = h8cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) h8cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new iw8(this, obj, deVar, (byte) 28));
            }
        } else if (i == 2) {
            if (h8cVar.e.getText() != null) {
                str = h8cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) h8cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                bm.C3(h8cVar.e);
                return;
            }
            if (!h8cVar.x.title.equals(str) || h8cVar.x.icon_emoji_id != h8cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = h8cVar.getMessagesController().j1(h8cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = h8cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = h8cVar.x.icon_emoji_id;
                long j3 = h8cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) h8cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new eh2((byte) 0));
            }
            if (h8cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = h8cVar.x;
                if (tL_forumTopic2.id == 1 && (!bvbVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = h8cVar.getMessagesController().j1(h8cVar.a);
                    tL_messages_editForumTopic2.topic_id = h8cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !h8cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) h8cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new eh2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = h8cVar.x;
            long j4 = h8cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (h8cVar.d != null) {
                tL_forumTopic3.hidden = !bvbVar2.d.h;
            }
            b9c b9cVar = h8cVar.getMessagesController().j4;
            long j5 = h8cVar.a;
            b9cVar.getMessagesStorage().l2(j5, h8cVar.x, 35);
            b9cVar.y(-j5, true);
            h8cVar.finishFragment();
        }
    }
}
