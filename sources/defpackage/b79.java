package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class b79 implements q7, r90 {
    public final ProfileActivity a;

    public b79(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final void dismiss() {
        this.a.W0.U(null, null);
    }

    @Override
    public final void f() {
        RectF rectF = ProfileActivity.o7;
        ica.d(new hz8(this.a, (byte) 5));
    }

    @Override
    public final void o(int i, int i2) {
        int i3;
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().c5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        TLRPC.User b2 = profileActivity.getMessagesController().b2(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.z2;
        if (userFull != null) {
            i3 = userFull.ttl_period;
        } else {
            i3 = profileActivity.y2.ttl_period;
        }
        undoView.k(a, i2, b2, Integer.valueOf(i3), null, null);
    }

    @Override
    public final void r() {
        this.a.presentFragment(new o90());
        dismiss();
    }

    @Override
    public final void d() {
    }
}
