package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class l7c extends OrientationHelper {
    public final n7c a;

    public l7c(n7c n7cVar) {
        this.a = n7cVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        n7c n7cVar = this.a;
        if (!n7cVar.x) {
            n7cVar.f();
        }
    }
}
