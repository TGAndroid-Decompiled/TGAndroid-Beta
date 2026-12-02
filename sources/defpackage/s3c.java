package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class s3c extends d6 {
    public final w3c a;

    public s3c(w3c w3cVar) {
        this.a = w3cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        tqb tqbVar;
        tqb tqbVar2;
        int i3;
        String obj;
        int i4;
        w3c w3cVar = this.a;
        if (i == -1) {
            w3cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (w3cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = w3cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) w3cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                ol.A3(w3cVar.e);
            } else if (!w3cVar.r) {
                pd pdVar = new pd(3, null, w3cVar.getParentActivity());
                pdVar.q(500L);
                w3cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = w3cVar.getMessagesController().j1(w3cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = w3cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = w3cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) w3cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new ts8(this, obj, pdVar, (byte) 26));
            }
        } else if (i == 2) {
            if (w3cVar.e.getText() != null) {
                str = w3cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) w3cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                ol.A3(w3cVar.e);
                return;
            }
            if (!w3cVar.x.title.equals(str) || w3cVar.x.icon_emoji_id != w3cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = w3cVar.getMessagesController().j1(w3cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = w3cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = w3cVar.x.icon_emoji_id;
                long j3 = w3cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) w3cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new ng2((byte) 0));
            }
            if (w3cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = w3cVar.x;
                if (tL_forumTopic2.id == 1 && (!tqbVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = w3cVar.getMessagesController().j1(w3cVar.a);
                    tL_messages_editForumTopic2.topic_id = w3cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !w3cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) w3cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new ng2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = w3cVar.x;
            long j4 = w3cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (w3cVar.d != null) {
                tL_forumTopic3.hidden = !tqbVar2.d.h;
            }
            q4c q4cVar = w3cVar.getMessagesController().h4;
            long j5 = w3cVar.a;
            q4cVar.getMessagesStorage().h2(j5, w3cVar.x, 35);
            q4cVar.y(-j5, true);
            w3cVar.finishFragment();
        }
    }
}
