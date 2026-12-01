package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class jx6 extends MediaRouter2$ControllerCallback {
    public final ox6 a;

    public jx6(ox6 ox6Var) {
        this.a = ox6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
