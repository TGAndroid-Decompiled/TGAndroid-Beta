package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class jvb extends OrientationHelper {
    public final lvb a;

    public jvb(lvb lvbVar) {
        this.a = lvbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        lvb lvbVar = this.a;
        if (!lvbVar.x) {
            lvbVar.f();
        }
    }
}
