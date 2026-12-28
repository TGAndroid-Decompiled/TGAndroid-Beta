package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
public final class m07 extends MediaRouter2$ControllerCallback {
    public final r07 a;

    public m07(r07 r07Var) {
        this.a = r07Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
