package defpackage;

import android.media.MediaRouter;
public final class m07 extends MediaRouter.VolumeCallback {
    public final l07 a;

    public m07(l07 l07Var) {
        this.a = l07Var;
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
