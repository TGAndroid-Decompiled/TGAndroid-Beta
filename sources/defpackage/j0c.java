package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class j0c extends d6 {
    public final n0c a;

    public j0c(n0c n0cVar) {
        this.a = n0cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        knb knbVar;
        knb knbVar2;
        int i3;
        String obj;
        int i4;
        n0c n0cVar = this.a;
        if (i == -1) {
            n0cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (n0cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = n0cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) n0cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                gl.A3(n0cVar.e);
            } else if (!n0cVar.r) {
                hd hdVar = new hd(3, null, n0cVar.getParentActivity());
                hdVar.q(500L);
                n0cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = n0cVar.getMessagesController().j1(n0cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = n0cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = n0cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) n0cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new qp8(this, obj, hdVar, (byte) 26));
            }
        } else if (i == 2) {
            if (n0cVar.e.getText() != null) {
                str = n0cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) n0cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                gl.A3(n0cVar.e);
                return;
            }
            if (!n0cVar.x.title.equals(str) || n0cVar.x.icon_emoji_id != n0cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = n0cVar.getMessagesController().j1(n0cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = n0cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = n0cVar.x.icon_emoji_id;
                long j3 = n0cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) n0cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new gf2((byte) 0));
            }
            if (n0cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = n0cVar.x;
                if (tL_forumTopic2.id == 1 && (!knbVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = n0cVar.getMessagesController().j1(n0cVar.a);
                    tL_messages_editForumTopic2.topic_id = n0cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !n0cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) n0cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new gf2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = n0cVar.x;
            long j4 = n0cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (n0cVar.d != null) {
                tL_forumTopic3.hidden = !knbVar2.d.h;
            }
            h1c h1cVar = n0cVar.getMessagesController().h4;
            long j5 = n0cVar.a;
            h1cVar.getMessagesStorage().h2(j5, n0cVar.x, 35);
            h1cVar.y(-j5, true);
            n0cVar.finishFragment();
        }
    }
}
