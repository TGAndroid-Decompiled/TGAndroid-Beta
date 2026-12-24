package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class p09 implements q7, i80 {
    public final ProfileActivity a;

    public p09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final void I() {
        this.a.presentFragment(new f80());
        dismiss();
    }

    @Override
    public final void N() {
        RectF rectF = ProfileActivity.g7;
        g5a.d(new ys8(this.a, (byte) 5));
    }

    @Override
    public final void dismiss() {
        this.a.T0.U(null, null);
    }

    @Override
    public final void j(int i, int i2) {
        int i3;
        RectF rectF = ProfileActivity.g7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().Y4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User Z1 = profileActivity.getMessagesController().Z1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        if (userFull != null) {
            i3 = userFull.ttl_period;
        } else {
            i3 = profileActivity.v2.ttl_period;
        }
        undoView.k(a, i2, Z1, Integer.valueOf(i3), null, null);
    }

    @Override
    public final void e() {
    }
}
