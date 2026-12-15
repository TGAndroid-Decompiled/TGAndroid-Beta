package defpackage;

import android.media.MediaRouter;
public final class u27 extends MediaRouter.VolumeCallback {
    public final t27 a;

    public u27(t27 t27Var) {
        this.a = t27Var;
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
