package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class u0c extends d6 {
    public final y0c a;

    public u0c(y0c y0cVar) {
        this.a = y0cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        wnb wnbVar;
        wnb wnbVar2;
        int i3;
        String obj;
        int i4;
        y0c y0cVar = this.a;
        if (i == -1) {
            y0cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (y0cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = y0cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) y0cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                hm.z3(y0cVar.e);
            } else if (!y0cVar.r) {
                ie ieVar = new ie(3, null, y0cVar.getParentActivity());
                ieVar.q(500L);
                y0cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = y0cVar.getMessagesController().k1(y0cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = y0cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = y0cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) y0cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new dq8((Object) this, (Object) obj, ieVar, (byte) 25));
            }
        } else if (i == 2) {
            if (y0cVar.e.getText() != null) {
                str = y0cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) y0cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                hm.z3(y0cVar.e);
                return;
            }
            if (!y0cVar.x.title.equals(str) || y0cVar.x.icon_emoji_id != y0cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = y0cVar.getMessagesController().k1(y0cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = y0cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = y0cVar.x.icon_emoji_id;
                long j3 = y0cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) y0cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new dg2((byte) 0));
            }
            if (y0cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = y0cVar.x;
                if (tL_forumTopic2.id == 1 && (!wnbVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = y0cVar.getMessagesController().k1(y0cVar.a);
                    tL_messages_editForumTopic2.topic_id = y0cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !y0cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) y0cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new dg2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = y0cVar.x;
            long j4 = y0cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (y0cVar.d != null) {
                tL_forumTopic3.hidden = !wnbVar2.d.h;
            }
            s1c s1cVar = y0cVar.getMessagesController().h4;
            long j5 = y0cVar.a;
            s1cVar.getMessagesStorage().h2(j5, y0cVar.x, 35);
            s1cVar.y(-j5, true);
            y0cVar.finishFragment();
        }
    }
}
