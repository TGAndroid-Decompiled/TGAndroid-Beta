package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class bue extends OrientationHelper {
    public final due a;

    public bue(due dueVar) {
        this.a = dueVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        due dueVar = this.a;
        if (!dueVar.x) {
            dueVar.f();
        }
    }
}
