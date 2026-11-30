package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class q1c extends d6 {
    public final u1c a;

    public q1c(u1c u1cVar) {
        this.a = u1cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        sob sobVar;
        sob sobVar2;
        int i3;
        String obj;
        int i4;
        u1c u1cVar = this.a;
        if (i == -1) {
            u1cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (u1cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = u1cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) u1cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                hl.A3(u1cVar.e);
            } else if (!u1cVar.r) {
                id idVar = new id(3, null, u1cVar.getParentActivity());
                idVar.q(500L);
                u1cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = u1cVar.getMessagesController().j1(u1cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = u1cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = u1cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) u1cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new yq8(this, obj, idVar, (byte) 26));
            }
        } else if (i == 2) {
            if (u1cVar.e.getText() != null) {
                str = u1cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) u1cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                hl.A3(u1cVar.e);
                return;
            }
            if (!u1cVar.x.title.equals(str) || u1cVar.x.icon_emoji_id != u1cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = u1cVar.getMessagesController().j1(u1cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = u1cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = u1cVar.x.icon_emoji_id;
                long j3 = u1cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) u1cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new hf2((byte) 0));
            }
            if (u1cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = u1cVar.x;
                if (tL_forumTopic2.id == 1 && (!sobVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = u1cVar.getMessagesController().j1(u1cVar.a);
                    tL_messages_editForumTopic2.topic_id = u1cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !u1cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) u1cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new hf2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = u1cVar.x;
            long j4 = u1cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (u1cVar.d != null) {
                tL_forumTopic3.hidden = !sobVar2.d.h;
            }
            p2c p2cVar = u1cVar.getMessagesController().h4;
            long j5 = u1cVar.a;
            p2cVar.getMessagesStorage().h2(j5, u1cVar.x, 35);
            p2cVar.y(-j5, true);
            u1cVar.finishFragment();
        }
    }
}
