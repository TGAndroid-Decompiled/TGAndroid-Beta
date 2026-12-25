package defpackage;

import android.media.MediaRouter;
public final class l97 extends MediaRouter.VolumeCallback {
    public final k97 a;

    public l97(k97 k97Var) {
        this.a = k97Var;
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
