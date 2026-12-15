package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class b8c extends d6 {
    public final f8c a;

    public b8c(f8c f8cVar) {
        this.a = f8cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        zub zubVar;
        zub zubVar2;
        int i3;
        String obj;
        int i4;
        f8c f8cVar = this.a;
        if (i == -1) {
            f8cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (f8cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = f8cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) f8cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                bm.C3(f8cVar.e);
            } else if (!f8cVar.r) {
                de deVar = new de(3, null, f8cVar.getParentActivity());
                deVar.r(500L);
                f8cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = f8cVar.getMessagesController().j1(f8cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = f8cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = f8cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) f8cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new hw8(this, obj, deVar, (byte) 28));
            }
        } else if (i == 2) {
            if (f8cVar.e.getText() != null) {
                str = f8cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) f8cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                bm.C3(f8cVar.e);
                return;
            }
            if (!f8cVar.x.title.equals(str) || f8cVar.x.icon_emoji_id != f8cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = f8cVar.getMessagesController().j1(f8cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = f8cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = f8cVar.x.icon_emoji_id;
                long j3 = f8cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) f8cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new eh2((byte) 0));
            }
            if (f8cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = f8cVar.x;
                if (tL_forumTopic2.id == 1 && (!zubVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = f8cVar.getMessagesController().j1(f8cVar.a);
                    tL_messages_editForumTopic2.topic_id = f8cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !f8cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) f8cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new eh2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = f8cVar.x;
            long j4 = f8cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (f8cVar.d != null) {
                tL_forumTopic3.hidden = !zubVar2.d.h;
            }
            z8c z8cVar = f8cVar.getMessagesController().j4;
            long j5 = f8cVar.a;
            z8cVar.getMessagesStorage().l2(j5, f8cVar.x, 35);
            z8cVar.y(-j5, true);
            f8cVar.finishFragment();
        }
    }
}
