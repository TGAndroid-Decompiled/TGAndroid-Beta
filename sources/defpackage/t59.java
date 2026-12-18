package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class t59 implements q7, t80 {
    public final ProfileActivity a;

    public t59(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final void U() {
        RectF rectF = ProfileActivity.v7;
        cba.d(new zx8(this.a, (byte) 5));
    }

    @Override
    public final void dismiss() {
        this.a.W0.U(null, null);
    }

    @Override
    public final void e(int i, int i2) {
        int i3;
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().W4(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.z2;
        if (userFull != null) {
            i3 = userFull.ttl_period;
        } else {
            i3 = profileActivity.y2.ttl_period;
        }
        undoView.k(a, i2, X1, Integer.valueOf(i3), null, null);
    }

    @Override
    public final void j() {
        this.a.presentFragment(new q80());
        dismiss();
    }

    @Override
    public final void w() {
    }
}
