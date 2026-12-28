package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vse extends c6 {
    public final zse a;

    public vse(zse zseVar) {
        this.a = zseVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        wfe wfeVar;
        wfe wfeVar2;
        int i3;
        String obj;
        int i4;
        zse zseVar = this.a;
        if (i == -1) {
            zseVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (zseVar.e.getText() == null) {
                obj = null;
            } else {
                obj = zseVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) zseVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                nm.E3(zseVar.e);
            } else if (!zseVar.r) {
                ze zeVar = new ze(3, null, zseVar.getParentActivity());
                zeVar.r(500L);
                zseVar.r = true;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = zseVar.getMessagesController().n1(zseVar.a);
                tLMethod.title = obj;
                long j = zseVar.b;
                if (j != 0) {
                    tLMethod.icon_emoji_id = j;
                    tLMethod.flags |= 8;
                }
                tLMethod.random_id = Utilities.b.nextLong();
                tLMethod.icon_color = zseVar.I;
                tLMethod.flags |= 1;
                i4 = ((e) zseVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new zv8(this, obj, zeVar, (byte) 27));
            }
        } else if (i == 2) {
            if (zseVar.e.getText() != null) {
                str = zseVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) zseVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                nm.E3(zseVar.e);
                return;
            }
            if (!zseVar.x.title.equals(str) || zseVar.x.icon_emoji_id != zseVar.b) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = zseVar.getMessagesController().n1(zseVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = zseVar.x;
                tLMethod2.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tLMethod2.title = str;
                    tLMethod2.flags |= 1;
                }
                long j2 = zseVar.x.icon_emoji_id;
                long j3 = zseVar.b;
                if (j2 != j3) {
                    tLMethod2.icon_emoji_id = j3;
                    tLMethod2.flags |= 2;
                }
                i2 = ((e) zseVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new ag1((byte) 2));
            }
            if (zseVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = zseVar.x;
                if (tL_forumTopic2.id == 1 && (!wfeVar.d.h) != tL_forumTopic2.hidden) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.peer = zseVar.getMessagesController().n1(zseVar.a);
                    tLMethod3.topic_id = zseVar.x.id;
                    tLMethod3.hidden = !zseVar.d.d.h;
                    tLMethod3.flags |= 8;
                    i3 = ((e) zseVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod3, new ag1((byte) 2));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = zseVar.x;
            long j4 = zseVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (zseVar.d != null) {
                tL_forumTopic3.hidden = !wfeVar2.d.h;
            }
            tte tteVar = zseVar.getMessagesController().m4;
            long j5 = zseVar.a;
            tteVar.getMessagesStorage().m2(j5, zseVar.x, 35);
            tteVar.z(-j5, true);
            zseVar.finishFragment();
        }
    }
}
