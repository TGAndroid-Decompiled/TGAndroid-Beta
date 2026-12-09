package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class nvb extends OrientationHelper {
    public final pvb a;

    public nvb(pvb pvbVar) {
        this.a = pvbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        pvb pvbVar = this.a;
        if (!pvbVar.x) {
            pvbVar.f();
        }
    }
}
