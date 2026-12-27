package defpackage;

import android.media.MediaRouter;
public final class s97 extends MediaRouter.VolumeCallback {
    public final r97 a;

    public s97(r97 r97Var) {
        this.a = r97Var;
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
