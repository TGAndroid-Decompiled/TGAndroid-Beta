package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b2c implements td2 {
    public final TLRPC.TL_forumTopic a;
    public final u2c b;

    public b2c(u2c u2cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = u2cVar;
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
        u2c u2cVar = this.b;
        u2cVar.finishPreviewFragment();
        ye7 messagesController = u2cVar.getMessagesController();
        long j = u2cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean q2 = messagesController.q2(-j, tL_forumTopic.id, null);
        u2cVar.getNotificationsController().G(-j, tL_forumTopic.id, !q2);
        if (d41.a(u2cVar)) {
            if (!q2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            d41.z(u2cVar, i, i2, u2cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void n() {
        this.b.finishPreviewFragment();
        hm.d3(new wbb(this, this.a, (byte) 17), 500L);
    }

    @Override
    public final void r() {
        int i;
        u2c u2cVar = this.b;
        i = ((e) u2cVar).currentAccount;
        SharedPreferences sharedPreferences = ye7.t1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = u2cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(nr7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + nr7.p(-j, tL_forumTopic.id, false), z2).apply();
        u2cVar.finishPreviewFragment();
        if (d41.a(u2cVar)) {
            d41.S(z ? 1 : 0, u2cVar.getResourceProvider(), u2cVar).j();
        }
    }

    @Override
    public final void t(int i) {
        u2c u2cVar = this.b;
        long j = u2cVar.a;
        u2cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (u2cVar.getMessagesController().q2(-j, tL_forumTopic.id, null)) {
                u2cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (d41.a(u2cVar)) {
                d41.z(u2cVar, 4, i, u2cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        u2cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (d41.a(u2cVar)) {
            d41.z(u2cVar, 5, i, u2cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void l() {
    }
}
