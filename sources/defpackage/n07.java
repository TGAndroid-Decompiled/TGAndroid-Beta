package defpackage;

import android.media.MediaRouter;
public final class n07 extends MediaRouter.VolumeCallback {
    public final m07 a;

    public n07(m07 m07Var) {
        this.a = m07Var;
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
