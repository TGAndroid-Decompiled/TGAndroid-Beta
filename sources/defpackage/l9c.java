package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l9c implements re2 {
    public final TLRPC.TL_forumTopic a;
    public final dac b;

    public l9c(dac dacVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = dacVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void k() {
        int i;
        int i2;
        dac dacVar = this.b;
        dacVar.finishPreviewFragment();
        oj7 messagesController = dacVar.getMessagesController();
        long j = dacVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        dacVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (m41.a(dacVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            m41.z(dacVar, i, i2, dacVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void l() {
        this.b.finishPreviewFragment();
        bm.g3(new cpb(this, this.a, (byte) 13), 500L);
    }

    @Override
    public final void p() {
        int i;
        dac dacVar = this.b;
        i = ((e) dacVar).currentAccount;
        SharedPreferences sharedPreferences = oj7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = dacVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(sx7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + sx7.p(-j, tL_forumTopic.id, false), z2).apply();
        dacVar.finishPreviewFragment();
        if (m41.a(dacVar)) {
            m41.S(z ? 1 : 0, dacVar.getResourceProvider(), dacVar).j();
        }
    }

    @Override
    public final void t(int i) {
        dac dacVar = this.b;
        long j = dacVar.a;
        dacVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (dacVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                dacVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (m41.a(dacVar)) {
                m41.z(dacVar, 4, i, dacVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        dacVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (m41.a(dacVar)) {
            m41.z(dacVar, 5, i, dacVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void j() {
    }
}
