package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class acc implements re2 {
    public final TLRPC.TL_forumTopic a;
    public final scc b;

    public acc(scc sccVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = sccVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void l() {
        int i;
        int i2;
        scc sccVar = this.b;
        sccVar.finishPreviewFragment();
        pk7 messagesController = sccVar.getMessagesController();
        long j = sccVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean r2 = messagesController.r2(-j, tL_forumTopic.id, null);
        sccVar.getNotificationsController().G(-j, tL_forumTopic.id, !r2);
        if (j41.a(sccVar)) {
            if (!r2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            j41.z(sccVar, i, i2, sccVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void n() {
        this.b.finishPreviewFragment();
        bm.h3(new ijb(this, this.a, (byte) 24), 500L);
    }

    @Override
    public final void o() {
        int i;
        scc sccVar = this.b;
        i = ((e) sccVar).currentAccount;
        SharedPreferences sharedPreferences = pk7.u1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = sccVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(vy7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + vy7.p(-j, tL_forumTopic.id, false), z2).apply();
        sccVar.finishPreviewFragment();
        if (j41.a(sccVar)) {
            j41.S(z ? 1 : 0, sccVar.getResourceProvider(), sccVar).j();
        }
    }

    @Override
    public final void t(int i) {
        scc sccVar = this.b;
        long j = sccVar.a;
        sccVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (sccVar.getMessagesController().r2(-j, tL_forumTopic.id, null)) {
                sccVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (j41.a(sccVar)) {
                j41.z(sccVar, 4, i, sccVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        sccVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (j41.a(sccVar)) {
            j41.z(sccVar, 5, i, sccVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void g() {
    }
}
