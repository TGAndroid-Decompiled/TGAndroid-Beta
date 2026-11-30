package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class ppb extends OrientationHelper {
    public final rpb a;

    public ppb(rpb rpbVar) {
        this.a = rpbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        rpb rpbVar = this.a;
        if (!rpbVar.x) {
            rpbVar.f();
        }
    }
}
