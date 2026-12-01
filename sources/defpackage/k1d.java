package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.WallpapersListActivity;
public final class k1d implements ed, tvb {
    public final WallpapersListActivity a;

    public k1d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        this.a.removeSelfFromStack();
    }

    @Override
    public final void r(hd hdVar, int i) {
        this.a.C0();
    }
}
