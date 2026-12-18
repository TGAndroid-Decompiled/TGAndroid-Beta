package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class mgc extends d6 {
    public final qgc a;

    public mgc(qgc qgcVar) {
        this.a = qgcVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        e3c e3cVar;
        e3c e3cVar2;
        int i3;
        String obj;
        int i4;
        qgc qgcVar = this.a;
        if (i == -1) {
            qgcVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (qgcVar.e.getText() == null) {
                obj = null;
            } else {
                obj = qgcVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) qgcVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                cm.C3(qgcVar.e);
            } else if (!qgcVar.r) {
                ee eeVar = new ee(3, null, qgcVar.getParentActivity());
                eeVar.r(500L);
                qgcVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = qgcVar.getMessagesController().j1(qgcVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = qgcVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = qgcVar.I;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) qgcVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new u5c(this, obj, eeVar, (byte) 1));
            }
        } else if (i == 2) {
            if (qgcVar.e.getText() != null) {
                str = qgcVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) qgcVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                cm.C3(qgcVar.e);
                return;
            }
            if (!qgcVar.x.title.equals(str) || qgcVar.x.icon_emoji_id != qgcVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = qgcVar.getMessagesController().j1(qgcVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = qgcVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = qgcVar.x.icon_emoji_id;
                long j3 = qgcVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) qgcVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new hi2((byte) 0));
            }
            if (qgcVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = qgcVar.x;
                if (tL_forumTopic2.id == 1 && (!e3cVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = qgcVar.getMessagesController().j1(qgcVar.a);
                    tL_messages_editForumTopic2.topic_id = qgcVar.x.id;
                    tL_messages_editForumTopic2.hidden = !qgcVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) qgcVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new hi2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = qgcVar.x;
            long j4 = qgcVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (qgcVar.d != null) {
                tL_forumTopic3.hidden = !e3cVar2.d.h;
            }
            khc khcVar = qgcVar.getMessagesController().m4;
            long j5 = qgcVar.a;
            khcVar.getMessagesStorage().l2(j5, qgcVar.x, 35);
            khcVar.y(-j5, true);
            qgcVar.finishFragment();
        }
    }
}
