package defpackage;

import android.media.MediaRouter;
public final class aa7 extends MediaRouter.VolumeCallback {
    public final z97 a;

    public aa7(z97 z97Var) {
        this.a = z97Var;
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
