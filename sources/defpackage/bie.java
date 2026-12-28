package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class bie extends OrientationHelper {
    public final die a;

    public bie(die dieVar) {
        this.a = dieVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        die dieVar = this.a;
        if (!dieVar.x) {
            dieVar.f();
        }
    }
}
