package defpackage;

import android.media.MediaRouter;
public final class o87 extends MediaRouter.VolumeCallback {
    public final n87 a;

    public o87(n87 n87Var) {
        this.a = n87Var;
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
