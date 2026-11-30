package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class mw6 extends MediaRouter2$ControllerCallback {
    public final rw6 a;

    public mw6(rw6 rw6Var) {
        this.a = rw6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
