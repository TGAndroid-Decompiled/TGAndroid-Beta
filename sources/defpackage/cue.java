package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cue implements ge2 {
    public final TLRPC.TL_forumTopic a;
    public final uue b;

    public cue(uue uueVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = uueVar;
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
        uue uueVar = this.b;
        uueVar.finishPreviewFragment();
        gj7 messagesController = uueVar.getMessagesController();
        long j = uueVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean t2 = messagesController.t2(-j, tL_forumTopic.id, null);
        uueVar.getNotificationsController().G(-j, tL_forumTopic.id, !t2);
        if (u41.a(uueVar)) {
            if (!t2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            u41.z(uueVar, i, i2, uueVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void r() {
        this.b.finishPreviewFragment();
        nm.i3(new joe(this, this.a, (byte) 3), 500L);
    }

    @Override
    public final void w() {
        int i;
        uue uueVar = this.b;
        i = ((e) uueVar).currentAccount;
        SharedPreferences sharedPreferences = gj7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = uueVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(xx7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + xx7.p(-j, tL_forumTopic.id, false), z2).apply();
        uueVar.finishPreviewFragment();
        if (u41.a(uueVar)) {
            u41.S(z ? 1 : 0, uueVar.getResourceProvider(), uueVar).j();
        }
    }

    @Override
    public final void z(int i) {
        uue uueVar = this.b;
        long j = uueVar.a;
        uueVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (uueVar.getMessagesController().t2(-j, tL_forumTopic.id, null)) {
                uueVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (u41.a(uueVar)) {
                u41.z(uueVar, 4, i, uueVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        uueVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (u41.a(uueVar)) {
            u41.z(uueVar, 5, i, uueVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void n() {
    }
}
