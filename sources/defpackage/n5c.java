package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class n5c extends d6 {
    public final r5c a;

    public n5c(r5c r5cVar) {
        this.a = r5cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        nsb nsbVar;
        nsb nsbVar2;
        int i3;
        String obj;
        int i4;
        r5c r5cVar = this.a;
        if (i == -1) {
            r5cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (r5cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = r5cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) r5cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                ul.B3(r5cVar.e);
            } else if (!r5cVar.r) {
                wd wdVar = new wd(3, null, r5cVar.getParentActivity());
                wdVar.t(500L);
                r5cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = r5cVar.getMessagesController().j1(r5cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = r5cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = r5cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) r5cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new ju8(this, obj, wdVar, (byte) 27));
            }
        } else if (i == 2) {
            if (r5cVar.e.getText() != null) {
                str = r5cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) r5cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                ul.B3(r5cVar.e);
                return;
            }
            if (!r5cVar.x.title.equals(str) || r5cVar.x.icon_emoji_id != r5cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = r5cVar.getMessagesController().j1(r5cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = r5cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = r5cVar.x.icon_emoji_id;
                long j3 = r5cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) r5cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new sg2((byte) 0));
            }
            if (r5cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = r5cVar.x;
                if (tL_forumTopic2.id == 1 && (!nsbVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = r5cVar.getMessagesController().j1(r5cVar.a);
                    tL_messages_editForumTopic2.topic_id = r5cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !r5cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) r5cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new sg2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = r5cVar.x;
            long j4 = r5cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (r5cVar.d != null) {
                tL_forumTopic3.hidden = !nsbVar2.d.h;
            }
            l6c l6cVar = r5cVar.getMessagesController().j4;
            long j5 = r5cVar.a;
            l6cVar.getMessagesStorage().i2(j5, r5cVar.x, 35);
            l6cVar.y(-j5, true);
            r5cVar.finishFragment();
        }
    }
}
