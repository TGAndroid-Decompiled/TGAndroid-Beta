package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class e67 extends MediaRouter2$ControllerCallback {
    public final j67 a;

    public e67(j67 j67Var) {
        this.a = j67Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
