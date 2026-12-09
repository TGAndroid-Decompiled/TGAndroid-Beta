package defpackage;

import android.media.MediaRouter;
public final class i27 extends MediaRouter.VolumeCallback {
    public final h27 a;

    public i27(h27 h27Var) {
        this.a = h27Var;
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
