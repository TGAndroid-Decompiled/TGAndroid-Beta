package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class g79 implements q7, t90 {
    public final ProfileActivity a;

    public g79(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final void dismiss() {
        this.a.W0.U(null, null);
    }

    @Override
    public final void f(int i, int i2) {
        int i3;
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().a5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        TLRPC.User a2 = profileActivity.getMessagesController().a2(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.z2;
        if (userFull != null) {
            i3 = userFull.ttl_period;
        } else {
            i3 = profileActivity.y2.ttl_period;
        }
        undoView.k(a, i2, a2, Integer.valueOf(i3), null, null);
    }

    @Override
    public final void l() {
        this.a.presentFragment(new q90());
        dismiss();
    }

    @Override
    public final void t() {
        RectF rectF = ProfileActivity.o7;
        qca.d(new mz8(this.a, (byte) 5));
    }

    @Override
    public final void q() {
    }
}
