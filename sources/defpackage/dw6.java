package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class dw6 extends MediaRouter2$ControllerCallback {
    public final iw6 a;

    public dw6(iw6 iw6Var) {
        this.a = iw6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
