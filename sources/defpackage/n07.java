package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class n07 extends MediaRouter2$ControllerCallback {
    public final s07 a;

    public n07(s07 s07Var) {
        this.a = s07Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
