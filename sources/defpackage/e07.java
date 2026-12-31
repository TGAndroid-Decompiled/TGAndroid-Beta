package defpackage;

import android.media.MediaRouter;
public final class e07 extends MediaRouter.VolumeCallback {
    public final d07 a;

    public e07(d07 d07Var) {
        this.a = d07Var;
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
