package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class fxb extends OrientationHelper {
    public final hxb a;

    public fxb(hxb hxbVar) {
        this.a = hxbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        hxb hxbVar = this.a;
        if (!hxbVar.x) {
            hxbVar.f();
        }
    }
}
