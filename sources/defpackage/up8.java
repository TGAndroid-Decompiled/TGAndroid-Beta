package defpackage;

import android.media.MediaRouter;
public final class up8 extends k37 {
    public final MediaRouter.RouteInfo a;

    public up8(MediaRouter.RouteInfo routeInfo) {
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
