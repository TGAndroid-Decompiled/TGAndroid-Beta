package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.WallpapersListActivity;
public final class lid implements we, x9c {
    public final WallpapersListActivity a;

    public lid(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        this.a.removeSelfFromStack();
    }

    @Override
    public final void y(ef efVar, int i) {
        this.a.K0();
    }
}
