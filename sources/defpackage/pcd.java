package defpackage;

import java.lang.ref.WeakReference;
public final class pcd extends hcd {
    public final WeakReference c;

    public pcd(rcd rcdVar) {
        super((byte) 1);
        this.c = new WeakReference(rcdVar);
    }

    @Override
    public final void U(ked kedVar) {
        rcd rcdVar = (rcd) this.c.get();
        if (rcdVar == null) {
            return;
        }
        ncd ncdVar = new ncd(this, rcdVar, rcdVar, kedVar);
        scd scdVar = rcdVar.a.e;
        scdVar.sendMessage(scdVar.obtainMessage(1, ncdVar));
    }
}
