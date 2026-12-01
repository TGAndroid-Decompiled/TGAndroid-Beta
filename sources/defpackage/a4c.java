package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a4c implements qd2 {
    public final TLRPC.TL_forumTopic a;
    public final t4c b;

    public a4c(t4c t4cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = t4cVar;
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
        t4c t4cVar = this.b;
        t4cVar.finishPreviewFragment();
        fg7 messagesController = t4cVar.getMessagesController();
        long j = t4cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        t4cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (p31.a(t4cVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            p31.z(t4cVar, i, i2, t4cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void o() {
        this.b.finishPreviewFragment();
        gl.e3(new pdb(this, this.a, (byte) 20), 500L);
    }

    @Override
    public final void p() {
        int i;
        t4c t4cVar = this.b;
        i = ((e) t4cVar).currentAccount;
        SharedPreferences sharedPreferences = fg7.s1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = t4cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(lt7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + lt7.p(-j, tL_forumTopic.id, false), z2).apply();
        t4cVar.finishPreviewFragment();
        if (p31.a(t4cVar)) {
            p31.S(z ? 1 : 0, t4cVar.getResourceProvider(), t4cVar).j();
        }
    }

    @Override
    public final void r(int i) {
        t4c t4cVar = this.b;
        long j = t4cVar.a;
        t4cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (t4cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                t4cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (p31.a(t4cVar)) {
                p31.z(t4cVar, 4, i, t4cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        t4cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (p31.a(t4cVar)) {
            p31.z(t4cVar, 5, i, t4cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void h() {
    }
}
