package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class aqb extends OrientationHelper {
    public final cqb a;

    public aqb(cqb cqbVar) {
        this.a = cqbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        cqb cqbVar = this.a;
        if (!cqbVar.x) {
            cqbVar.f();
        }
    }
}
