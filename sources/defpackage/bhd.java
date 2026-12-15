package defpackage;

import java.lang.ref.WeakReference;
public final class bhd extends tgd {
    public final WeakReference c;

    public bhd(dhd dhdVar) {
        super((byte) 1);
        this.c = new WeakReference(dhdVar);
    }

    @Override
    public final void U(wid widVar) {
        dhd dhdVar = (dhd) this.c.get();
        if (dhdVar == null) {
            return;
        }
        zgd zgdVar = new zgd(this, dhdVar, dhdVar, widVar);
        ehd ehdVar = dhdVar.a.e;
        ehdVar.sendMessage(ehdVar.obtainMessage(1, zgdVar));
    }
}
