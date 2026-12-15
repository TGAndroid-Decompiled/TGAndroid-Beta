package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class hxb extends OrientationHelper {
    public final jxb a;

    public hxb(jxb jxbVar) {
        this.a = jxbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        jxb jxbVar = this.a;
        if (!jxbVar.x) {
            jxbVar.f();
        }
    }
}
