package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class dy6 extends MediaRouter2$ControllerCallback {
    public final iy6 a;

    public dy6(iy6 iy6Var) {
        this.a = iy6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
