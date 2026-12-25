package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_createForumTopic;
import org.telegram.tlgen.TLMethod_messages_editForumTopic;
import org.telegram.ui.ActionBar.e;
public final class ihc extends d6 {
    public final mhc a;

    public ihc(mhc mhcVar) {
        this.a = mhcVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        z3c z3cVar;
        z3c z3cVar2;
        int i3;
        String obj;
        int i4;
        mhc mhcVar = this.a;
        if (i == -1) {
            mhcVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (mhcVar.e.getText() == null) {
                obj = null;
            } else {
                obj = mhcVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) mhcVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                cn.D3(mhcVar.e);
            } else if (!mhcVar.r) {
                ef efVar = new ef(3, null, mhcVar.getParentActivity());
                efVar.r(500L);
                mhcVar.r = true;
                TLMethod_messages_createForumTopic tLMethod_messages_createForumTopic = new TLMethod_messages_createForumTopic();
                tLMethod_messages_createForumTopic.peer = mhcVar.getMessagesController().n1(mhcVar.a);
                tLMethod_messages_createForumTopic.title = obj;
                long j = mhcVar.b;
                if (j != 0) {
                    tLMethod_messages_createForumTopic.icon_emoji_id = j;
                    tLMethod_messages_createForumTopic.flags |= 8;
                }
                tLMethod_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tLMethod_messages_createForumTopic.icon_color = mhcVar.I;
                tLMethod_messages_createForumTopic.flags |= 1;
                i4 = ((e) mhcVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod_messages_createForumTopic, new q39(this, obj, efVar, (byte) 28));
            }
        } else if (i == 2) {
            if (mhcVar.e.getText() != null) {
                str = mhcVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) mhcVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                cn.D3(mhcVar.e);
                return;
            }
            if (!mhcVar.x.title.equals(str) || mhcVar.x.icon_emoji_id != mhcVar.b) {
                TLMethod_messages_editForumTopic tLMethod_messages_editForumTopic = new TLMethod_messages_editForumTopic();
                tLMethod_messages_editForumTopic.peer = mhcVar.getMessagesController().n1(mhcVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = mhcVar.x;
                tLMethod_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tLMethod_messages_editForumTopic.title = str;
                    tLMethod_messages_editForumTopic.flags |= 1;
                }
                long j2 = mhcVar.x.icon_emoji_id;
                long j3 = mhcVar.b;
                if (j2 != j3) {
                    tLMethod_messages_editForumTopic.icon_emoji_id = j3;
                    tLMethod_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) mhcVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_editForumTopic, new jj2((byte) 0));
            }
            if (mhcVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = mhcVar.x;
                if (tL_forumTopic2.id == 1 && (!z3cVar.d.h) != tL_forumTopic2.hidden) {
                    TLMethod_messages_editForumTopic tLMethod_messages_editForumTopic2 = new TLMethod_messages_editForumTopic();
                    tLMethod_messages_editForumTopic2.peer = mhcVar.getMessagesController().n1(mhcVar.a);
                    tLMethod_messages_editForumTopic2.topic_id = mhcVar.x.id;
                    tLMethod_messages_editForumTopic2.hidden = !mhcVar.d.d.h;
                    tLMethod_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) mhcVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_editForumTopic2, new jj2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = mhcVar.x;
            long j4 = mhcVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (mhcVar.d != null) {
                tL_forumTopic3.hidden = !z3cVar2.d.h;
            }
            gic gicVar = mhcVar.getMessagesController().m4;
            long j5 = mhcVar.a;
            gicVar.getMessagesStorage().l2(j5, mhcVar.x, 35);
            gicVar.z(-j5, true);
            mhcVar.finishFragment();
        }
    }
}
