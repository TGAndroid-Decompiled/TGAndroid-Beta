package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class mz6 extends MediaRouter2$ControllerCallback {
    public final rz6 a;

    public mz6(rz6 rz6Var) {
        this.a = rz6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
