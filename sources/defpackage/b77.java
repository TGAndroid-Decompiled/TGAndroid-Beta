package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class b77 extends MediaRouter2$ControllerCallback {
    public final g77 a;

    public b77(g77 g77Var) {
        this.a = g77Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
