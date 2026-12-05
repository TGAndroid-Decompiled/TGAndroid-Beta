package defpackage;

import android.media.MediaRouter;
public final class ul8 extends i07 {
    public final MediaRouter.RouteInfo a;

    public ul8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
