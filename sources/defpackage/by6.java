package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class by6 extends MediaRouter2$ControllerCallback {
    public final gy6 a;

    public by6(gy6 gy6Var) {
        this.a = gy6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
