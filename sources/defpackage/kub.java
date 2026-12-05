package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class kub extends OrientationHelper {
    public final mub a;

    public kub(mub mubVar) {
        this.a = mubVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        mub mubVar = this.a;
        if (!mubVar.x) {
            mubVar.f();
        }
    }
}
