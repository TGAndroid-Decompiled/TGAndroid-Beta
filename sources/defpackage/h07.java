package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class h07 extends MediaRouter2$ControllerCallback {
    public final m07 a;

    public h07(m07 m07Var) {
        this.a = m07Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
