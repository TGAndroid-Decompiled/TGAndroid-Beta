package defpackage;

import java.lang.ref.WeakReference;
public final class eed extends wdd {
    public final WeakReference c;

    public eed(ged gedVar) {
        super((byte) 1);
        this.c = new WeakReference(gedVar);
    }

    @Override
    public final void U(zfd zfdVar) {
        ged gedVar = (ged) this.c.get();
        if (gedVar == null) {
            return;
        }
        ced cedVar = new ced(this, gedVar, gedVar, zfdVar);
        hed hedVar = gedVar.a.e;
        hedVar.sendMessage(hedVar.obtainMessage(1, cedVar));
    }
}
