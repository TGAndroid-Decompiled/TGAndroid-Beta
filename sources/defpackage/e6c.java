package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class e6c extends OrientationHelper {
    public final g6c a;

    public e6c(g6c g6cVar) {
        this.a = g6cVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        g6c g6cVar = this.a;
        if (!g6cVar.x) {
            g6cVar.f();
        }
    }
}
