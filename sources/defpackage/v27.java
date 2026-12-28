package defpackage;

import android.media.MediaRouter;
public final class v27 extends MediaRouter.VolumeCallback {
    public final u27 a;

    public v27(u27 u27Var) {
        this.a = u27Var;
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
