package defpackage;

import android.media.MediaRouter;
public final class ux6 extends MediaRouter.VolumeCallback {
    public final tx6 a;

    public ux6(tx6 tx6Var) {
        this.a = tx6Var;
    }

    @Override
    public final void onVolumeSetRequest(MediaRouter.RouteInfo routeInfo, int i) {
        this.a.a(routeInfo, i);
    }

    @Override
    public final void onVolumeUpdateRequest(MediaRouter.RouteInfo routeInfo, int i) {
        this.a.b(routeInfo, i);
    }
}
