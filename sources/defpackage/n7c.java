package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n7c implements me2 {
    public final TLRPC.TL_forumTopic a;
    public final f8c b;

    public n7c(f8c f8cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = f8cVar;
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
        f8c f8cVar = this.b;
        f8cVar.finishPreviewFragment();
        xi7 messagesController = f8cVar.getMessagesController();
        long j = f8cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        f8cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (m41.a(f8cVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            m41.z(f8cVar, i, i2, f8cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void n() {
        this.b.finishPreviewFragment();
        bm.g3(new rqb(this, this.a, (byte) 12), 500L);
    }

    @Override
    public final void p() {
        int i;
        f8c f8cVar = this.b;
        i = ((e) f8cVar).currentAccount;
        SharedPreferences sharedPreferences = xi7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = f8cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(cx7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + cx7.p(-j, tL_forumTopic.id, false), z2).apply();
        f8cVar.finishPreviewFragment();
        if (m41.a(f8cVar)) {
            m41.S(z ? 1 : 0, f8cVar.getResourceProvider(), f8cVar).j();
        }
    }

    @Override
    public final void t(int i) {
        f8c f8cVar = this.b;
        long j = f8cVar.a;
        f8cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (f8cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                f8cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (m41.a(f8cVar)) {
                m41.z(f8cVar, 4, i, f8cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        f8cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (m41.a(f8cVar)) {
            m41.z(f8cVar, 5, i, f8cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void h() {
    }
}
