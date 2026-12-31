package defpackage;

import org.telegram.ui.WallpapersListActivity;
public final class a5g implements te, jxe {
    public final WallpapersListActivity a;

    public a5g(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void a(ibd ibdVar) {
        this.a.removeSelfFromStack();
    }

    @Override
    public final void q(bf bfVar, int i) {
        this.a.K0();
    }
}
