package defpackage;

import android.graphics.RectF;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class f09 implements o7, b90 {
    public final ProfileActivity a;

    public f09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final void O() {
        RectF rectF = ProfileActivity.o7;
        l4a.d(new ps8(this.a, (byte) 5));
    }

    @Override
    public final void dismiss() {
        this.a.W0.V(null, null);
    }

    @Override
    public final void x(int i, int i2) {
        int i3;
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().a5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        k2d b2 = profileActivity.getMessagesController().b2(Long.valueOf(a));
        l2d l2dVar = profileActivity.z2;
        if (l2dVar != null) {
            i3 = l2dVar.ttl_period;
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
