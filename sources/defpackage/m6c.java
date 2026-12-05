package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class m6c implements de2 {
    public final TLRPC.TL_forumTopic a;
    public final f7c b;

    public m6c(f7c f7cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = f7cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void j() {
        int i;
        int i2;
        f7c f7cVar = this.b;
        f7cVar.finishPreviewFragment();
        kh7 messagesController = f7cVar.getMessagesController();
        long j = f7cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        f7cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (c41.a(f7cVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            c41.z(f7cVar, i, i2, f7cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void o() {
        this.b.finishPreviewFragment();
        pl.f3(new q0c(this, this.a, (byte) 2), 500L);
    }

    @Override
    public final void p() {
        int i;
        f7c f7cVar = this.b;
        i = ((e) f7cVar).currentAccount;
        SharedPreferences sharedPreferences = kh7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = f7cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(qv7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + qv7.p(-j, tL_forumTopic.id, false), z2).apply();
        f7cVar.finishPreviewFragment();
        if (c41.a(f7cVar)) {
            c41.S(z ? 1 : 0, f7cVar.getResourceProvider(), f7cVar).j();
        }
    }

    @Override
    public final void r(int i) {
        f7c f7cVar = this.b;
        long j = f7cVar.a;
        f7cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (f7cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                f7cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (c41.a(f7cVar)) {
                c41.z(f7cVar, 4, i, f7cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        f7cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (c41.a(f7cVar)) {
            c41.z(f7cVar, 5, i, f7cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void h() {
    }
}
