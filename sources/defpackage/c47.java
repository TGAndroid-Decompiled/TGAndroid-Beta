package defpackage;

import android.media.MediaRouter;
public final class c47 extends MediaRouter.VolumeCallback {
    public final b47 a;

    public c47(b47 b47Var) {
        this.a = b47Var;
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
