package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class kx6 extends MediaRouter2$ControllerCallback {
    public final px6 a;

    public kx6(px6 px6Var) {
        this.a = px6Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
