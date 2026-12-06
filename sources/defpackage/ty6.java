package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class ty6 extends MediaRouter2$ControllerCallback {
    public final yy6 a;

    public ty6(yy6 yy6Var) {
        this.a = yy6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
