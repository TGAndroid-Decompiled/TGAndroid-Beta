package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class pqd extends OrientationHelper {
    public final rqd a;

    public pqd(rqd rqdVar) {
        this.a = rqdVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        rqd rqdVar = this.a;
        if (!rqdVar.x) {
            rqdVar.f();
        }
    }
}
