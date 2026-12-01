package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f4c implements qd2 {
    public final TLRPC.TL_forumTopic a;
    public final y4c b;

    public f4c(y4c y4cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = y4cVar;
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
        y4c y4cVar = this.b;
        y4cVar.finishPreviewFragment();
        fg7 messagesController = y4cVar.getMessagesController();
        long j = y4cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        y4cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (p31.a(y4cVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            p31.z(y4cVar, i, i2, y4cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void o() {
        this.b.finishPreviewFragment();
        gl.e3(new pdb(this, this.a, (byte) 21), 500L);
    }

    @Override
    public final void r() {
        int i;
        y4c y4cVar = this.b;
        i = ((e) y4cVar).currentAccount;
        SharedPreferences sharedPreferences = fg7.s1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = y4cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(pt7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + pt7.p(-j, tL_forumTopic.id, false), z2).apply();
        y4cVar.finishPreviewFragment();
        if (p31.a(y4cVar)) {
            p31.S(z ? 1 : 0, y4cVar.getResourceProvider(), y4cVar).j();
        }
    }

    @Override
    public final void s(int i) {
        y4c y4cVar = this.b;
        long j = y4cVar.a;
        y4cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (y4cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                y4cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (p31.a(y4cVar)) {
                p31.z(y4cVar, 4, i, y4cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        y4cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (p31.a(y4cVar)) {
            p31.z(y4cVar, 5, i, y4cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void h() {
    }
}
