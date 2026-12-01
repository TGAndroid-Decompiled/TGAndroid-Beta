package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d4c implements qd2 {
    public final TLRPC.TL_forumTopic a;
    public final w4c b;

    public d4c(w4c w4cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = w4cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void i() {
        int i;
        int i2;
        w4c w4cVar = this.b;
        w4cVar.finishPreviewFragment();
        fg7 messagesController = w4cVar.getMessagesController();
        long j = w4cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        w4cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (p31.a(w4cVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            p31.z(w4cVar, i, i2, w4cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void o() {
        this.b.finishPreviewFragment();
        gl.e3(new sdb(this, this.a, (byte) 20), 500L);
    }

    @Override
    public final void p() {
        int i;
        w4c w4cVar = this.b;
        i = ((e) w4cVar).currentAccount;
        SharedPreferences sharedPreferences = fg7.s1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = w4cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(ot7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + ot7.p(-j, tL_forumTopic.id, false), z2).apply();
        w4cVar.finishPreviewFragment();
        if (p31.a(w4cVar)) {
            p31.S(z ? 1 : 0, w4cVar.getResourceProvider(), w4cVar).j();
        }
    }

    @Override
    public final void r(int i) {
        w4c w4cVar = this.b;
        long j = w4cVar.a;
        w4cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (w4cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                w4cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (p31.a(w4cVar)) {
                p31.z(w4cVar, 4, i, w4cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        w4cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (p31.a(w4cVar)) {
            p31.z(w4cVar, 5, i, w4cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void h() {
    }
}
