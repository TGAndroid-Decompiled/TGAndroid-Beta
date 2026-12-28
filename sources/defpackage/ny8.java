package defpackage;

import android.graphics.RectF;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class ny8 implements o7, b90 {
    public final ProfileActivity a;

    public ny8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final void O() {
        RectF rectF = ProfileActivity.o7;
        q2a.d(new xq8(this.a, (byte) 5));
    }

    @Override
    public final void dismiss() {
        this.a.W0.U(null, null);
    }

    @Override
    public final void x(int i, int i2) {
        int i3;
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().c5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        qzc b2 = profileActivity.getMessagesController().b2(Long.valueOf(a));
        rzc rzcVar = profileActivity.z2;
        if (rzcVar != null) {
            i3 = rzcVar.ttl_period;
        } else {
            i3 = profileActivity.y2.ttl_period;
        }
        undoView.k(a, i2, b2, Integer.valueOf(i3), null, null);
    }

    @Override
    public final void z() {
        this.a.presentFragment(new y80());
        dismiss();
    }

    @Override
    public final void m() {
    }
}
