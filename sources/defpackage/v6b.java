package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class v6b extends bdf {
    public final StickersActivity b;

    public v6b(StickersActivity stickersActivity) {
        this.b = stickersActivity;
    }

    @Override
    public final void g(szc szcVar, boolean z) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        cw6.e0(i).j2(stickersActivity.getParentActivity(), szcVar, 2, this.b, false, false);
    }

    @Override
    public final void h(szc szcVar) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        cw6.e0(i).j2(stickersActivity.getParentActivity(), szcVar, 0, this.b, false, false);
    }
}
