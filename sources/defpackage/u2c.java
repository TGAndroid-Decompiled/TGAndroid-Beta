package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class u2c extends d6 {
    public final y2c a;

    public u2c(y2c y2cVar) {
        this.a = y2cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        vpb vpbVar;
        vpb vpbVar2;
        int i3;
        String obj;
        int i4;
        y2c y2cVar = this.a;
        if (i == -1) {
            y2cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (y2cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = y2cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) y2cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                gl.A3(y2cVar.e);
            } else if (!y2cVar.r) {
                hd hdVar = new hd(3, null, y2cVar.getParentActivity());
                hdVar.q(500L);
                y2cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = y2cVar.getMessagesController().j1(y2cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = y2cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = y2cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) y2cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new zr8(this, obj, hdVar, (byte) 26));
            }
        } else if (i == 2) {
            if (y2cVar.e.getText() != null) {
                str = y2cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) y2cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                gl.A3(y2cVar.e);
                return;
            }
            if (!y2cVar.x.title.equals(str) || y2cVar.x.icon_emoji_id != y2cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = y2cVar.getMessagesController().j1(y2cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = y2cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = y2cVar.x.icon_emoji_id;
                long j3 = y2cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) y2cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new ag2((byte) 0));
            }
            if (y2cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = y2cVar.x;
                if (tL_forumTopic2.id == 1 && (!vpbVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = y2cVar.getMessagesController().j1(y2cVar.a);
                    tL_messages_editForumTopic2.topic_id = y2cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !y2cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) y2cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new ag2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = y2cVar.x;
            long j4 = y2cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (y2cVar.d != null) {
                tL_forumTopic3.hidden = !vpbVar2.d.h;
            }
            s3c s3cVar = y2cVar.getMessagesController().h4;
            long j5 = y2cVar.a;
            s3cVar.getMessagesStorage().h2(j5, y2cVar.x, 35);
            s3cVar.y(-j5, true);
            y2cVar.finishFragment();
        }
    }
}
