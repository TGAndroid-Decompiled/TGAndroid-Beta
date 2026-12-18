package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class j5c extends OrientationHelper {
    public final l5c a;

    public j5c(l5c l5cVar) {
        this.a = l5cVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        l5c l5cVar = this.a;
        if (!l5cVar.x) {
            l5cVar.f();
        }
    }
}
