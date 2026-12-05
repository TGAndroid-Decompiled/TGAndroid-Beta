package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class oy6 extends MediaRouter2$ControllerCallback {
    public final ty6 a;

    public oy6(ty6 ty6Var) {
        this.a = ty6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
