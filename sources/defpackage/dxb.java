package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class dxb extends OrientationHelper {
    public final fxb a;

    public dxb(fxb fxbVar) {
        this.a = fxbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        fxb fxbVar = this.a;
        if (!fxbVar.x) {
            fxbVar.f();
        }
    }
}
