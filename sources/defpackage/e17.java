package defpackage;

import android.media.MediaRouter;
public final class e17 extends MediaRouter.VolumeCallback {
    public final d17 a;

    public e17(d17 d17Var) {
        this.a = d17Var;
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
