package defpackage;

import android.media.MediaRouter;
public final class tz6 extends MediaRouter.VolumeCallback {
    public final sz6 a;

    public tz6(sz6 sz6Var) {
        this.a = sz6Var;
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
