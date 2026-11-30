package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class jv6 extends MediaRouter2$ControllerCallback {
    public final ov6 a;

    public jv6(ov6 ov6Var) {
        this.a = ov6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
