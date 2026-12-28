package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class dcb extends d1f {
    public final StickersActivity b;

    public dcb(StickersActivity stickersActivity) {
        this.b = stickersActivity;
    }

    @Override
    public final void g(rrc rrcVar, boolean z) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        sy6.e0(i).j2(stickersActivity.getParentActivity(), rrcVar, 2, this.b, false, false);
    }

    @Override
    public final void h(rrc rrcVar) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        sy6.e0(i).j2(stickersActivity.getParentActivity(), rrcVar, 0, this.b, false, false);
    }
}
