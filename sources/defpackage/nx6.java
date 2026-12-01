package defpackage;

import android.media.MediaRouter2$RouteCallback;
import java.util.List;
public final class nx6 extends MediaRouter2$RouteCallback {
    public final byte a;
    public final px6 b;

    public nx6(px6 px6Var, byte b) {
        this.a = b;
        this.b = px6Var;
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
