package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class thc implements tf2 {
    public final TLRPC.TL_forumTopic a;
    public final lic b;

    public thc(lic licVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = licVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void B(int i) {
        lic licVar = this.b;
        long j = licVar.a;
        licVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (licVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                licVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (d51.a(licVar)) {
                d51.z(licVar, 4, i, licVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        licVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (d51.a(licVar)) {
            d51.z(licVar, 5, i, licVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void q() {
        int i;
        int i2;
        lic licVar = this.b;
        licVar.finishPreviewFragment();
        ep7 messagesController = licVar.getMessagesController();
        long j = licVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        licVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (d51.a(licVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            d51.z(licVar, i, i2, licVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void s() {
        this.b.finishPreviewFragment();
        cm.g3(new hob(this, this.a, (byte) 28), 500L);
    }

    @Override
    public final void w() {
        int i;
        lic licVar = this.b;
        i = ((e) licVar).currentAccount;
        SharedPreferences sharedPreferences = ep7.s1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = licVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(t38.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + t38.p(-j, tL_forumTopic.id, false), z2).apply();
        licVar.finishPreviewFragment();
        if (d51.a(licVar)) {
            d51.S(z ? 1 : 0, licVar.getResourceProvider(), licVar).j();
        }
    }

    @Override
    public final void a() {
    }
}
