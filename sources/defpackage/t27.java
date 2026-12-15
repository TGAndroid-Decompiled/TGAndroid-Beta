package defpackage;

import android.media.MediaRouter;
public final class t27 extends MediaRouter.VolumeCallback {
    public final s27 a;

    public t27(s27 s27Var) {
        this.a = s27Var;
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
