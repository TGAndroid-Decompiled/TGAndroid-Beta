package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class l07 extends MediaRouter2$ControllerCallback {
    public final q07 a;

    public l07(q07 q07Var) {
        this.a = q07Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
