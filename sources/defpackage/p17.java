package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class p17 extends MediaRouter2$ControllerCallback {
    public final u17 a;

    public p17(u17 u17Var) {
        this.a = u17Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
