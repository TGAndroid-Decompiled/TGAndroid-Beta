package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fxe implements he2 {
    public final TLRPC.TL_forumTopic a;
    public final xxe b;

    public fxe(xxe xxeVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = xxeVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void p() {
        int i;
        int i2;
        xxe xxeVar = this.b;
        xxeVar.finishPreviewFragment();
        mk7 messagesController = xxeVar.getMessagesController();
        long j = xxeVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean t2 = messagesController.t2(-j, tL_forumTopic.id, null);
        xxeVar.getNotificationsController().G(-j, tL_forumTopic.id, !t2);
        if (v41.a(xxeVar)) {
            if (!t2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            v41.z(xxeVar, i, i2, xxeVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void r() {
        this.b.finishPreviewFragment();
        nm.i3(new lne(this, this.a, (byte) 8), 500L);
    }

    @Override
    public final void w() {
        int i;
        xxe xxeVar = this.b;
        i = ((e) xxeVar).currentAccount;
        SharedPreferences sharedPreferences = mk7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = xxeVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(dz7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + dz7.p(-j, tL_forumTopic.id, false), z2).apply();
        xxeVar.finishPreviewFragment();
        if (v41.a(xxeVar)) {
            v41.S(z ? 1 : 0, xxeVar.getResourceProvider(), xxeVar).j();
        }
    }

    @Override
    public final void z(int i) {
        xxe xxeVar = this.b;
        long j = xxeVar.a;
        xxeVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (xxeVar.getMessagesController().t2(-j, tL_forumTopic.id, null)) {
                xxeVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (v41.a(xxeVar)) {
                v41.z(xxeVar, 4, i, xxeVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        xxeVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (v41.a(xxeVar)) {
            v41.z(xxeVar, 5, i, xxeVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void n() {
    }
}
