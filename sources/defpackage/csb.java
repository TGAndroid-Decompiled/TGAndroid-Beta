package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class csb extends OrientationHelper {
    public final esb a;

    public csb(esb esbVar) {
        this.a = esbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        esb esbVar = this.a;
        if (!esbVar.x) {
            esbVar.f();
        }
    }
}
