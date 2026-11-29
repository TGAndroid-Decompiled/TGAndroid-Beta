package defpackage;

import android.media.MediaRouter;
public final class ny6 extends MediaRouter.VolumeCallback {
    public final my6 a;

    public ny6(my6 my6Var) {
        this.a = my6Var;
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
