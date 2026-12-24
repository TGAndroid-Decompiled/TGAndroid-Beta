package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class ozb extends OrientationHelper {
    public final qzb a;

    public ozb(qzb qzbVar) {
        this.a = qzbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        qzb qzbVar = this.a;
        if (!qzbVar.x) {
            qzbVar.f();
        }
    }
}
