package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class j77 extends MediaRouter2$ControllerCallback {
    public final o77 a;

    public j77(o77 o77Var) {
        this.a = o77Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
