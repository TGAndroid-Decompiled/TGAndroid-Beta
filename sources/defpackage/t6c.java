package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class t6c implements ie2 {
    public final TLRPC.TL_forumTopic a;
    public final l7c b;

    public t6c(l7c l7cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = l7cVar;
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
        l7c l7cVar = this.b;
        l7cVar.finishPreviewFragment();
        qh7 messagesController = l7cVar.getMessagesController();
        long j = l7cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        l7cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (h41.a(l7cVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            h41.z(l7cVar, i, i2, l7cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void m() {
        this.b.finishPreviewFragment();
        ul.f3(new x0c(this, this.a, (byte) 2), 500L);
    }

    @Override
    public final void o() {
        int i;
        l7c l7cVar = this.b;
        i = ((e) l7cVar).currentAccount;
        SharedPreferences sharedPreferences = qh7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = l7cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(xv7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + xv7.p(-j, tL_forumTopic.id, false), z2).apply();
        l7cVar.finishPreviewFragment();
        if (h41.a(l7cVar)) {
            h41.S(z ? 1 : 0, l7cVar.getResourceProvider(), l7cVar).j();
        }
    }

    @Override
    public final void r(int i) {
        l7c l7cVar = this.b;
        long j = l7cVar.a;
        l7cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (l7cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                l7cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (h41.a(l7cVar)) {
                h41.z(l7cVar, 4, i, l7cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        l7cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (h41.a(l7cVar)) {
            h41.z(l7cVar, 5, i, l7cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void h() {
    }
}
