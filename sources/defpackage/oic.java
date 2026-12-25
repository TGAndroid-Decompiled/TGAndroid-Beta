package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class oic implements vg2 {
    public final TLRPC.TL_forumTopic a;
    public final gjc b;

    public oic(gjc gjcVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = gjcVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void q() {
        int i;
        int i2;
        gjc gjcVar = this.b;
        gjcVar.finishPreviewFragment();
        cq7 messagesController = gjcVar.getMessagesController();
        long j = gjcVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean t2 = messagesController.t2(-j, tL_forumTopic.id, null);
        gjcVar.getNotificationsController().G(-j, tL_forumTopic.id, !t2);
        if (b61.a(gjcVar)) {
            if (!t2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            b61.z(gjcVar, i, i2, gjcVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void r() {
        this.b.finishPreviewFragment();
        cn.h3(new wbc(this, this.a, (byte) 4), 500L);
    }

    @Override
    public final void w() {
        int i;
        gjc gjcVar = this.b;
        i = ((e) gjcVar).currentAccount;
        SharedPreferences sharedPreferences = cq7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = gjcVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(t48.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + t48.p(-j, tL_forumTopic.id, false), z2).apply();
        gjcVar.finishPreviewFragment();
        if (b61.a(gjcVar)) {
            b61.S(z ? 1 : 0, gjcVar.getResourceProvider(), gjcVar).j();
        }
    }

    @Override
    public final void x(int i) {
        gjc gjcVar = this.b;
        long j = gjcVar.a;
        gjcVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (gjcVar.getMessagesController().t2(-j, tL_forumTopic.id, null)) {
                gjcVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (b61.a(gjcVar)) {
                b61.z(gjcVar, 4, i, gjcVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        gjcVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (b61.a(gjcVar)) {
            b61.z(gjcVar, 5, i, gjcVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void a() {
    }
}
