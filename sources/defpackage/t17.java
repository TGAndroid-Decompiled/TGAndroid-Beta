package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class t17 extends MediaRouter2$ControllerCallback {
    public final y17 a;

    public t17(y17 y17Var) {
        this.a = y17Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
