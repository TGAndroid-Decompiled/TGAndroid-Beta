package defpackage;

import android.media.MediaRouter;
public final class uz6 extends MediaRouter.VolumeCallback {
    public final tz6 a;

    public uz6(tz6 tz6Var) {
        this.a = tz6Var;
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
