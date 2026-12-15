package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class k07 extends MediaRouter2$ControllerCallback {
    public final p07 a;

    public k07(p07 p07Var) {
        this.a = p07Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
