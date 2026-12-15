package defpackage;

import android.media.MediaRouter2$RouteCallback;
import java.util.List;
public final class o07 extends MediaRouter2$RouteCallback {
    public final byte a;
    public final q07 b;

    public o07(q07 q07Var, byte b) {
        this.a = b;
        this.b = q07Var;
    }

    public final void onRoutesAdded(List list) {
        switch (this.a) {
            case 0:
                this.b.q();
                return;
            default:
                super.onRoutesAdded(list);
                return;
        }
    }

    public final void onRoutesChanged(List list) {
        switch (this.a) {
            case 0:
                this.b.q();
                return;
            default:
                super.onRoutesChanged(list);
                return;
        }
    }

    public final void onRoutesRemoved(List list) {
        switch (this.a) {
            case 0:
                this.b.q();
                return;
            default:
                super.onRoutesRemoved(list);
                return;
        }
    }

    public final void onRoutesUpdated(List list) {
        switch (this.a) {
            case 1:
                this.b.q();
                return;
            default:
                super.onRoutesUpdated(list);
                return;
        }
    }
}
