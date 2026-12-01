package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class esb extends OrientationHelper {
    public final gsb a;

    public esb(gsb gsbVar) {
        this.a = gsbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        gsb gsbVar = this.a;
        if (!gsbVar.x) {
            gsbVar.f();
        }
    }
}
