package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class cy6 extends MediaRouter2$ControllerCallback {
    public final hy6 a;

    public cy6(hy6 hy6Var) {
        this.a = hy6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
