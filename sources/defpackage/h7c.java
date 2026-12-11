package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class h7c implements le2 {
    public final TLRPC.TL_forumTopic a;
    public final z7c b;

    public h7c(z7c z7cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = z7cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void m() {
        int i;
        int i2;
        z7c z7cVar = this.b;
        z7cVar.finishPreviewFragment();
        li7 messagesController = z7cVar.getMessagesController();
        long j = z7cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        z7cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (m41.a(z7cVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            m41.z(z7cVar, i, i2, z7cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void n() {
        this.b.finishPreviewFragment();
        am.g3(new nqb(this, this.a, (byte) 12), 500L);
    }

    @Override
    public final void q() {
        int i;
        z7c z7cVar = this.b;
        i = ((e) z7cVar).currentAccount;
        SharedPreferences sharedPreferences = li7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = z7cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(pw7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + pw7.p(-j, tL_forumTopic.id, false), z2).apply();
        z7cVar.finishPreviewFragment();
        if (m41.a(z7cVar)) {
            m41.S(z ? 1 : 0, z7cVar.getResourceProvider(), z7cVar).j();
        }
    }

    @Override
    public final void s(int i) {
        z7c z7cVar = this.b;
        long j = z7cVar.a;
        z7cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (z7cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                z7cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (m41.a(z7cVar)) {
                m41.z(z7cVar, 4, i, z7cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        z7cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (m41.a(z7cVar)) {
            m41.z(z7cVar, 5, i, z7cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void h() {
    }
}
