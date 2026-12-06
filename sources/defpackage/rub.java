package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class rub extends OrientationHelper {
    public final tub a;

    public rub(tub tubVar) {
        this.a = tubVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        tub tubVar = this.a;
        if (!tubVar.x) {
            tubVar.f();
        }
    }
}
