package defpackage;

import android.media.MediaRouter;
public final class q27 extends MediaRouter.VolumeCallback {
    public final p27 a;

    public q27(p27 p27Var) {
        this.a = p27Var;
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
