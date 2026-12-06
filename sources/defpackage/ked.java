package defpackage;

import java.lang.ref.WeakReference;
public final class ked extends ced {
    public final WeakReference c;

    public ked(med medVar) {
        super((byte) 1);
        this.c = new WeakReference(medVar);
    }

    @Override
    public final void U(fgd fgdVar) {
        med medVar = (med) this.c.get();
        if (medVar == null) {
            return;
        }
        ied iedVar = new ied(this, medVar, medVar, fgdVar);
        ned nedVar = medVar.a.e;
        nedVar.sendMessage(nedVar.obtainMessage(1, iedVar));
    }
}
