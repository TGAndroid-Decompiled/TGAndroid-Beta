package defpackage;

import android.graphics.RectF;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class ev8 implements q7, w80 {
    public final ProfileActivity a;

    public ev8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final void J0(int i, int i2) {
        int i3;
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().a5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        s8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(a));
        t8d t8dVar = profileActivity.z2;
        if (t8dVar != null) {
            i3 = t8dVar.ttl_period;
        } else {
            i3 = profileActivity.y2.ttl_period;
        }
        undoView.k(a, i2, b2, Integer.valueOf(i3), null, null);
    }

    @Override
    public final void V() {
        RectF rectF = ProfileActivity.o7;
        ny9.d(new un8(this.a, (byte) 5));
    }

    @Override
    public final void dismiss() {
        this.a.W0.V(null, null);
    }

    @Override
    public final void p1() {
        this.a.presentFragment(new t80());
        dismiss();
    }

    @Override
    public final void x() {
    }
}
