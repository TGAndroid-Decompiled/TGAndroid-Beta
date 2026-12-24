package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class q77 extends MediaRouter2$ControllerCallback {
    public final v77 a;

    public q77(v77 v77Var) {
        this.a = v77Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
