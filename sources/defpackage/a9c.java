package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a9c implements re2 {
    public final TLRPC.TL_forumTopic a;
    public final s9c b;

    public a9c(s9c s9cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = s9cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void k() {
        int i;
        int i2;
        s9c s9cVar = this.b;
        s9cVar.finishPreviewFragment();
        ij7 messagesController = s9cVar.getMessagesController();
        long j = s9cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        s9cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (m41.a(s9cVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            m41.z(s9cVar, i, i2, s9cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void l() {
        this.b.finishPreviewFragment();
        bm.g3(new zrb(this, this.a, (byte) 12), 500L);
    }

    @Override
    public final void p() {
        int i;
        s9c s9cVar = this.b;
        i = ((e) s9cVar).currentAccount;
        SharedPreferences sharedPreferences = ij7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = s9cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(mx7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + mx7.p(-j, tL_forumTopic.id, false), z2).apply();
        s9cVar.finishPreviewFragment();
        if (m41.a(s9cVar)) {
            m41.S(z ? 1 : 0, s9cVar.getResourceProvider(), s9cVar).j();
        }
    }

    @Override
    public final void t(int i) {
        s9c s9cVar = this.b;
        long j = s9cVar.a;
        s9cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (s9cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                s9cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (m41.a(s9cVar)) {
                m41.z(s9cVar, 4, i, s9cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        s9cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (m41.a(s9cVar)) {
            m41.z(s9cVar, 5, i, s9cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void j() {
    }
}
